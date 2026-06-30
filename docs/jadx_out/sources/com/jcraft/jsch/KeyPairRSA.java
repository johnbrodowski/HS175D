package com.jcraft.jsch;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class KeyPairRSA extends KeyPair {
    private static final byte[] begin = Util.str2byte("-----BEGIN RSA PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END RSA PRIVATE KEY-----");
    private static final byte[] sshrsa = Util.str2byte("ssh-rsa");
    private byte[] c_array;
    private byte[] ep_array;
    private byte[] eq_array;
    private int key_size;
    private byte[] n_array;
    private byte[] p_array;
    private byte[] prv_array;
    private byte[] pub_array;
    private byte[] q_array;

    public KeyPairRSA(JSch jSch) {
        this(jSch, null, null, null);
    }

    static KeyPair fromSSHAgent(JSch jSch, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(8, "invalid key format");
        KeyPairRSA keyPairRSA = new KeyPairRSA(jSch, bytes[1], bytes[2], bytes[3]);
        keyPairRSA.c_array = bytes[4];
        keyPairRSA.p_array = bytes[5];
        keyPairRSA.q_array = bytes[6];
        keyPairRSA.publicKeyComment = new String(bytes[7]);
        keyPairRSA.vendor = 0;
        return keyPairRSA;
    }

    private byte[] getCArray() {
        if (this.c_array == null) {
            this.c_array = new BigInteger(this.q_array).modInverse(new BigInteger(this.p_array)).toByteArray();
        }
        return this.c_array;
    }

    private byte[] getEPArray() {
        if (this.ep_array == null) {
            this.ep_array = new BigInteger(this.prv_array).mod(new BigInteger(this.p_array).subtract(BigInteger.ONE)).toByteArray();
        }
        return this.ep_array;
    }

    private byte[] getEQArray() {
        if (this.eq_array == null) {
            this.eq_array = new BigInteger(this.prv_array).mod(new BigInteger(this.q_array).subtract(BigInteger.ONE)).toByteArray();
        }
        return this.eq_array;
    }

    @Override // com.jcraft.jsch.KeyPair
    public void dispose() {
        super.dispose();
        Util.bzero(this.prv_array);
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] forSSHAgent() throws JSchException {
        if (isEncrypted()) {
            throw new JSchException("key is encrypted.");
        }
        Buffer buffer = new Buffer();
        buffer.putString(sshrsa);
        buffer.putString(this.n_array);
        buffer.putString(this.pub_array);
        buffer.putString(this.prv_array);
        buffer.putString(getCArray());
        buffer.putString(this.p_array);
        buffer.putString(this.q_array);
        buffer.putString(Util.str2byte(this.publicKeyComment));
        int length = buffer.getLength();
        byte[] bArr = new byte[length];
        buffer.getByte(bArr, 0, length);
        return bArr;
    }

    @Override // com.jcraft.jsch.KeyPair
    void generate(int i7) throws JSchException {
        this.key_size = i7;
        try {
            KeyPairGenRSA keyPairGenRSA = (KeyPairGenRSA) Class.forName(JSch.getConfig("keypairgen.rsa")).newInstance();
            keyPairGenRSA.init(i7);
            this.pub_array = keyPairGenRSA.getE();
            this.prv_array = keyPairGenRSA.getD();
            this.n_array = keyPairGenRSA.getN();
            this.p_array = keyPairGenRSA.getP();
            this.q_array = keyPairGenRSA.getQ();
            this.ep_array = keyPairGenRSA.getEP();
            this.eq_array = keyPairGenRSA.getEQ();
            this.c_array = keyPairGenRSA.getC();
        } catch (Exception e8) {
            throw new JSchException(e8.toString(), e8);
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getBegin() {
        return begin;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getEnd() {
        return end;
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeySize() {
        return this.key_size;
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeyType() {
        return 2;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getKeyTypeName() {
        return sshrsa;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getPrivateKey() {
        int iCountLength = countLength(1) + 3 + countLength(this.n_array.length) + this.n_array.length + 1 + countLength(this.pub_array.length) + this.pub_array.length + 1 + countLength(this.prv_array.length) + this.prv_array.length + 1 + countLength(this.p_array.length) + this.p_array.length + 1 + countLength(this.q_array.length) + this.q_array.length + 1 + countLength(this.ep_array.length) + this.ep_array.length + 1 + countLength(this.eq_array.length) + this.eq_array.length + 1 + countLength(this.c_array.length) + this.c_array.length;
        byte[] bArr = new byte[countLength(iCountLength) + 1 + iCountLength];
        writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeSEQUENCE(bArr, 0, iCountLength), new byte[1]), this.n_array), this.pub_array), this.prv_array), this.p_array), this.q_array), this.ep_array), this.eq_array), this.c_array);
        return bArr;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPublicKeyBlob() {
        byte[] publicKeyBlob = super.getPublicKeyBlob();
        if (publicKeyBlob != null) {
            return publicKeyBlob;
        }
        byte[] bArr = this.pub_array;
        if (bArr == null) {
            return null;
        }
        return Buffer.fromBytes(new byte[][]{sshrsa, bArr, this.n_array}).buffer;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr) {
        try {
            SignatureRSA signatureRSA = (SignatureRSA) Class.forName(JSch.getConfig("signature.rsa")).newInstance();
            signatureRSA.init();
            signatureRSA.setPrvKey(this.prv_array, this.n_array);
            signatureRSA.update(bArr);
            return Buffer.fromBytes(new byte[][]{sshrsa, signatureRSA.sign()}).buffer;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier() {
        try {
            SignatureRSA signatureRSA = (SignatureRSA) Class.forName(JSch.getConfig("signature.rsa")).newInstance();
            signatureRSA.init();
            if (this.pub_array == null && this.n_array == null && getPublicKeyBlob() != null) {
                Buffer buffer = new Buffer(getPublicKeyBlob());
                buffer.getString();
                this.pub_array = buffer.getString();
                this.n_array = buffer.getString();
            }
            signatureRSA.setPubKey(this.pub_array, this.n_array);
            return signatureRSA;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    boolean parse(byte[] bArr) {
        int i7;
        try {
            int i8 = this.vendor;
            if (i8 == 2) {
                Buffer buffer = new Buffer(bArr);
                buffer.skip(bArr.length);
                try {
                    byte[][] bytes = buffer.getBytes(4, "");
                    this.prv_array = bytes[0];
                    this.p_array = bytes[1];
                    this.q_array = bytes[2];
                    this.c_array = bytes[3];
                    getEPArray();
                    getEQArray();
                    return true;
                } catch (JSchException unused) {
                    return false;
                }
            }
            if (i8 == 1) {
                if (bArr[0] == 48) {
                    return false;
                }
                Buffer buffer2 = new Buffer(bArr);
                this.pub_array = buffer2.getMPIntBits();
                this.prv_array = buffer2.getMPIntBits();
                this.n_array = buffer2.getMPIntBits();
                buffer2.getMPIntBits();
                this.p_array = buffer2.getMPIntBits();
                this.q_array = buffer2.getMPIntBits();
                if (this.n_array != null) {
                    this.key_size = new BigInteger(this.n_array).bitLength();
                }
                getEPArray();
                getEQArray();
                getCArray();
                return true;
            }
            byte b8 = bArr[1];
            if ((b8 & 128) != 0) {
                int i9 = b8 & 127;
                i7 = 2;
                while (true) {
                    int i10 = i9 - 1;
                    if (i9 <= 0) {
                        break;
                    }
                    int i11 = i7 + 1;
                    byte b9 = bArr[i7];
                    i7 = i11;
                    i9 = i10;
                }
            } else {
                i7 = 2;
            }
            if (bArr[i7] != 2) {
                return false;
            }
            int i12 = i7 + 1;
            int i13 = i7 + 2;
            int i14 = bArr[i12];
            int i15 = i14 & 255;
            if ((i14 & 128) != 0) {
                int i16 = i14 & 127;
                i15 = 0;
                while (true) {
                    int i17 = i16 - 1;
                    if (i16 <= 0) {
                        break;
                    }
                    int i18 = (i15 << 8) + (bArr[i13] & 255);
                    i13++;
                    i15 = i18;
                    i16 = i17;
                }
            }
            int i19 = i13 + i15;
            int i20 = i19 + 1;
            int i21 = i19 + 2;
            int i22 = bArr[i20];
            int i23 = i22 & 255;
            if ((i22 & 128) != 0) {
                int i24 = i22 & 127;
                i23 = 0;
                while (true) {
                    int i25 = i24 - 1;
                    if (i24 <= 0) {
                        break;
                    }
                    int i26 = (i23 << 8) + (bArr[i21] & 255);
                    i21++;
                    i23 = i26;
                    i24 = i25;
                }
            }
            byte[] bArr2 = new byte[i23];
            this.n_array = bArr2;
            System.arraycopy(bArr, i21, bArr2, 0, i23);
            int i27 = i21 + i23;
            int i28 = i27 + 1;
            int i29 = i27 + 2;
            int i30 = bArr[i28];
            int i31 = i30 & 255;
            if ((i30 & 128) != 0) {
                int i32 = i30 & 127;
                i31 = 0;
                while (true) {
                    int i33 = i32 - 1;
                    if (i32 <= 0) {
                        break;
                    }
                    int i34 = (i31 << 8) + (bArr[i29] & 255);
                    i29++;
                    i31 = i34;
                    i32 = i33;
                }
            }
            byte[] bArr3 = new byte[i31];
            this.pub_array = bArr3;
            System.arraycopy(bArr, i29, bArr3, 0, i31);
            int i35 = i29 + i31;
            int i36 = i35 + 1;
            int i37 = i35 + 2;
            int i38 = bArr[i36];
            int i39 = i38 & 255;
            if ((i38 & 128) != 0) {
                int i40 = i38 & 127;
                i39 = 0;
                while (true) {
                    int i41 = i40 - 1;
                    if (i40 <= 0) {
                        break;
                    }
                    int i42 = (i39 << 8) + (bArr[i37] & 255);
                    i37++;
                    i39 = i42;
                    i40 = i41;
                }
            }
            byte[] bArr4 = new byte[i39];
            this.prv_array = bArr4;
            System.arraycopy(bArr, i37, bArr4, 0, i39);
            int i43 = i37 + i39;
            int i44 = i43 + 1;
            int i45 = i43 + 2;
            int i46 = bArr[i44];
            int i47 = i46 & 255;
            if ((i46 & 128) != 0) {
                int i48 = i46 & 127;
                i47 = 0;
                while (true) {
                    int i49 = i48 - 1;
                    if (i48 <= 0) {
                        break;
                    }
                    int i50 = (i47 << 8) + (bArr[i45] & 255);
                    i45++;
                    i47 = i50;
                    i48 = i49;
                }
            }
            byte[] bArr5 = new byte[i47];
            this.p_array = bArr5;
            System.arraycopy(bArr, i45, bArr5, 0, i47);
            int i51 = i45 + i47;
            int i52 = i51 + 1;
            int i53 = i51 + 2;
            int i54 = bArr[i52];
            int i55 = i54 & 255;
            if ((i54 & 128) != 0) {
                int i56 = i54 & 127;
                i55 = 0;
                while (true) {
                    int i57 = i56 - 1;
                    if (i56 <= 0) {
                        break;
                    }
                    int i58 = (i55 << 8) + (bArr[i53] & 255);
                    i53++;
                    i55 = i58;
                    i56 = i57;
                }
            }
            byte[] bArr6 = new byte[i55];
            this.q_array = bArr6;
            System.arraycopy(bArr, i53, bArr6, 0, i55);
            int i59 = i53 + i55;
            int i60 = i59 + 1;
            int i61 = i59 + 2;
            int i62 = bArr[i60];
            int i63 = i62 & 255;
            if ((i62 & 128) != 0) {
                int i64 = i62 & 127;
                i63 = 0;
                while (true) {
                    int i65 = i64 - 1;
                    if (i64 <= 0) {
                        break;
                    }
                    int i66 = (i63 << 8) + (bArr[i61] & 255);
                    i61++;
                    i63 = i66;
                    i64 = i65;
                }
            }
            byte[] bArr7 = new byte[i63];
            this.ep_array = bArr7;
            System.arraycopy(bArr, i61, bArr7, 0, i63);
            int i67 = i61 + i63;
            int i68 = i67 + 1;
            int i69 = i67 + 2;
            int i70 = bArr[i68];
            int i71 = i70 & 255;
            if ((i70 & 128) != 0) {
                int i72 = i70 & 127;
                i71 = 0;
                while (true) {
                    int i73 = i72 - 1;
                    if (i72 <= 0) {
                        break;
                    }
                    int i74 = (i71 << 8) + (bArr[i69] & 255);
                    i69++;
                    i71 = i74;
                    i72 = i73;
                }
            }
            byte[] bArr8 = new byte[i71];
            this.eq_array = bArr8;
            System.arraycopy(bArr, i69, bArr8, 0, i71);
            int i75 = i69 + i71;
            int i76 = i75 + 1;
            int i77 = i75 + 2;
            int i78 = bArr[i76];
            int i79 = i78 & 255;
            if ((i78 & 128) != 0) {
                int i80 = i78 & 127;
                i79 = 0;
                while (true) {
                    int i81 = i80 - 1;
                    if (i80 <= 0) {
                        break;
                    }
                    int i82 = (i79 << 8) + (bArr[i77] & 255);
                    i77++;
                    i79 = i82;
                    i80 = i81;
                }
            }
            byte[] bArr9 = new byte[i79];
            this.c_array = bArr9;
            System.arraycopy(bArr, i77, bArr9, 0, i79);
            if (this.n_array != null) {
                this.key_size = new BigInteger(this.n_array).bitLength();
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    public KeyPairRSA(JSch jSch, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(jSch);
        this.key_size = 1024;
        this.n_array = bArr;
        this.pub_array = bArr2;
        this.prv_array = bArr3;
        if (bArr != null) {
            this.key_size = new BigInteger(bArr).bitLength();
        }
    }
}
