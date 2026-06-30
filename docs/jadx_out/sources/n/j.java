package n;

import com.badlogic.gdx.graphics.g2d.Gdx2DPixmap;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class j implements f0.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Gdx2DPixmap f9129c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9131e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f9127a = a.SourceOver;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f9128b = b.BiLinear;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f9130d = 0;

    public enum a {
        None,
        SourceOver
    }

    public enum b {
        NearestNeighbour,
        BiLinear
    }

    public enum c {
        Alpha,
        Intensity,
        LuminanceAlpha,
        RGB565,
        RGBA4444,
        RGB888,
        RGBA8888;

        public static c b(int i7) {
            if (i7 == 1) {
                return Alpha;
            }
            if (i7 == 2) {
                return LuminanceAlpha;
            }
            if (i7 == 5) {
                return RGB565;
            }
            if (i7 == 6) {
                return RGBA4444;
            }
            if (i7 == 3) {
                return RGB888;
            }
            if (i7 == 4) {
                return RGBA8888;
            }
            throw new f0.j("Unknown Gdx2DPixmap Format: " + i7);
        }

        public static int c(c cVar) {
            if (cVar == Alpha || cVar == Intensity) {
                return 1;
            }
            if (cVar == LuminanceAlpha) {
                return 2;
            }
            if (cVar == RGB565) {
                return 5;
            }
            if (cVar == RGBA4444) {
                return 6;
            }
            if (cVar == RGB888) {
                return 3;
            }
            if (cVar == RGBA8888) {
                return 4;
            }
            throw new f0.j("Unknown Format: " + cVar);
        }
    }

    public j(int i7, int i8, c cVar) {
        this.f9129c = new Gdx2DPixmap(i7, i8, c.c(cVar));
        p(0.0f, 0.0f, 0.0f, 0.0f);
        g();
    }

    @Override // f0.f
    public void dispose() {
        if (this.f9131e) {
            throw new f0.j("Pixmap already disposed!");
        }
        this.f9129c.dispose();
        this.f9131e = true;
    }

    public void e(j jVar, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.f9129c.g(jVar.f9129c, i9, i10, i7, i8, i11, i12);
    }

    public void f(j jVar, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f9129c.h(jVar.f9129c, i7, i8, i9, i10, i11, i12, i13, i14);
    }

    public void g() {
        this.f9129c.e(this.f9130d);
    }

    public c h() {
        return c.b(this.f9129c.i());
    }

    public int i() {
        return this.f9129c.k();
    }

    public int j() {
        return this.f9129c.l();
    }

    public int k() {
        return this.f9129c.m();
    }

    public int l() {
        return this.f9129c.n();
    }

    public ByteBuffer m() {
        if (this.f9131e) {
            throw new f0.j("Pixmap already disposed");
        }
        return this.f9129c.o();
    }

    public int n() {
        return this.f9129c.p();
    }

    public void o(a aVar) {
        this.f9127a = aVar;
        this.f9129c.q(aVar == a.None ? 0 : 1);
    }

    public void p(float f7, float f8, float f9, float f10) {
        this.f9130d = n.b.b(f7, f8, f9, f10);
    }

    public j(m.a aVar) {
        try {
            byte[] bArrN = aVar.n();
            this.f9129c = new Gdx2DPixmap(bArrN, 0, bArrN.length, 0);
        } catch (Exception e8) {
            throw new f0.j("Couldn't load file: " + aVar, e8);
        }
    }
}
