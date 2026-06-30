package y6;

import java.text.ParseException;

/* JADX INFO: loaded from: classes.dex */
public class k extends b {
    public k(x6.d dVar) {
        super("(\\S+)\\s+(\\d+)\\s+(\\S+)\\s+(\\S+)\\s+(\\*\\S+)\\s+(\\S+/?)\\s*");
        a(dVar);
    }

    @Override // x6.h
    public x6.g d(String str) {
        x6.g gVar = new x6.g();
        gVar.k(str);
        if (!f(str)) {
            return null;
        }
        String strE = e(1);
        String strE2 = e(2);
        StringBuilder sb = new StringBuilder();
        int i7 = 3;
        sb.append(e(3));
        sb.append(" ");
        sb.append(e(4));
        String string = sb.toString();
        String strE3 = e(5);
        String strE4 = e(6);
        try {
            gVar.m(super.i(string));
        } catch (ParseException unused) {
        }
        if (strE3.equalsIgnoreCase("*STMF")) {
            i7 = 0;
        } else if (strE3.equalsIgnoreCase("*DIR")) {
            i7 = 1;
        }
        gVar.n(i7);
        gVar.o(strE);
        try {
            gVar.l(Long.parseLong(strE2));
        } catch (NumberFormatException unused2) {
        }
        if (strE4.endsWith("/")) {
            strE4 = strE4.substring(0, strE4.length() - 1);
        }
        int iLastIndexOf = strE4.lastIndexOf(47);
        if (iLastIndexOf > -1) {
            strE4 = strE4.substring(iLastIndexOf + 1);
        }
        gVar.i(strE4);
        return gVar;
    }

    @Override // y6.b
    protected x6.d h() {
        return new x6.d("OS/400", "yy/MM/dd HH:mm:ss", null, null, null, null);
    }
}
