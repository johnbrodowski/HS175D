package m4;

import android.location.Location;
import androidx.recyclerview.widget.ItemTouchHelper;
import java.util.Arrays;
import m4.c;
import n4.c;
import n4.h;
import n4.i;
import n4.k;
import n4.m;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f8973d = {ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 11, 188};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f8974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Location f8975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f8976c;

    /* JADX INFO: renamed from: m4.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0088a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8977a;

        static {
            int[] iArr = new int[c.k.values().length];
            f8977a = iArr;
            try {
                iArr[c.k.BASIC_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8977a[c.k.LOCATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8977a[c.k.AUTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8977a[c.k.SELFID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8977a[c.k.SYSTEM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8977a[c.k.OPERATOR_ID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public interface b {
        void a(n4.d dVar);

        void b(n4.c cVar);
    }

    public a(b bVar) {
        this.f8976c = bVar;
    }

    private i a(String str, long j7) {
        i iVar = new i(j7);
        n4.b bVar = new n4.b();
        bVar.f9235h = System.currentTimeMillis();
        bVar.f9233f = str;
        iVar.f(bVar);
        iVar.g(new n4.c());
        iVar.h(new n4.c());
        iVar.i(new n4.d());
        iVar.e(new n4.a());
        iVar.k(new k());
        iVar.l(new m());
        iVar.j(new h());
        return iVar;
    }

    private void b(i iVar, c.e eVar) {
        c.a aVar = (c.a) eVar.f9015d;
        n4.a aVar2 = new n4.a();
        aVar2.d(eVar.f9012a);
        aVar2.f(eVar.f9013b);
        aVar2.r(aVar.f8982a);
        aVar2.n(aVar.f8983b);
        if (aVar.f8983b == 0) {
            aVar2.o(aVar.f8984c);
            aVar2.p(aVar.f8985d);
            aVar2.q(aVar.f8986e);
        }
        aVar2.m(aVar.f8987f);
        iVar.e(iVar.a(aVar2));
    }

    private void c(i iVar, c.e eVar) {
        c.b bVar = (c.b) eVar.f9015d;
        n4.c cVar = new n4.c();
        cVar.d(eVar.f9012a);
        cVar.f(eVar.f9013b);
        cVar.j(bVar.f8989b);
        cVar.i(bVar.f8988a);
        cVar.k(bVar.f8990c);
        this.f8976c.b(cVar);
        n4.c cVarC = iVar.c();
        n4.c cVarD = iVar.d();
        if (cVarC == null || cVarD == null) {
            return;
        }
        c.a aVarG = cVarC.g();
        c.a aVarG2 = cVarD.g();
        c.a aVar = c.a.None;
        if (aVarG == aVar || aVarG == cVar.g()) {
            iVar.g(cVar);
            return;
        }
        if (aVarG2 == aVar || aVarG2 == cVar.g()) {
            iVar.h(cVar);
            return;
        }
        System.out.println("Discarded Basic ID message of type: " + cVar.g().toString() + ". Already have " + aVarG.toString() + " and " + aVarG2.toString());
    }

    private void d(i iVar, c.e eVar) {
        c.d dVar = (c.d) eVar.f9015d;
        n4.d dVar2 = new n4.d();
        dVar2.d(eVar.f9012a);
        dVar2.f(eVar.f9013b);
        dVar2.z(dVar.f8993a);
        dVar2.r(dVar.f8994b);
        dVar2.o(dVar.f());
        dVar2.x(dVar.j());
        dVar2.y(dVar.k());
        dVar2.t(dVar.h());
        dVar2.v(dVar.i());
        dVar2.m(dVar.e());
        dVar2.l(dVar.d());
        dVar2.q(dVar.g());
        dVar2.s(dVar.f9005m);
        dVar2.B(dVar.f9006n);
        dVar2.n(dVar.f9007o);
        dVar2.w(dVar.f9008p);
        dVar2.u(dVar.f9009q);
        dVar2.A(dVar.l());
        dVar2.p(dVar.f9011s);
        iVar.i(dVar2);
        this.f8976c.a(dVar2);
    }

    private void e(i iVar, c.e eVar, long j7, o4.a aVar, int i7) {
        int i8;
        c.f fVar = (c.f) eVar.f9015d;
        if (fVar != null && fVar.f9016a == 25 && (i8 = fVar.f9017b) > 0 && i8 <= 9) {
            for (int i9 = 0; i9 < fVar.f9017b; i9++) {
                int i10 = fVar.f9016a;
                int i11 = i9 * i10;
                c.e eVarE = c.e(Arrays.copyOfRange(fVar.f9018c, i11, i10 + i11), j7, aVar, this.f8975b, i7);
                if (eVarE == null) {
                    return;
                }
                f(iVar, eVarE);
            }
        }
    }

    private void f(i iVar, c.e eVar) {
        System.out.println("handleMessages: " + eVar.f9014c.f8991a);
        switch (C0088a.f8977a[eVar.f9014c.f8991a.ordinal()]) {
            case 1:
                c(iVar, eVar);
                break;
            case 2:
                d(iVar, eVar);
                break;
            case 3:
                b(iVar, eVar);
                break;
            case 4:
                h(iVar, eVar);
                break;
            case 5:
                i(iVar, eVar);
                break;
            case 6:
                g(iVar, eVar);
                break;
        }
    }

    private void g(i iVar, c.e eVar) {
        c.g gVar = (c.g) eVar.f9015d;
        h hVar = new h();
        hVar.d(eVar.f9012a);
        hVar.f(eVar.f9013b);
        hVar.h(gVar.f9019a);
        hVar.g(gVar.f9020b);
        iVar.j(hVar);
    }

    private void h(i iVar, c.e eVar) {
        c.i iVar2 = (c.i) eVar.f9015d;
        k kVar = new k();
        kVar.d(eVar.f9012a);
        kVar.f(eVar.f9013b);
        kVar.g(iVar2.f9021a);
        kVar.h(iVar2.f9022b);
        iVar.k(kVar);
    }

    private void i(i iVar, c.e eVar) {
        c.j jVar = (c.j) eVar.f9015d;
        m mVar = new m();
        mVar.d(eVar.f9012a);
        mVar.f(eVar.f9013b);
        mVar.p(jVar.f9023a);
        mVar.m(jVar.f9024b);
        mVar.o(jVar.e());
        mVar.q(jVar.f());
        mVar.h(jVar.f9027e);
        mVar.j(jVar.d());
        mVar.g(jVar.b());
        mVar.i(jVar.c());
        mVar.k(jVar.f9031i);
        mVar.l(jVar.f9032j);
        mVar.n(jVar.g());
        mVar.r(jVar.f9034l);
        iVar.l(mVar);
    }

    private void k(long j7, String str, long j8, int i7, c.e eVar, o4.a aVar, String str2) {
        if (this.f8974a == null) {
            this.f8974a = a(str, j8);
        }
        i iVar = this.f8974a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        iVar.b().f9236i = jCurrentTimeMillis - iVar.b().f9234g;
        iVar.b().f9234g = jCurrentTimeMillis;
        iVar.b().f9231d = i7;
        iVar.b().f9232e = str2;
        iVar.b().f(j7);
        iVar.b().e(eVar.f9014c.f8992b);
        if (eVar.f9014c.f8991a == c.k.MESSAGE_PACK) {
            e(iVar, eVar, j7, aVar, eVar.f9012a);
        } else {
            f(iVar, eVar);
        }
        aVar.b(iVar.b().b());
    }

    private void l(byte[] bArr, String str, long j7, int i7, long j8, o4.a aVar, String str2) {
        c.e eVarC = c.c(bArr, j8, aVar, this.f8975b);
        if (eVarC == null) {
            return;
        }
        k(j8, str, j7, i7, eVarC, aVar, str2);
    }

    public void j(String str, long j7, byte[] bArr) {
        l(bArr, str, j7, 0, System.nanoTime(), new o4.a(), "Beacon");
    }
}
