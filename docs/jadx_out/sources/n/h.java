package n;

import com.badlogic.gdx.math.Matrix4;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h implements f0.f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Map f9118g = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final y.j f9119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final y.e f9120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f9121c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f9123e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0.i f9124f = new a0.i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f9122d = false;

    public h(boolean z7, int i7, int i8, p pVar) {
        this.f9119a = o(z7, i7, pVar);
        this.f9120b = new y.d(z7, i8);
        e(f.f.f7817a, this);
    }

    private static void e(f.a aVar, h hVar) {
        Map map = f9118g;
        f0.a aVar2 = (f0.a) map.get(aVar);
        if (aVar2 == null) {
            aVar2 = new f0.a();
        }
        aVar2.a(hVar);
        map.put(aVar, aVar2);
    }

    public static void g(f.a aVar) {
        f9118g.remove(aVar);
    }

    public static String k() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed meshes/app: { ");
        Iterator it = f9118g.keySet().iterator();
        while (it.hasNext()) {
            sb.append(((f0.a) f9118g.get((f.a) it.next())).f7834b);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void n(f.a aVar) {
        f0.a aVar2 = (f0.a) f9118g.get(aVar);
        if (aVar2 == null) {
            return;
        }
        for (int i7 = 0; i7 < aVar2.f7834b; i7++) {
            ((h) aVar2.get(i7)).f9119a.a();
            ((h) aVar2.get(i7)).f9120b.a();
        }
    }

    private y.j o(boolean z7, int i7, p pVar) {
        return f.f.f7824h != null ? new y.i(z7, i7, pVar) : new y.h(z7, i7, pVar);
    }

    public int b() {
        return this.f9120b.b();
    }

    public int c() {
        return this.f9119a.c();
    }

    @Override // f0.f
    public void dispose() {
        Map map = f9118g;
        if (map.get(f.f.f7817a) != null) {
            ((f0.a) map.get(f.f.f7817a)).h(this, true);
        }
        this.f9119a.dispose();
        this.f9120b.dispose();
    }

    public b0.a f(b0.a aVar, int i7, int i8) {
        return h(aVar.e(), i7, i8);
    }

    public b0.a h(b0.a aVar, int i7, int i8) {
        return i(aVar, i7, i8, null);
    }

    public b0.a i(b0.a aVar, int i7, int i8, Matrix4 matrix4) {
        int i9;
        int iB = b();
        int iC = c();
        if (iB != 0) {
            iC = iB;
        }
        if (i7 < 0 || i8 < 1 || (i9 = i7 + i8) > iC) {
            throw new f0.j("Invalid part specified ( offset=" + i7 + ", count=" + i8 + ", max=" + iC + " )");
        }
        FloatBuffer buffer = this.f9119a.getBuffer();
        ShortBuffer buffer2 = this.f9120b.getBuffer();
        o oVarL = l(1);
        int i10 = oVarL.f9174e / 4;
        int i11 = this.f9119a.d().f9179b / 4;
        int i12 = oVarL.f9171b;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3) {
                    if (iB > 0) {
                        while (i7 < i9) {
                            int i13 = (buffer2.get(i7) * i11) + i10;
                            this.f9124f.n(buffer.get(i13), buffer.get(i13 + 1), buffer.get(i13 + 2));
                            if (matrix4 != null) {
                                this.f9124f.j(matrix4);
                            }
                            aVar.b(this.f9124f);
                            i7++;
                        }
                    } else {
                        while (i7 < i9) {
                            int i14 = (i7 * i11) + i10;
                            this.f9124f.n(buffer.get(i14), buffer.get(i14 + 1), buffer.get(i14 + 2));
                            if (matrix4 != null) {
                                this.f9124f.j(matrix4);
                            }
                            aVar.b(this.f9124f);
                            i7++;
                        }
                    }
                }
            } else if (iB > 0) {
                while (i7 < i9) {
                    int i15 = (buffer2.get(i7) * i11) + i10;
                    this.f9124f.n(buffer.get(i15), buffer.get(i15 + 1), 0.0f);
                    if (matrix4 != null) {
                        this.f9124f.j(matrix4);
                    }
                    aVar.b(this.f9124f);
                    i7++;
                }
            } else {
                while (i7 < i9) {
                    int i16 = (i7 * i11) + i10;
                    this.f9124f.n(buffer.get(i16), buffer.get(i16 + 1), 0.0f);
                    if (matrix4 != null) {
                        this.f9124f.j(matrix4);
                    }
                    aVar.b(this.f9124f);
                    i7++;
                }
            }
        } else if (iB > 0) {
            while (i7 < i9) {
                this.f9124f.n(buffer.get((buffer2.get(i7) * i11) + i10), 0.0f, 0.0f);
                if (matrix4 != null) {
                    this.f9124f.j(matrix4);
                }
                aVar.b(this.f9124f);
                i7++;
            }
        } else {
            while (i7 < i9) {
                this.f9124f.n(buffer.get((i7 * i11) + i10), 0.0f, 0.0f);
                if (matrix4 != null) {
                    this.f9124f.j(matrix4);
                }
                aVar.b(this.f9124f);
                i7++;
            }
        }
        return aVar;
    }

    public ShortBuffer j() {
        return this.f9120b.getBuffer();
    }

    public o l(int i7) {
        p pVarD = this.f9119a.d();
        int size = pVarD.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (pVarD.c(i8).f9170a == i7) {
                return pVarD.c(i8);
            }
        }
        return null;
    }

    public FloatBuffer m() {
        return this.f9119a.getBuffer();
    }
}
