package y6;

import java.text.ParseException;

/* JADX INFO: loaded from: classes.dex */
public class h extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f13223e;

    public h(x6.d dVar) {
        super("(\\S+)\\s+(\\S+)\\s+(?:(<DIR>)|([0-9]+))\\s+(\\S.*)");
        a(dVar);
        x6.d dVar2 = new x6.d("WINDOWS", "MM-dd-yy kk:mm", null, null, null, null);
        dVar2.j("MM-dd-yy kk:mm");
        f fVar = new f();
        this.f13223e = fVar;
        fVar.a(dVar2);
    }

    @Override // x6.h
    public x6.g d(String str) {
        x6.g gVar = new x6.g();
        gVar.k(str);
        if (f(str)) {
            String str2 = e(1) + " " + e(2);
            String strE = e(3);
            String strE2 = e(4);
            String strE3 = e(5);
            try {
                try {
                    gVar.m(super.i(str2));
                } catch (ParseException unused) {
                    gVar.m(this.f13223e.b(str2));
                }
            } catch (ParseException unused2) {
            }
            if (strE3 != null && !strE3.equals(".") && !strE3.equals("..")) {
                gVar.i(strE3);
                if ("<DIR>".equals(strE)) {
                    gVar.n(1);
                    gVar.l(0L);
                } else {
                    gVar.n(0);
                    if (strE2 != null) {
                        gVar.l(Long.parseLong(strE2));
                    }
                }
                return gVar;
            }
        }
        return null;
    }

    @Override // y6.b
    public x6.d h() {
        return new x6.d("WINDOWS", "MM-dd-yy hh:mma", null, null, null, null);
    }
}
