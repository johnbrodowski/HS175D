package y6;

import java.text.ParseException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private n f13222f;

    public g() {
        super("");
        this.f13221e = -1;
        super.a(null);
    }

    private boolean j(x6.g gVar, String str) {
        if (!f(str)) {
            return false;
        }
        gVar.k(str);
        String strE = e(2);
        String strE2 = e(1);
        gVar.i(strE);
        if ("PS".equals(strE2)) {
            gVar.n(0);
        } else {
            if (!"PO".equals(strE2) && !"PO-E".equals(strE2)) {
                return false;
            }
            gVar.n(1);
        }
        return true;
    }

    private boolean k(x6.g gVar, String str) {
        if (!f(str) || !e(3).equalsIgnoreCase("OUTPUT")) {
            return false;
        }
        gVar.k(str);
        gVar.i(e(2));
        gVar.n(0);
        return true;
    }

    private boolean l(x6.g gVar, String str) {
        if (!f(str) || !e(4).equalsIgnoreCase("OUTPUT")) {
            return false;
        }
        gVar.k(str);
        gVar.i(e(2));
        gVar.n(0);
        return true;
    }

    private boolean m(x6.g gVar, String str) {
        if (f(str)) {
            gVar.k(str);
            String strE = e(1);
            String str2 = e(2) + " " + e(3);
            gVar.i(strE);
            gVar.n(0);
            try {
                gVar.m(super.i(str2));
                return true;
            } catch (ParseException e8) {
                e8.printStackTrace();
            }
        }
        return false;
    }

    private boolean n(x6.g gVar, String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        gVar.k(str);
        gVar.i(str.split(" ")[0]);
        gVar.n(0);
        return true;
    }

    private boolean o(x6.g gVar, String str) {
        return this.f13222f.d(str) != null;
    }

    @Override // x6.i, x6.h
    public List c(List list) {
        if (list != null && list.size() > 0) {
            String str = (String) list.get(0);
            if (str.indexOf("Volume") >= 0 && str.indexOf("Dsname") >= 0) {
                p(0);
                super.g("\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s+[FV]\\S*\\s+\\S+\\s+\\S+\\s+(PS|PO|PO-E)\\s+(\\S+)\\s*");
            } else if (str.indexOf("Name") >= 0 && str.indexOf("Id") >= 0) {
                p(1);
                super.g("(\\S+)\\s+\\S+\\s+\\S+\\s+(\\S+)\\s+(\\S+)\\s+\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s*");
            } else if (str.indexOf("total") == 0) {
                p(2);
                this.f13222f = new n();
            } else if (str.indexOf("Spool Files") >= 30) {
                p(3);
                super.g("(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s*");
            } else if (str.indexOf("JOBNAME") != 0 || str.indexOf("JOBID") <= 8) {
                p(-1);
            } else {
                p(4);
                super.g("(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+).*");
            }
            if (this.f13221e != 3) {
                list.remove(0);
            }
        }
        return list;
    }

    @Override // x6.h
    public x6.g d(String str) {
        boolean zO;
        x6.g gVar = new x6.g();
        int i7 = this.f13221e;
        if (i7 == 0) {
            zO = j(gVar, str);
        } else if (i7 == 1) {
            boolean zM = m(gVar, str);
            zO = !zM ? n(gVar, str) : zM;
        } else {
            zO = i7 == 2 ? o(gVar, str) : i7 == 3 ? k(gVar, str) : i7 == 4 ? l(gVar, str) : false;
        }
        if (zO) {
            return gVar;
        }
        return null;
    }

    @Override // y6.b
    protected x6.d h() {
        return new x6.d("MVS", "yyyy/MM/dd HH:mm", null, null, null, null);
    }

    void p(int i7) {
        this.f13221e = i7;
    }
}
