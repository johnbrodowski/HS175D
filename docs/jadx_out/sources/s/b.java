package s;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import u.j;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0.a f10468a = new f0.a();

    b() {
    }

    public u.c a(String str) {
        for (u.c cVar : this.f10468a) {
            if (cVar.f12206a.equals(str)) {
                return cVar;
            }
        }
        u.c cVar2 = new u.c();
        cVar2.f12206a = str;
        cVar2.f12208c = new n.b(n.b.f9080e);
        this.f10468a.a(cVar2);
        return cVar2;
    }

    public void b(m.a aVar) {
        n.b bVar = n.b.f9080e;
        if (aVar == null || !aVar.c()) {
            return;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(aVar.m()), 4096);
        String strReplace = "default";
        String strJ = null;
        float f7 = 1.0f;
        float f8 = 0.0f;
        n.b bVar2 = bVar;
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.length() > 0 && line.charAt(0) == '\t') {
                    line = line.substring(1).trim();
                }
                String[] strArrSplit = line.split("\\s+");
                if (strArrSplit[0].length() != 0 && strArrSplit[0].charAt(0) != '#') {
                    String lowerCase = strArrSplit[0].toLowerCase();
                    if (lowerCase.equals("newmtl")) {
                        u.c cVar = new u.c();
                        cVar.f12206a = strReplace;
                        cVar.f12208c = new n.b(bVar);
                        cVar.f12209d = new n.b(bVar2);
                        cVar.f12213h = f7;
                        cVar.f12212g = f8;
                        if (strJ != null) {
                            j jVar = new j();
                            jVar.f12242e = 2;
                            jVar.f12239b = new String(strJ);
                            if (cVar.f12214i == null) {
                                cVar.f12214i = new f0.a(1);
                            }
                            cVar.f12214i.a(jVar);
                        }
                        this.f10468a.a(cVar);
                        strReplace = strArrSplit.length > 1 ? strArrSplit[1].replace('.', '_') : "default";
                        bVar = n.b.f9080e;
                        bVar2 = bVar;
                        f7 = 1.0f;
                        f8 = 0.0f;
                    } else if (lowerCase.equals("kd") || lowerCase.equals("ks")) {
                        float f9 = Float.parseFloat(strArrSplit[1]);
                        float f10 = Float.parseFloat(strArrSplit[2]);
                        float f11 = Float.parseFloat(strArrSplit[3]);
                        float f12 = strArrSplit.length > 4 ? Float.parseFloat(strArrSplit[4]) : 1.0f;
                        if (strArrSplit[0].toLowerCase().equals("kd")) {
                            bVar = new n.b();
                            bVar.d(f9, f10, f11, f12);
                        } else {
                            bVar2 = new n.b();
                            bVar2.d(f9, f10, f11, f12);
                        }
                    } else if (lowerCase.equals("tr") || lowerCase.equals("d")) {
                        f7 = Float.parseFloat(strArrSplit[1]);
                    } else if (lowerCase.equals("ns")) {
                        f8 = Float.parseFloat(strArrSplit[1]);
                    } else if (lowerCase.equals("map_kd")) {
                        strJ = aVar.i().a(strArrSplit[1]).j();
                    }
                }
            } catch (IOException unused) {
                return;
            }
        }
        bufferedReader.close();
        u.c cVar2 = new u.c();
        cVar2.f12206a = strReplace;
        cVar2.f12208c = new n.b(bVar);
        cVar2.f12209d = new n.b(bVar2);
        cVar2.f12213h = f7;
        cVar2.f12212g = f8;
        if (strJ != null) {
            j jVar2 = new j();
            jVar2.f12242e = 2;
            jVar2.f12239b = new String(strJ);
            if (cVar2.f12214i == null) {
                cVar2.f12214i = new f0.a(1);
            }
            cVar2.f12214i.a(jVar2);
        }
        this.f10468a.a(cVar2);
    }
}
