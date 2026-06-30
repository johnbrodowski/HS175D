package e5;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private static byte[] a(String str, String str2) {
        if (!f.b(str) || !f.b(str2)) {
            return new byte[0];
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(str2.getBytes());
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException unused) {
            return new byte[0];
        }
    }

    private static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b8 : bArr) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b8 & 255)));
        }
        return sb.toString();
    }

    public static String c(String str) {
        return f.b(str) ? b(a("SHA-1", str)) : "";
    }
}
