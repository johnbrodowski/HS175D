package r4;

import android.util.Log;
import com.hy.syma.model.g;
import t4.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f10372a = false;

    public static void a(c cVar, byte[] bArr, int i7) {
        String strTrim = new String(bArr, 0, i7, "ISO-8859-1").trim();
        if (strTrim.charAt(0) == '{') {
            byte[] bArrH = z.h(bArr);
            strTrim = new String(bArrH, 0, bArrH.length, "ISO-8859-1").trim();
            if (f10372a) {
                Log.i("TCPDataUtil", "len:" + bArrH.length + " strISO1:" + strTrim + " \t\t\t\t\nresult: " + t4.c.b(bArrH));
            }
        } else if (f10372a) {
            Log.i("TCPDataUtil", "len:" + i7 + " strISO:" + strTrim + " \t\t\t\t\nresult: " + t4.c.b(strTrim.getBytes("ISO-8859-1")));
        }
        String[] strArrSplit = strTrim.split("\\}\\{");
        if (strArrSplit.length <= 1) {
            g gVarB = b(strTrim);
            if (gVarB != null) {
                if (cVar != null) {
                    cVar.d(gVarB);
                    return;
                }
                return;
            } else {
                if (cVar != null) {
                    cVar.e(strTrim.getBytes("ISO-8859-1"));
                    return;
                }
                return;
            }
        }
        for (int i8 = 0; i8 < strArrSplit.length; i8++) {
            String str = strArrSplit[i8];
            if (i8 > 0) {
                str = "{" + str;
            }
            if (i8 < strArrSplit.length - 1) {
                str = str + "}";
            }
            Log.i("TCPDataUtil", "getTcp:" + str);
            g gVarB2 = b(str);
            if (gVarB2 != null) {
                if (cVar != null) {
                    cVar.d(gVarB2);
                }
            } else if (cVar != null) {
                cVar.e(strTrim.getBytes("ISO-8859-1"));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0122 A[Catch: JSONException -> 0x00e9, TryCatch #3 {JSONException -> 0x00e9, blocks: (B:3:0x000c, B:7:0x0024, B:9:0x003c, B:11:0x0046, B:13:0x0055, B:35:0x0092, B:39:0x00ac, B:42:0x00bf, B:44:0x00c5, B:47:0x00d0, B:49:0x00d8, B:51:0x00e0, B:56:0x00ec, B:59:0x00f8, B:69:0x0136, B:73:0x0145, B:74:0x0148, B:76:0x0155, B:77:0x0173, B:60:0x0103, B:61:0x0107, B:64:0x0113, B:65:0x011e, B:66:0x0122, B:68:0x012c, B:34:0x008f, B:6:0x001b, B:4:0x0011), top: B:87:0x000c, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c A[Catch: JSONException -> 0x00e9, TryCatch #3 {JSONException -> 0x00e9, blocks: (B:3:0x000c, B:7:0x0024, B:9:0x003c, B:11:0x0046, B:13:0x0055, B:35:0x0092, B:39:0x00ac, B:42:0x00bf, B:44:0x00c5, B:47:0x00d0, B:49:0x00d8, B:51:0x00e0, B:56:0x00ec, B:59:0x00f8, B:69:0x0136, B:73:0x0145, B:74:0x0148, B:76:0x0155, B:77:0x0173, B:60:0x0103, B:61:0x0107, B:64:0x0113, B:65:0x011e, B:66:0x0122, B:68:0x012c, B:34:0x008f, B:6:0x001b, B:4:0x0011), top: B:87:0x000c, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0155 A[Catch: JSONException -> 0x00e9, TryCatch #3 {JSONException -> 0x00e9, blocks: (B:3:0x000c, B:7:0x0024, B:9:0x003c, B:11:0x0046, B:13:0x0055, B:35:0x0092, B:39:0x00ac, B:42:0x00bf, B:44:0x00c5, B:47:0x00d0, B:49:0x00d8, B:51:0x00e0, B:56:0x00ec, B:59:0x00f8, B:69:0x0136, B:73:0x0145, B:74:0x0148, B:76:0x0155, B:77:0x0173, B:60:0x0103, B:61:0x0107, B:64:0x0113, B:65:0x011e, B:66:0x0122, B:68:0x012c, B:34:0x008f, B:6:0x001b, B:4:0x0011), top: B:87:0x000c, inners: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.hy.syma.model.g b(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.a.b(java.lang.String):com.hy.syma.model.g");
    }
}
