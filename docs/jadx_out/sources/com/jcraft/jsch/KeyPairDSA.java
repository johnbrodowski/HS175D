package com.jcraft.jsch;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class KeyPairDSA extends KeyPair {
    private static final byte[] begin = Util.str2byte("-----BEGIN DSA PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END DSA PRIVATE KEY-----");
    private static final byte[] sshdss = Util.str2byte("ssh-dss");
    private byte[] G_array;
    private byte[] P_array;
    private byte[] Q_array;
    private int key_size;
    private byte[] prv_array;
    private byte[] pub_array;

    public KeyPairDSA(JSch jSch) {
        this(jSch, null, null, null, null, null);
    }

    static KeyPair fromSSHAgent(JSch jSch, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(7, "invalid key format");
        KeyPairDSA keyPairDSA = new KeyPairDSA(jSch, bytes[1], bytes[2], bytes[3], bytes[4], bytes[5]);
        keyPairDSA.publicKeyComment = new String(bytes[6]);
        keyPairDSA.vendor = 0;
        return keyPairDSA;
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
        buffer.putString(sshdss);
        buffer.putString(this.P_array);
        buffer.putString(this.Q_array);
        buffer.putString(this.G_array);
        buffer.putString(this.pub_array);
        buffer.putString(this.prv_array);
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
            KeyPairGenDSA keyPairGenDSA = (KeyPairGenDSA) Class.forName(JSch.getConfig("keypairgen.dsa")).newInstance();
            keyPairGenDSA.init(i7);
            this.P_array = keyPairGenDSA.getP();
            this.Q_array = keyPairGenDSA.getQ();
            this.G_array = keyPairGenDSA.getG();
            this.pub_array = keyPairGenDSA.getY();
            this.prv_array = keyPairGenDSA.getX();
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
        return 1;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getKeyTypeName() {
        return sshdss;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getPrivateKey() {
        int iCountLength = countLength(1) + 3 + countLength(this.P_array.length) + this.P_array.length + 1 + countLength(this.Q_array.length) + this.Q_array.length + 1 + countLength(this.G_array.length) + this.G_array.length + 1 + countLength(this.pub_array.length) + this.pub_array.length + 1 + countLength(this.prv_array.length) + this.prv_array.length;
        byte[] bArr = new byte[countLength(iCountLength) + 1 + iCountLength];
        writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeSEQUENCE(bArr, 0, iCountLength), new byte[1]), this.P_array), this.Q_array), this.G_array), this.pub_array), this.prv_array);
        return bArr;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPublicKeyBlob() {
        byte[] publicKeyBlob = super.getPublicKeyBlob();
        if (publicKeyBlob != null) {
            return publicKeyBlob;
        }
        byte[] bArr = this.P_array;
        if (bArr == null) {
            return null;
        }
        return Buffer.fromBytes(new byte[][]{sshdss, bArr, this.Q_array, this.G_array, this.pub_array}).buffer;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr) {
        try {
            SignatureDSA signatureDSA = (SignatureDSA) Class.forName(JSch.getConfig("signature.dss")).newInstance();
            signatureDSA.init();
            signatureDSA.setPrvKey(this.prv_array, this.P_array, this.Q_array, this.G_array);
            signatureDSA.update(bArr);
            return Buffer.fromBytes(new byte[][]{sshdss, signatureDSA.sign()}).buffer;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier() {
        try {
            SignatureDSA signatureDSA = (SignatureDSA) Class.forName(JSch.getConfig("signature.dss")).newInstance();
            signatureDSA.init();
            if (this.pub_array == null && this.P_array == null && getPublicKeyBlob() != null) {
                Buffer buffer = new Buffer(getPublicKeyBlob());
                buffer.getString();
                this.P_array = buffer.getString();
                this.Q_array = buffer.getString();
                this.G_array = buffer.getString();
                this.pub_array = buffer.getString();
            }
            signatureDSA.setPubKey(this.pub_array, this.P_array, this.Q_array, this.G_array);
            return signatureDSA;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    boolean parse(byte[] bArr) {
        int i7;
        try {
            int i8 = this.vendor;
            if (i8 == 1) {
                if (bArr[0] == 48) {
                    return false;
                }
                Buffer buffer = new Buffer(bArr);
                buffer.getInt();
                this.P_array = buffer.getMPIntBits();
                this.G_array = buffer.getMPIntBits();
                this.Q_array = buffer.getMPIntBits();
                this.pub_array = buffer.getMPIntBits();
                this.prv_array = buffer.getMPIntBits();
                if (this.P_array != null) {
                    this.key_size = new BigInteger(this.P_array).bitLength();
                }
                return true;
            }
            if (i8 == 2) {
                Buffer buffer2 = new Buffer(bArr);
                buffer2.skip(bArr.length);
                try {
                    this.prv_array = buffer2.getBytes(1, "")[0];
                    return true;
                } catch (JSchException unused) {
                    return false;
                }
            }
            if (bArr[0] != 48) {
                return false;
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
            this.P_array = bArr2;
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
            this.Q_array = bArr3;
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
            this.G_array = bArr4;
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
            this.pub_array = bArr5;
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
            this.prv_array = bArr6;
            System.arraycopy(bArr, i53, bArr6, 0, i55);
            if (this.P_array != null) {
                this.key_size = new BigInteger(this.P_array).bitLength();
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    public KeyPairDSA(JSch jSch, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(jSch);
        this.key_size = 1024;
        this.P_array = bArr;
        this.Q_array = bArr2;
        this.G_array = bArr3;
        this.pub_array = bArr4;
        this.prv_array = bArr5;
        if (bArr != null) {
            this.key_size = new BigInteger(bArr).bitLength();
        }
    }
}
