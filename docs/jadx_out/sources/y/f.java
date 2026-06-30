package y;

import f.a;
import n.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f13088a = true;

    public static void a(int i7, n.j jVar, int i8, int i9) {
        if (!f13088a) {
            b(i7, jVar, i8, i9);
        } else if (f.f.f7817a.c() == a.EnumC0068a.Android || f.f.f7817a.c() == a.EnumC0068a.WebGL || f.f.f7817a.c() == a.EnumC0068a.iOS) {
            d(i7, jVar);
        } else {
            c(i7, jVar, i8, i9);
        }
    }

    private static void b(int i7, n.j jVar, int i8, int i9) {
        f.f.f7822f.G(i7, 0, jVar.j(), jVar.n(), jVar.l(), 0, jVar.i(), jVar.k(), jVar.m());
        if (f.f.f7823g == null && i8 != i9) {
            throw new f0.j("texture width and height must be square when using mipmapping.");
        }
        int iN = jVar.n() / 2;
        int iL = jVar.l() / 2;
        int i10 = 1;
        n.j jVar2 = jVar;
        while (iN > 0 && iL > 0) {
            n.j jVar3 = new n.j(iN, iL, jVar2.h());
            jVar3.o(j.a.None);
            jVar3.f(jVar2, 0, 0, jVar2.n(), jVar2.l(), 0, 0, iN, iL);
            if (i10 > 1) {
                jVar2.dispose();
            }
            jVar2 = jVar3;
            f.f.f7822f.G(i7, i10, jVar3.j(), jVar3.n(), jVar3.l(), 0, jVar3.i(), jVar3.k(), jVar3.m());
            iN = jVar2.n() / 2;
            iL = jVar2.l() / 2;
            i10++;
        }
    }

    private static void c(int i7, n.j jVar, int i8, int i9) {
        if (!f.f.f7818b.h("GL_ARB_framebuffer_object") && !f.f.f7818b.h("GL_EXT_framebuffer_object") && f.f.f7824h == null) {
            b(i7, jVar, i8, i9);
        } else {
            f.f.f7822f.G(i7, 0, jVar.j(), jVar.n(), jVar.l(), 0, jVar.i(), jVar.k(), jVar.m());
            f.f.f7823g.a(i7);
        }
    }

    private static void d(int i7, n.j jVar) {
        f.f.f7822f.G(i7, 0, jVar.j(), jVar.n(), jVar.l(), 0, jVar.i(), jVar.k(), jVar.m());
        f.f.f7823g.a(i7);
    }
}
