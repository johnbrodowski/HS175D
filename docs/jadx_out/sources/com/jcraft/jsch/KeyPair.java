package com.jcraft.jsch;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyPair {
    public static final int DSA = 1;
    public static final int ECDSA = 3;
    public static final int ERROR = 0;
    public static final int RSA = 2;
    public static final int UNKNOWN = 4;
    static final int VENDOR_FSECURE = 1;
    static final int VENDOR_OPENSSH = 0;
    static final int VENDOR_PKCS8 = 3;
    static final int VENDOR_PUTTY = 2;
    private Cipher cipher;
    private HASH hash;
    JSch jsch;
    private byte[] passphrase;
    private Random random;
    private static final byte[] cr = Util.str2byte("\n");
    static byte[][] header = {Util.str2byte("Proc-Type: 4,ENCRYPTED"), Util.str2byte("DEK-Info: DES-EDE3-CBC,")};
    private static byte[] space = Util.str2byte(" ");
    private static final String[] header1 = {"PuTTY-User-Key-File-2: ", "Encryption: ", "Comment: ", "Public-Lines: "};
    private static final String[] header2 = {"Private-Lines: "};
    private static final String[] header3 = {"Private-MAC: "};
    int vendor = 0;
    protected String publicKeyComment = "no comment";
    protected boolean encrypted = false;
    protected byte[] data = null;
    private byte[] iv = null;
    private byte[] publickeyblob = null;

    class ASN1 {
        byte[] buf;
        int length;
        int start;

        ASN1(KeyPair keyPair, byte[] bArr) throws ASN1Exception {
            this(bArr, 0, bArr.length);
        }

        private int getLength(int[] iArr) {
            int i7 = iArr[0];
            int i8 = i7 + 1;
            byte b8 = this.buf[i7];
            int i9 = b8 & 255;
            if ((b8 & 128) != 0) {
                int i10 = b8 & 127;
                i9 = 0;
                while (true) {
                    int i11 = i10 - 1;
                    if (i10 <= 0) {
                        break;
                    }
                    i9 = (this.buf[i8] & 255) + (i9 << 8);
                    i10 = i11;
                    i8++;
                }
            }
            iArr[0] = i8;
            return i9;
        }

        byte[] getContent() {
            int[] iArr = {this.start + 1};
            int length = getLength(iArr);
            byte[] bArr = new byte[length];
            System.arraycopy(this.buf, iArr[0], bArr, 0, length);
            return bArr;
        }

        ASN1[] getContents() throws ASN1Exception {
            byte[] bArr = this.buf;
            int i7 = this.start;
            byte b8 = bArr[i7];
            int[] iArr = {i7 + 1};
            int length = getLength(iArr);
            if (b8 == 5) {
                return new ASN1[0];
            }
            int i8 = iArr[0];
            Vector vector = new Vector();
            while (length > 0) {
                int i9 = i8 + 1;
                iArr[0] = i9;
                int length2 = getLength(iArr);
                int i10 = iArr[0];
                int i11 = i10 - i9;
                vector.addElement(KeyPair.this.new ASN1(this.buf, i8, i11 + 1 + length2));
                i8 = i10 + length2;
                length = ((length - 1) - i11) - length2;
            }
            ASN1[] asn1Arr = new ASN1[vector.size()];
            for (int i12 = 0; i12 < vector.size(); i12++) {
                asn1Arr[i12] = (ASN1) vector.elementAt(i12);
            }
            return asn1Arr;
        }

        int getType() {
            return this.buf[this.start] & 255;
        }

        boolean isINTEGER() {
            return getType() == 2;
        }

        boolean isOBJECT() {
            return getType() == 6;
        }

        boolean isOCTETSTRING() {
            return getType() == 4;
        }

        boolean isSEQUENCE() {
            return getType() == 48;
        }

        ASN1(byte[] bArr, int i7, int i8) throws ASN1Exception {
            this.buf = bArr;
            this.start = i7;
            this.length = i8;
            if (i7 + i8 > bArr.length) {
                throw KeyPair.this.new ASN1Exception();
            }
        }
    }

    class ASN1Exception extends Exception {
        ASN1Exception() {
        }
    }

    public KeyPair(JSch jSch) {
        this.jsch = jSch;
    }

    private static byte a2b(byte b8) {
        return (byte) ((48 > b8 || b8 > 57) ? b8 - 87 : b8 - 48);
    }

    private static byte b2a(byte b8) {
        return (byte) ((b8 < 0 || b8 > 9) ? b8 + 55 : b8 + 48);
    }

    private byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            byte[] bArrGenKey = genKey(bArr2, bArr3);
            this.cipher.init(1, bArrGenKey, bArr3);
            Util.bzero(bArrGenKey);
            byte[] bArr4 = new byte[bArr.length];
            this.cipher.update(bArr, 0, bArr.length, bArr4, 0);
            return bArr4;
        } catch (Exception unused) {
            return null;
        }
    }

    private byte[] encrypt(byte[] bArr, byte[][] bArr2, byte[] bArr3) {
        if (bArr3 == null) {
            return bArr;
        }
        if (this.cipher == null) {
            this.cipher = genCipher();
        }
        int iVSize = this.cipher.getIVSize();
        byte[] bArr4 = new byte[iVSize];
        bArr2[0] = bArr4;
        if (this.random == null) {
            this.random = genRandom();
        }
        this.random.fill(bArr4, 0, iVSize);
        byte[] bArrGenKey = genKey(bArr3, bArr4);
        int iVSize2 = this.cipher.getIVSize();
        int length = ((bArr.length / iVSize2) + 1) * iVSize2;
        byte[] bArr5 = new byte[length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length2 = iVSize2 - (bArr.length % iVSize2);
        for (int i7 = length - 1; length - length2 <= i7; i7--) {
            bArr5[i7] = (byte) length2;
        }
        try {
            this.cipher.init(0, bArrGenKey, bArr4);
            this.cipher.update(bArr5, 0, length, bArr5, 0);
        } catch (Exception unused) {
        }
        Util.bzero(bArrGenKey);
        return bArr5;
    }

    private Cipher genCipher() {
        try {
            this.cipher = (Cipher) Class.forName(JSch.getConfig("3des-cbc")).newInstance();
        } catch (Exception unused) {
        }
        return this.cipher;
    }

    private HASH genHash() {
        try {
            HASH hash = (HASH) Class.forName(JSch.getConfig("md5")).newInstance();
            this.hash = hash;
            hash.init();
        } catch (Exception unused) {
        }
        return this.hash;
    }

    public static KeyPair genKeyPair(JSch jSch, int i7) throws JSchException {
        return genKeyPair(jSch, i7, 1024);
    }

    private Random genRandom() {
        if (this.random == null) {
            try {
                this.random = (Random) Class.forName(JSch.getConfig("random")).newInstance();
            } catch (Exception e8) {
                System.err.println("connect: random " + e8);
            }
        }
        return this.random;
    }

    public static KeyPair load(JSch jSch, String str) throws JSchException {
        String str2 = str + ".pub";
        if (!new File(str2).exists()) {
            str2 = null;
        }
        return load(jSch, str, str2);
    }

    static KeyPair loadPPK(JSch jSch, byte[] bArr) throws JSchException {
        KeyPair keyPairDSA;
        Buffer buffer = new Buffer(bArr);
        Hashtable hashtable = new Hashtable();
        while (parseHeader(buffer, hashtable)) {
        }
        String str = (String) hashtable.get("PuTTY-User-Key-File-2");
        if (str == null) {
            return null;
        }
        byte[] lines = parseLines(buffer, Integer.parseInt((String) hashtable.get("Public-Lines")));
        while (parseHeader(buffer, hashtable)) {
        }
        byte[] lines2 = parseLines(buffer, Integer.parseInt((String) hashtable.get("Private-Lines")));
        while (parseHeader(buffer, hashtable)) {
        }
        byte[] bArrFromBase64 = Util.fromBase64(lines2, 0, lines2.length);
        byte[] bArrFromBase642 = Util.fromBase64(lines, 0, lines.length);
        if (str.equals("ssh-rsa")) {
            Buffer buffer2 = new Buffer(bArrFromBase642);
            buffer2.skip(bArrFromBase642.length);
            buffer2.getByte(new byte[buffer2.getInt()]);
            byte[] bArr2 = new byte[buffer2.getInt()];
            buffer2.getByte(bArr2);
            byte[] bArr3 = new byte[buffer2.getInt()];
            buffer2.getByte(bArr3);
            keyPairDSA = new KeyPairRSA(jSch, bArr3, bArr2, null);
        } else {
            if (!str.equals("ssh-dss")) {
                return null;
            }
            Buffer buffer3 = new Buffer(bArrFromBase642);
            buffer3.skip(bArrFromBase642.length);
            buffer3.getByte(new byte[buffer3.getInt()]);
            byte[] bArr4 = new byte[buffer3.getInt()];
            buffer3.getByte(bArr4);
            byte[] bArr5 = new byte[buffer3.getInt()];
            buffer3.getByte(bArr5);
            byte[] bArr6 = new byte[buffer3.getInt()];
            buffer3.getByte(bArr6);
            byte[] bArr7 = new byte[buffer3.getInt()];
            buffer3.getByte(bArr7);
            keyPairDSA = new KeyPairDSA(jSch, bArr4, bArr5, bArr6, bArr7, null);
        }
        keyPairDSA.encrypted = !hashtable.get("Encryption").equals("none");
        keyPairDSA.vendor = 2;
        keyPairDSA.publicKeyComment = (String) hashtable.get("Comment");
        if (!keyPairDSA.encrypted) {
            keyPairDSA.data = bArrFromBase64;
            keyPairDSA.parse(bArrFromBase64);
        } else {
            if (!Session.checkCipher(JSch.getConfig("aes256-cbc"))) {
                throw new JSchException("The cipher 'aes256-cbc' is required, but it is not available.");
            }
            try {
                Cipher cipher = (Cipher) Class.forName(JSch.getConfig("aes256-cbc")).newInstance();
                keyPairDSA.cipher = cipher;
                keyPairDSA.iv = new byte[cipher.getIVSize()];
                keyPairDSA.data = bArrFromBase64;
            } catch (Exception unused) {
                throw new JSchException("The cipher 'aes256-cbc' is required, but it is not available.");
            }
        }
        return keyPairDSA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean parseHeader(com.jcraft.jsch.Buffer r8, java.util.Hashtable r9) {
        /*
            byte[] r0 = r8.buffer
            int r1 = r8.index
            r2 = r1
        L5:
            int r3 = r0.length
            r4 = 13
            r5 = 0
            if (r2 >= r3) goto L2d
            r3 = r0[r2]
            if (r3 != r4) goto L10
            goto L2d
        L10:
            r6 = 58
            if (r3 != r6) goto L2a
            java.lang.String r3 = new java.lang.String
            int r6 = r2 - r1
            r3.<init>(r0, r1, r6)
            int r1 = r2 + 1
            int r6 = r0.length
            if (r1 >= r6) goto L2e
            r6 = r0[r1]
            r7 = 32
            if (r6 != r7) goto L2e
            int r2 = r2 + 2
            r1 = r2
            goto L2e
        L2a:
            int r2 = r2 + 1
            goto L5
        L2d:
            r3 = r5
        L2e:
            r2 = 0
            if (r3 != 0) goto L32
            return r2
        L32:
            r6 = r1
        L33:
            int r7 = r0.length
            if (r6 >= r7) goto L53
            r7 = r0[r6]
            if (r7 != r4) goto L50
            java.lang.String r5 = new java.lang.String
            int r4 = r6 - r1
            r5.<init>(r0, r1, r4)
            int r1 = r6 + 1
            int r4 = r0.length
            if (r1 >= r4) goto L53
            r0 = r0[r1]
            r4 = 10
            if (r0 != r4) goto L53
            int r6 = r6 + 2
            r1 = r6
            goto L53
        L50:
            int r6 = r6 + 1
            goto L33
        L53:
            if (r5 == 0) goto L5a
            r9.put(r3, r5)
            r8.index = r1
        L5a:
            if (r5 == 0) goto L5d
            r2 = 1
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPair.parseHeader(com.jcraft.jsch.Buffer, java.util.Hashtable):boolean");
    }

    private static byte[] parseLines(Buffer buffer, int i7) {
        byte[] bArr;
        byte[] bArr2 = buffer.buffer;
        int i8 = buffer.index;
        byte[] bArr3 = null;
        while (true) {
            int i9 = i7 - 1;
            if (i7 <= 0) {
                break;
            }
            int i10 = i8;
            while (true) {
                if (bArr2.length <= i10) {
                    break;
                }
                int i11 = i10 + 1;
                if (bArr2[i10] == 13) {
                    if (bArr3 == null) {
                        int i12 = (i11 - i8) - 1;
                        bArr = new byte[i12];
                        System.arraycopy(bArr2, i8, bArr, 0, i12);
                    } else {
                        bArr = new byte[((bArr3.length + i11) - i8) - 1];
                        System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
                        System.arraycopy(bArr2, i8, bArr, bArr3.length, (i11 - i8) - 1);
                        for (int i13 = 0; i13 < bArr3.length; i13++) {
                            bArr3[i13] = 0;
                        }
                    }
                    i10 = i11;
                    bArr3 = bArr;
                } else {
                    i10 = i11;
                }
            }
            if (bArr2[i10] == 10) {
                i10++;
            }
            i8 = i10;
            i7 = i9;
        }
        if (bArr3 != null) {
            buffer.index = i8;
        }
        return bArr3;
    }

    void copy(KeyPair keyPair) {
        this.publickeyblob = keyPair.publickeyblob;
        this.vendor = keyPair.vendor;
        this.publicKeyComment = keyPair.publicKeyComment;
        this.cipher = keyPair.cipher;
    }

    int countLength(int i7) {
        int i8 = 1;
        if (i7 <= 127) {
            return 1;
        }
        while (i7 > 0) {
            i7 >>>= 8;
            i8++;
        }
        return i8;
    }

    public void dispose() {
        Util.bzero(this.passphrase);
    }

    public void finalize() {
        dispose();
    }

    public abstract byte[] forSSHAgent() throws JSchException;

    synchronized byte[] genKey(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        try {
            if (this.cipher == null) {
                this.cipher = genCipher();
            }
            if (this.hash == null) {
                this.hash = genHash();
            }
            int blockSize = this.cipher.getBlockSize();
            bArr3 = new byte[blockSize];
            int blockSize2 = this.hash.getBlockSize();
            int i7 = ((blockSize / blockSize2) * blockSize2) + (blockSize % blockSize2 == 0 ? 0 : blockSize2);
            byte[] bArr4 = new byte[i7];
            try {
                int i8 = this.vendor;
                byte[] bArrDigest = null;
                if (i8 == 0) {
                    int length = 0;
                    while (length + blockSize2 <= i7) {
                        if (bArrDigest != null) {
                            this.hash.update(bArrDigest, 0, bArrDigest.length);
                        }
                        this.hash.update(bArr, 0, bArr.length);
                        HASH hash = this.hash;
                        int length2 = 8;
                        if (bArr2.length <= 8) {
                            length2 = bArr2.length;
                        }
                        hash.update(bArr2, 0, length2);
                        bArrDigest = this.hash.digest();
                        System.arraycopy(bArrDigest, 0, bArr4, length, bArrDigest.length);
                        length += bArrDigest.length;
                    }
                    System.arraycopy(bArr4, 0, bArr3, 0, blockSize);
                } else if (i8 == 1) {
                    int length3 = 0;
                    while (length3 + blockSize2 <= i7) {
                        if (bArrDigest != null) {
                            this.hash.update(bArrDigest, 0, bArrDigest.length);
                        }
                        this.hash.update(bArr, 0, bArr.length);
                        bArrDigest = this.hash.digest();
                        System.arraycopy(bArrDigest, 0, bArr4, length3, bArrDigest.length);
                        length3 += bArrDigest.length;
                    }
                    System.arraycopy(bArr4, 0, bArr3, 0, blockSize);
                } else if (i8 == 2) {
                    HASH hash2 = (HASH) Class.forName(JSch.getConfig("sha-1")).newInstance();
                    byte[] bArr5 = new byte[4];
                    bArr3 = new byte[40];
                    for (int i9 = 0; i9 < 2; i9++) {
                        hash2.init();
                        bArr5[3] = (byte) i9;
                        hash2.update(bArr5, 0, 4);
                        hash2.update(bArr, 0, bArr.length);
                        System.arraycopy(hash2.digest(), 0, bArr3, i9 * 20, 20);
                    }
                }
            } catch (Exception e8) {
                System.err.println(e8);
            }
        } catch (Throwable th) {
            throw th;
        }
        return bArr3;
    }

    abstract void generate(int i7) throws JSchException;

    abstract byte[] getBegin();

    abstract byte[] getEnd();

    public String getFingerPrint() {
        if (this.hash == null) {
            this.hash = genHash();
        }
        byte[] publicKeyBlob = getPublicKeyBlob();
        if (publicKeyBlob == null) {
            return null;
        }
        return Util.getFingerPrint(this.hash, publicKeyBlob);
    }

    abstract int getKeySize();

    public abstract int getKeyType();

    abstract byte[] getKeyTypeName();

    abstract byte[] getPrivateKey();

    public byte[] getPublicKeyBlob() {
        return this.publickeyblob;
    }

    public String getPublicKeyComment() {
        return this.publicKeyComment;
    }

    public abstract byte[] getSignature(byte[] bArr);

    public abstract Signature getVerifier();

    public boolean isEncrypted() {
        return this.encrypted;
    }

    abstract boolean parse(byte[] bArr);

    public void setPassphrase(String str) {
        if (str == null || str.length() == 0) {
            setPassphrase((byte[]) null);
        } else {
            setPassphrase(Util.str2byte(str));
        }
    }

    public void setPublicKeyComment(String str) {
        this.publicKeyComment = str;
    }

    int writeDATA(byte[] bArr, byte b8, int i7, byte[] bArr2) {
        bArr[i7] = b8;
        int iWriteLength = writeLength(bArr, i7 + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, iWriteLength, bArr2.length);
        return iWriteLength + bArr2.length;
    }

    int writeINTEGER(byte[] bArr, int i7, byte[] bArr2) {
        bArr[i7] = 2;
        int iWriteLength = writeLength(bArr, i7 + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, iWriteLength, bArr2.length);
        return iWriteLength + bArr2.length;
    }

    int writeLength(byte[] bArr, int i7, int i8) {
        int iCountLength = countLength(i8) - 1;
        if (iCountLength == 0) {
            int i9 = i7 + 1;
            bArr[i7] = (byte) i8;
            return i9;
        }
        bArr[i7] = (byte) (iCountLength | 128);
        int i10 = i7 + 1 + iCountLength;
        while (iCountLength > 0) {
            bArr[(r1 + iCountLength) - 1] = (byte) (i8 & 255);
            i8 >>>= 8;
            iCountLength--;
        }
        return i10;
    }

    int writeOCTETSTRING(byte[] bArr, int i7, byte[] bArr2) {
        bArr[i7] = 4;
        int iWriteLength = writeLength(bArr, i7 + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, iWriteLength, bArr2.length);
        return iWriteLength + bArr2.length;
    }

    public void writePrivateKey(OutputStream outputStream) {
        writePrivateKey(outputStream, (byte[]) null);
    }

    public void writePublicKey(OutputStream outputStream, String str) {
        byte[] publicKeyBlob = getPublicKeyBlob();
        byte[] base64 = Util.toBase64(publicKeyBlob, 0, publicKeyBlob.length);
        try {
            outputStream.write(getKeyTypeName());
            outputStream.write(space);
            outputStream.write(base64, 0, base64.length);
            outputStream.write(space);
            outputStream.write(Util.str2byte(str));
            outputStream.write(cr);
        } catch (Exception unused) {
        }
    }

    public void writeSECSHPublicKey(OutputStream outputStream, String str) {
        byte[] publicKeyBlob = getPublicKeyBlob();
        int i7 = 0;
        byte[] base64 = Util.toBase64(publicKeyBlob, 0, publicKeyBlob.length);
        try {
            outputStream.write(Util.str2byte("---- BEGIN SSH2 PUBLIC KEY ----"));
            byte[] bArr = cr;
            outputStream.write(bArr);
            outputStream.write(Util.str2byte("Comment: \"" + str + "\""));
            outputStream.write(bArr);
            while (i7 < base64.length) {
                int length = 70;
                if (base64.length - i7 < 70) {
                    length = base64.length - i7;
                }
                outputStream.write(base64, i7, length);
                outputStream.write(cr);
                i7 += length;
            }
            outputStream.write(Util.str2byte("---- END SSH2 PUBLIC KEY ----"));
            outputStream.write(cr);
        } catch (Exception unused) {
        }
    }

    int writeSEQUENCE(byte[] bArr, int i7, int i8) {
        bArr[i7] = 48;
        return writeLength(bArr, i7 + 1, i8);
    }

    public static KeyPair genKeyPair(JSch jSch, int i7, int i8) throws JSchException {
        KeyPair keyPairDSA = i7 == 1 ? new KeyPairDSA(jSch) : i7 == 2 ? new KeyPairRSA(jSch) : i7 == 3 ? new KeyPairECDSA(jSch) : null;
        if (keyPairDSA != null) {
            keyPairDSA.generate(i8);
        }
        return keyPairDSA;
    }

    public void writePrivateKey(OutputStream outputStream, byte[] bArr) {
        if (bArr == null) {
            bArr = this.passphrase;
        }
        byte[] privateKey = getPrivateKey();
        byte[][] bArr2 = new byte[1][];
        byte[] bArrEncrypt = encrypt(privateKey, bArr2, bArr);
        if (bArrEncrypt != privateKey) {
            Util.bzero(privateKey);
        }
        int i7 = 0;
        byte[] bArr3 = bArr2[0];
        byte[] base64 = Util.toBase64(bArrEncrypt, 0, bArrEncrypt.length);
        try {
            outputStream.write(getBegin());
            byte[] bArr4 = cr;
            outputStream.write(bArr4);
            if (bArr != null) {
                outputStream.write(header[0]);
                outputStream.write(bArr4);
                outputStream.write(header[1]);
                for (int i8 = 0; i8 < bArr3.length; i8++) {
                    outputStream.write(b2a((byte) ((bArr3[i8] >>> 4) & 15)));
                    outputStream.write(b2a((byte) (bArr3[i8] & 15)));
                }
                byte[] bArr5 = cr;
                outputStream.write(bArr5);
                outputStream.write(bArr5);
            }
            while (true) {
                if (i7 >= base64.length) {
                    break;
                }
                int i9 = i7 + 64;
                if (i9 >= base64.length) {
                    outputStream.write(base64, i7, base64.length - i7);
                    outputStream.write(cr);
                    break;
                } else {
                    outputStream.write(base64, i7, 64);
                    outputStream.write(cr);
                    i7 = i9;
                }
            }
            outputStream.write(getEnd());
            outputStream.write(cr);
        } catch (Exception unused) {
        }
    }

    public static KeyPair load(JSch jSch, String str, String str2) throws JSchException {
        String str3;
        byte[] bArrFromFile;
        try {
            byte[] bArrFromFile2 = Util.fromFile(str);
            if (str2 == null) {
                str3 = str + ".pub";
            } else {
                str3 = str2;
            }
            try {
                bArrFromFile = Util.fromFile(str3);
            } catch (IOException e8) {
                if (str2 != null) {
                    throw new JSchException(e8.toString(), e8);
                }
                bArrFromFile = null;
            }
            try {
                return load(jSch, bArrFromFile2, bArrFromFile);
            } finally {
                Util.bzero(bArrFromFile2);
            }
        } catch (IOException e9) {
            throw new JSchException(e9.toString(), e9);
        }
    }

    public void setPassphrase(byte[] bArr) {
        if (bArr != null && bArr.length == 0) {
            bArr = null;
        }
        this.passphrase = bArr;
    }

    public boolean decrypt(String str) {
        if (str != null && str.length() != 0) {
            return decrypt(Util.str2byte(str));
        }
        return !this.encrypted;
    }

    public void writePublicKey(String str, String str2) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        writePublicKey(fileOutputStream, str2);
        fileOutputStream.close();
    }

    public boolean decrypt(byte[] bArr) {
        boolean z7 = this.encrypted;
        if (!z7) {
            return true;
        }
        if (bArr == null) {
            return !z7;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        byte[] bArrDecrypt = decrypt(this.data, bArr2, this.iv);
        Util.bzero(bArr2);
        if (parse(bArrDecrypt)) {
            this.encrypted = false;
        }
        return !this.encrypted;
    }

    public void writeSECSHPublicKey(String str, String str2) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        writeSECSHPublicKey(fileOutputStream, str2);
        fileOutputStream.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x01e3, code lost:
    
        throw new com.jcraft.jsch.JSchException("invalid privatekey: " + r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0565, code lost:
    
        r9 = r11;
        r16 = r16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x06d2  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v105 */
    /* JADX WARN: Type inference failed for: r6v106 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.jcraft.jsch.KeyPair load(com.jcraft.jsch.JSch r19, byte[] r20, byte[] r21) throws com.jcraft.jsch.JSchException {
        /*
            Method dump skipped, instruction units count: 1800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPair.load(com.jcraft.jsch.JSch, byte[], byte[]):com.jcraft.jsch.KeyPair");
    }

    public void writePrivateKey(String str) throws IOException {
        writePrivateKey(str, (byte[]) null);
    }

    public void writePrivateKey(String str, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        writePrivateKey(fileOutputStream, bArr);
        fileOutputStream.close();
    }
}
