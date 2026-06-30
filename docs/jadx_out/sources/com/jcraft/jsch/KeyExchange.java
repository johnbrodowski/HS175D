package com.jcraft.jsch;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyExchange {
    static final int PROPOSAL_COMP_ALGS_CTOS = 6;
    static final int PROPOSAL_COMP_ALGS_STOC = 7;
    static final int PROPOSAL_ENC_ALGS_CTOS = 2;
    static final int PROPOSAL_ENC_ALGS_STOC = 3;
    static final int PROPOSAL_KEX_ALGS = 0;
    static final int PROPOSAL_LANG_CTOS = 8;
    static final int PROPOSAL_LANG_STOC = 9;
    static final int PROPOSAL_MAC_ALGS_CTOS = 4;
    static final int PROPOSAL_MAC_ALGS_STOC = 5;
    static final int PROPOSAL_MAX = 10;
    static final int PROPOSAL_SERVER_HOST_KEY_ALGS = 1;
    public static final int STATE_END = 0;
    static String enc_c2s = "blowfish-cbc";
    static String enc_s2c = "blowfish-cbc";
    static String kex = "diffie-hellman-group1-sha1";
    static String lang_c2s = "";
    static String lang_s2c = "";
    static String mac_c2s = "hmac-md5";
    static String mac_s2c = "hmac-md5";
    static String server_host_key = "ssh-rsa,ssh-dss";
    protected Session session = null;
    protected HASH sha = null;
    protected byte[] K = null;
    protected byte[] H = null;
    protected byte[] K_S = null;
    protected final int RSA = 0;
    protected final int DSS = 1;
    protected final int ECDSA = 2;
    private int type = 0;
    private String key_alg_name = "";

    protected static String[] guess(byte[] bArr, byte[] bArr2) {
        String[] strArr = new String[10];
        Buffer buffer = new Buffer(bArr);
        buffer.setOffSet(17);
        Buffer buffer2 = new Buffer(bArr2);
        buffer2.setOffSet(17);
        if (JSch.getLogger().isEnabled(1)) {
            for (int i7 = 0; i7 < 10; i7++) {
                JSch.getLogger().log(1, "kex: server: " + Util.byte2str(buffer.getString()));
            }
            for (int i8 = 0; i8 < 10; i8++) {
                JSch.getLogger().log(1, "kex: client: " + Util.byte2str(buffer2.getString()));
            }
            buffer.setOffSet(17);
            buffer2.setOffSet(17);
        }
        for (int i9 = 0; i9 < 10; i9++) {
            byte[] string = buffer.getString();
            byte[] string2 = buffer2.getString();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i10 >= string2.length) {
                    break;
                }
                while (i10 < string2.length && string2[i10] != 44) {
                    i10++;
                }
                if (i11 == i10) {
                    return null;
                }
                String strByte2str = Util.byte2str(string2, i11, i10 - i11);
                int i12 = 0;
                int i13 = 0;
                while (i12 < string.length) {
                    while (i12 < string.length && string[i12] != 44) {
                        i12++;
                    }
                    if (i13 == i12) {
                        return null;
                    }
                    if (strByte2str.equals(Util.byte2str(string, i13, i12 - i13))) {
                        strArr[i9] = strByte2str;
                        break;
                    }
                    i13 = i12 + 1;
                    i12 = i13;
                }
                i11 = i10 + 1;
                i10 = i11;
            }
            if (i10 == 0) {
                strArr[i9] = "";
            } else if (strArr[i9] == null) {
                return null;
            }
        }
        if (JSch.getLogger().isEnabled(1)) {
            JSch.getLogger().log(1, "kex: server->client " + strArr[3] + " " + strArr[5] + " " + strArr[7]);
            JSch.getLogger().log(1, "kex: client->server " + strArr[2] + " " + strArr[4] + " " + strArr[6]);
        }
        return strArr;
    }

    public String getFingerPrint() {
        HASH hash;
        try {
            hash = (HASH) Class.forName(this.session.getConfig("md5")).newInstance();
        } catch (Exception e8) {
            System.err.println("getFingerPrint: " + e8);
            hash = null;
        }
        return Util.getFingerPrint(hash, getHostKey());
    }

    byte[] getH() {
        return this.H;
    }

    HASH getHash() {
        return this.sha;
    }

    byte[] getHostKey() {
        return this.K_S;
    }

    byte[] getK() {
        return this.K;
    }

    public String getKeyAlgorithName() {
        return this.key_alg_name;
    }

    public String getKeyType() {
        int i7 = this.type;
        return i7 == 1 ? "DSA" : i7 == 0 ? "RSA" : "ECDSA";
    }

    public abstract int getState();

    public abstract void init(Session session, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception;

    public abstract boolean next(Buffer buffer) throws Exception;

    protected byte[] normalize(byte[] bArr) {
        if (bArr.length <= 1 || bArr[0] != 0 || (bArr[1] & 128) != 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        return normalize(bArr2);
    }

    protected boolean verify(String str, byte[] bArr, int i7, byte[] bArr2) throws Exception {
        SignatureECDSA signatureECDSA;
        SignatureDSA signatureDSA;
        SignatureRSA signatureRSA;
        SignatureECDSA signatureECDSA2 = null;
        SignatureRSA signatureRSA2 = null;
        SignatureDSA signatureDSA2 = null;
        if (str.equals("ssh-rsa")) {
            this.type = 0;
            this.key_alg_name = str;
            int i8 = i7 + 3;
            int i9 = ((bArr[i7 + 1] << 16) & 16711680) | ((bArr[i7] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[i7 + 2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
            int i10 = i7 + 4;
            int i11 = i9 | (bArr[i8] & 255);
            byte[] bArr3 = new byte[i11];
            System.arraycopy(bArr, i10, bArr3, 0, i11);
            int i12 = i10 + i11;
            int i13 = ((bArr[i12 + 1] << 16) & 16711680) | ((-16777216) & (bArr[i12] << 24)) | (65280 & (bArr[i12 + 2] << 8)) | (bArr[i12 + 3] & 255);
            byte[] bArr4 = new byte[i13];
            System.arraycopy(bArr, i12 + 4, bArr4, 0, i13);
            try {
                signatureRSA = (SignatureRSA) Class.forName(this.session.getConfig("signature.rsa")).newInstance();
            } catch (Exception e8) {
                e = e8;
            }
            try {
                signatureRSA.init();
            } catch (Exception e9) {
                e = e9;
                signatureRSA2 = signatureRSA;
                System.err.println(e);
                signatureRSA = signatureRSA2;
            }
            signatureRSA.setPubKey(bArr3, bArr4);
            signatureRSA.update(this.H);
            boolean zVerify = signatureRSA.verify(bArr2);
            if (!JSch.getLogger().isEnabled(1)) {
                return zVerify;
            }
            JSch.getLogger().log(1, "ssh_rsa_verify: signature " + zVerify);
            return zVerify;
        }
        if (!str.equals("ssh-dss")) {
            if (!str.equals("ecdsa-sha2-nistp256") && !str.equals("ecdsa-sha2-nistp384") && !str.equals("ecdsa-sha2-nistp521")) {
                System.err.println("unknown alg");
                return false;
            }
            this.type = 2;
            this.key_alg_name = str;
            int i14 = i7 + 3;
            int i15 = ((bArr[i7 + 1] << 16) & 16711680) | ((bArr[i7] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[i7 + 2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
            int i16 = i7 + 4;
            int i17 = i15 | (bArr[i14] & 255);
            System.arraycopy(bArr, i16, new byte[i17], 0, i17);
            int i18 = i16 + i17;
            int i19 = ((bArr[i18 + 1] << 16) & 16711680) | ((-16777216) & (bArr[i18] << 24)) | (65280 & (bArr[i18 + 2] << 8)) | (bArr[i18 + 3] & 255);
            int i20 = i18 + 5;
            int i21 = (i19 - 1) / 2;
            byte[] bArr5 = new byte[i21];
            System.arraycopy(bArr, i20, bArr5, 0, i21);
            byte[] bArr6 = new byte[i21];
            System.arraycopy(bArr, i20 + i21, bArr6, 0, i21);
            try {
                signatureECDSA = (SignatureECDSA) Class.forName(this.session.getConfig("signature.ecdsa")).newInstance();
            } catch (Exception e10) {
                e = e10;
            }
            try {
                signatureECDSA.init();
            } catch (Exception e11) {
                e = e11;
                signatureECDSA2 = signatureECDSA;
                System.err.println(e);
                signatureECDSA = signatureECDSA2;
            }
            signatureECDSA.setPubKey(bArr5, bArr6);
            signatureECDSA.update(this.H);
            return signatureECDSA.verify(bArr2);
        }
        this.type = 1;
        this.key_alg_name = str;
        int i22 = i7 + 3;
        int i23 = ((bArr[i7 + 1] << 16) & 16711680) | ((bArr[i7] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[i7 + 2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i24 = i7 + 4;
        int i25 = i23 | (bArr[i22] & 255);
        byte[] bArr7 = new byte[i25];
        System.arraycopy(bArr, i24, bArr7, 0, i25);
        int i26 = i24 + i25;
        int i27 = i26 + 3;
        int i28 = ((bArr[i26 + 1] << 16) & 16711680) | ((bArr[i26] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[i26 + 2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i29 = i26 + 4;
        int i30 = i28 | (bArr[i27] & 255);
        byte[] bArr8 = new byte[i30];
        System.arraycopy(bArr, i29, bArr8, 0, i30);
        int i31 = i29 + i30;
        int i32 = i31 + 3;
        int i33 = ((bArr[i31 + 1] << 16) & 16711680) | ((bArr[i31] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[i31 + 2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i34 = i31 + 4;
        int i35 = i33 | (bArr[i32] & 255);
        byte[] bArr9 = new byte[i35];
        System.arraycopy(bArr, i34, bArr9, 0, i35);
        int i36 = i34 + i35;
        int i37 = ((bArr[i36 + 1] << 16) & 16711680) | ((-16777216) & (bArr[i36] << 24)) | (65280 & (bArr[i36 + 2] << 8)) | (bArr[i36 + 3] & 255);
        byte[] bArr10 = new byte[i37];
        System.arraycopy(bArr, i36 + 4, bArr10, 0, i37);
        try {
            signatureDSA = (SignatureDSA) Class.forName(this.session.getConfig("signature.dss")).newInstance();
            try {
                signatureDSA.init();
            } catch (Exception e12) {
                e = e12;
                signatureDSA2 = signatureDSA;
                System.err.println(e);
                signatureDSA = signatureDSA2;
            }
        } catch (Exception e13) {
            e = e13;
        }
        signatureDSA.setPubKey(bArr10, bArr7, bArr8, bArr9);
        signatureDSA.update(this.H);
        boolean zVerify2 = signatureDSA.verify(bArr2);
        if (!JSch.getLogger().isEnabled(1)) {
            return zVerify2;
        }
        JSch.getLogger().log(1, "ssh_dss_verify: signature " + zVerify2);
        return zVerify2;
    }
}
