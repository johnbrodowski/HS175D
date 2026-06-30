package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public class HostKey {
    public static final int ECDSA256 = 3;
    public static final int ECDSA384 = 4;
    public static final int ECDSA521 = 5;
    protected static final int GUESS = 0;
    public static final int SSHDSS = 1;
    public static final int SSHRSA = 2;
    static final int UNKNOWN = 6;
    private static final byte[][] names = {Util.str2byte("ssh-dss"), Util.str2byte("ssh-rsa"), Util.str2byte("ecdsa-sha2-nistp256"), Util.str2byte("ecdsa-sha2-nistp384"), Util.str2byte("ecdsa-sha2-nistp521")};
    protected String comment;
    protected String host;
    protected byte[] key;
    protected String marker;
    protected int type;

    public HostKey(String str, byte[] bArr) throws JSchException {
        this(str, 0, bArr);
    }

    private boolean isIncluded(String str) {
        String str2 = this.host;
        int length = str2.length();
        int length2 = str.length();
        int i7 = 0;
        while (i7 < length) {
            int iIndexOf = str2.indexOf(44, i7);
            if (iIndexOf == -1) {
                if (length2 != length - i7) {
                    return false;
                }
                return str2.regionMatches(true, i7, str, 0, length2);
            }
            if (length2 == iIndexOf - i7 && str2.regionMatches(true, i7, str, 0, length2)) {
                return true;
            }
            i7 = iIndexOf + 1;
        }
        return false;
    }

    protected static int name2type(String str) {
        int i7 = 0;
        while (true) {
            byte[][] bArr = names;
            if (i7 >= bArr.length) {
                return 6;
            }
            if (Util.byte2str(bArr[i7]).equals(str)) {
                return i7 + 1;
            }
            i7++;
        }
    }

    public String getComment() {
        return this.comment;
    }

    public String getFingerPrint(JSch jSch) {
        HASH hash;
        try {
            hash = (HASH) Class.forName(JSch.getConfig("md5")).newInstance();
        } catch (Exception e8) {
            System.err.println("getFingerPrint: " + e8);
            hash = null;
        }
        return Util.getFingerPrint(hash, this.key);
    }

    public String getHost() {
        return this.host;
    }

    public String getKey() {
        byte[] bArr = this.key;
        return Util.byte2str(Util.toBase64(bArr, 0, bArr.length));
    }

    public String getMarker() {
        return this.marker;
    }

    public String getType() {
        int i7 = this.type;
        return (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5) ? Util.byte2str(names[i7 - 1]) : "UNKNOWN";
    }

    boolean isMatched(String str) {
        return isIncluded(str);
    }

    public HostKey(String str, int i7, byte[] bArr) throws JSchException {
        this(str, i7, bArr, null);
    }

    public HostKey(String str, int i7, byte[] bArr, String str2) throws JSchException {
        this("", str, i7, bArr, str2);
    }

    public HostKey(String str, String str2, int i7, byte[] bArr, String str3) throws JSchException {
        this.marker = str;
        this.host = str2;
        if (i7 == 0) {
            byte b8 = bArr[8];
            if (b8 == 100) {
                this.type = 1;
            } else if (b8 == 114) {
                this.type = 2;
            } else if (b8 == 97 && bArr[20] == 50) {
                this.type = 3;
            } else if (b8 == 97 && bArr[20] == 51) {
                this.type = 4;
            } else {
                if (b8 != 97 || bArr[20] != 53) {
                    throw new JSchException("invalid key type");
                }
                this.type = 5;
            }
        } else {
            this.type = i7;
        }
        this.key = bArr;
        this.comment = str3;
    }
}
