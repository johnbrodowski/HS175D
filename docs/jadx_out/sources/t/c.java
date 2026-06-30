package t;

import a0.i;
import com.badlogic.gdx.math.Matrix4;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10623a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10625c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected c f10632j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10624b = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f10626d = new i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0.f f10627e = new a0.f(0.0f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f10628f = new i(1.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix4 f10629g = new Matrix4();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix4 f10630h = new Matrix4();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f0.a f10631i = new f0.a(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f0.a f10633k = new f0.a(2);

    public static c f(f0.a aVar, String str, boolean z7, boolean z8) {
        int i7 = aVar.f7834b;
        if (z8) {
            for (int i8 = 0; i8 < i7; i8++) {
                c cVar = (c) aVar.get(i8);
                if (cVar.f10623a.equalsIgnoreCase(str)) {
                    return cVar;
                }
            }
        } else {
            for (int i9 = 0; i9 < i7; i9++) {
                c cVar2 = (c) aVar.get(i9);
                if (cVar2.f10623a.equals(str)) {
                    return cVar2;
                }
            }
        }
        if (!z7) {
            return null;
        }
        for (int i10 = 0; i10 < i7; i10++) {
            c cVarF = f(((c) aVar.get(i10)).f10633k, str, true, z8);
            if (cVarF != null) {
                return cVarF;
            }
        }
        return null;
    }

    public int a(c cVar) {
        return h(-1, cVar);
    }

    public void b(boolean z7) {
        Matrix4[] matrix4Arr;
        int i7;
        for (f fVar : this.f10631i) {
            f0.b bVar = fVar.f10642c;
            if (bVar != null && (matrix4Arr = fVar.f10643d) != null && (i7 = bVar.f7857c) == matrix4Arr.length) {
                for (int i8 = 0; i8 < i7; i8++) {
                    fVar.f10643d[i8].k(((c[]) fVar.f10642c.f7855a)[i8].f10630h).c(((Matrix4[]) fVar.f10642c.f7856b)[i8]);
                }
            }
        }
        if (z7) {
            Iterator it = this.f10633k.iterator();
            while (it.hasNext()) {
                ((c) it.next()).b(true);
            }
        }
    }

    public Matrix4 c() {
        if (!this.f10625c) {
            this.f10629g.j(this.f10626d, this.f10627e, this.f10628f);
        }
        return this.f10629g;
    }

    public void d(boolean z7) {
        c();
        e();
        if (z7) {
            Iterator it = this.f10633k.iterator();
            while (it.hasNext()) {
                ((c) it.next()).d(true);
            }
        }
    }

    public Matrix4 e() {
        c cVar;
        if (!this.f10624b || (cVar = this.f10632j) == null) {
            this.f10630h.k(this.f10629g);
        } else {
            this.f10630h.k(cVar.f10630h).c(this.f10629g);
        }
        return this.f10630h;
    }

    public c g() {
        return this.f10632j;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int h(int r3, t.c r4) {
        /*
            r2 = this;
            r0 = r2
        L1:
            if (r0 == 0) goto L12
            if (r0 == r4) goto La
            t.c r0 = r0.g()
            goto L1
        La:
            f0.j r3 = new f0.j
            java.lang.String r4 = "Cannot add a parent as a child"
            r3.<init>(r4)
            throw r3
        L12:
            t.c r0 = r4.g()
            if (r0 == 0) goto L27
            boolean r0 = r0.i(r4)
            if (r0 == 0) goto L1f
            goto L27
        L1f:
            f0.j r3 = new f0.j
            java.lang.String r4 = "Could not remove child from its current parent"
            r3.<init>(r4)
            throw r3
        L27:
            if (r3 < 0) goto L34
            f0.a r0 = r2.f10633k
            int r1 = r0.f7834b
            if (r3 < r1) goto L30
            goto L34
        L30:
            r0.f(r3, r4)
            goto L3c
        L34:
            f0.a r3 = r2.f10633k
            int r0 = r3.f7834b
            r3.a(r4)
            r3 = r0
        L3c:
            r4.f10632j = r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: t.c.h(int, t.c):int");
    }

    public boolean i(c cVar) {
        if (!this.f10633k.h(cVar, true)) {
            return false;
        }
        cVar.f10632j = null;
        return true;
    }
}
