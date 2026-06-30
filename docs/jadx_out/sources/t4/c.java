package t4;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static String a(byte b8) {
        String hexString = Integer.toHexString(b8 & 255);
        if (hexString.length() != 1) {
            return hexString;
        }
        return "0" + hexString;
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < bArr.length; i7++) {
            String hexString = Integer.toHexString(bArr[i7] & 255);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            if (i7 % 2 == 0) {
                sb.append(" ");
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String c(byte[] bArr, int i7) {
        StringBuilder sb = new StringBuilder();
        if (i7 > bArr.length) {
            i7 = bArr.length;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            String hexString = Integer.toHexString(bArr[i8] & 255);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String d(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b8 : bArr) {
            String hexString = Integer.toHexString(b8 & 255);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    private static byte e(char c8) {
        return (byte) "0123456789ABCDEF".indexOf(c8);
    }

    public static byte[] f(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 * 2;
            bArr[i7] = (byte) (e(charArray[i8 + 1]) | (e(charArray[i8]) << 4));
        }
        return bArr;
    }
}
