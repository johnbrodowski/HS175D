package o;

import f0.e0;
import h.o;
import java.io.BufferedReader;
import java.io.IOException;
import n.l;

/* JADX INFO: loaded from: classes.dex */
public class g extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f9520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a0.a f9521c;

    public static class a extends g.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f9522b = "i ";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9523c = 1024;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String[] f9524d = {"png", "PNG", "jpeg", "JPEG", "jpg", "JPG", "cim", "CIM", "etc1", "ETC1", "ktx", "KTX", "zktx", "ZKTX"};
    }

    public g(h.f fVar) {
        super(fVar);
        this.f9520b = new a();
        this.f9521c = new a0.a();
    }

    @Override // h.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public f0.a a(String str, m.a aVar, a aVar2) {
        String strG;
        String[] strArr;
        if (aVar2 == null) {
            aVar2 = this.f9520b;
        }
        try {
            BufferedReader bufferedReaderQ = aVar.q(aVar2.f9523c);
            while (true) {
                String line = bufferedReaderQ.readLine();
                if (line == null) {
                    strG = null;
                    break;
                }
                if (line.startsWith(aVar2.f9522b)) {
                    strG = line.substring(aVar2.f9522b.length());
                    break;
                }
            }
            bufferedReaderQ.close();
            if (strG == null && (strArr = aVar2.f9524d) != null) {
                for (String str2 : strArr) {
                    m.a aVarS = aVar.s(aVar.h().concat("." + str2));
                    if (aVarS.c()) {
                        strG = aVarS.g();
                    }
                }
            }
            if (strG == null) {
                return null;
            }
            f0.a aVar3 = new f0.a(1);
            aVar3.a(new g.a(aVar.s(strG), l.class));
            return aVar3;
        } catch (IOException e8) {
            throw new f0.j("Error reading " + str, e8);
        }
    }

    @Override // h.o
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f c(g.d dVar, String str, m.a aVar, a aVar2) {
        return f(new j((l) dVar.i((String) dVar.l(str).e())), aVar);
    }

    public f f(j jVar, m.a aVar) {
        String line;
        BufferedReader bufferedReaderQ = aVar.q(256);
        do {
            try {
                try {
                    line = bufferedReaderQ.readLine();
                    if (line == null) {
                        e0.a(bufferedReaderQ);
                        throw new f0.j("Polygon shape not found: " + aVar);
                    }
                } catch (IOException e8) {
                    throw new f0.j("Error reading polygon shape file: " + aVar, e8);
                }
            } catch (Throwable th) {
                e0.a(bufferedReaderQ);
                throw th;
            }
        } while (!line.startsWith("s"));
        String[] strArrSplit = line.substring(1).trim().split(",");
        int length = strArrSplit.length;
        float[] fArr = new float[length];
        for (int i7 = 0; i7 < length; i7++) {
            fArr[i7] = Float.parseFloat(strArrSplit[i7]);
        }
        f fVar = new f(jVar, fArr, this.f9521c.c(fArr).f());
        e0.a(bufferedReaderQ);
        return fVar;
    }
}
