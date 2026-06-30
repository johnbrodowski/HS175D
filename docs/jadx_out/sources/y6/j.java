package y6;

import java.text.ParseException;

/* JADX INFO: loaded from: classes.dex */
public class j extends b {
    public j(x6.d dVar) {
        super("\\s*([0-9]+)\\s*(\\s+|[A-Z]+)\\s*(DIR|\\s+)\\s*(\\S+)\\s+(\\S+)\\s+(\\S.*)");
        a(dVar);
    }

    @Override // x6.h
    public x6.g d(String str) {
        x6.g gVar = new x6.g();
        if (!f(str)) {
            return null;
        }
        String strE = e(1);
        String strE2 = e(2);
        String strE3 = e(3);
        String str2 = e(4) + " " + e(5);
        String strE4 = e(6);
        try {
            gVar.m(super.i(str2));
        } catch (ParseException unused) {
        }
        if (strE3.trim().equals("DIR") || strE2.trim().equals("DIR")) {
            gVar.n(1);
        } else {
            gVar.n(0);
        }
        gVar.i(strE4.trim());
        gVar.l(Long.parseLong(strE.trim()));
        return gVar;
    }

    @Override // y6.b
    protected x6.d h() {
        return new x6.d("OS/2", "MM-dd-yy HH:mm", null, null, null, null);
    }
}
