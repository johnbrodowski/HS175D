package a1;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import i0.j;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import l0.m;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0.a f95a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f96b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f97c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final j f98d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p0.d f99e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i0.i f103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private m f108n;

    static class a extends g1.f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f110e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f111f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap f112g;

        a(Handler handler, int i7, long j7) {
            this.f109d = handler;
            this.f110e = i7;
            this.f111f = j7;
        }

        Bitmap j() {
            return this.f112g;
        }

        @Override // g1.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void c(Bitmap bitmap, h1.b bVar) {
            this.f112g = bitmap;
            this.f109d.sendMessageAtTime(this.f109d.obtainMessage(1, this), this.f111f);
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 1) {
                g.this.m((a) message.obj);
                return true;
            }
            if (i7 != 2) {
                return false;
            }
            g.this.f98d.m((a) message.obj);
            return false;
        }
    }

    static class d implements l0.h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final UUID f114b;

        public d() {
            this(UUID.randomUUID());
        }

        @Override // l0.h
        public void b(MessageDigest messageDigest) {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // l0.h
        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return ((d) obj).f114b.equals(this.f114b);
            }
            return false;
        }

        @Override // l0.h
        public int hashCode() {
            return this.f114b.hashCode();
        }

        d(UUID uuid) {
            this.f114b = uuid;
        }
    }

    public g(i0.c cVar, k0.a aVar, int i7, int i8, m mVar, Bitmap bitmap) {
        this(cVar.e(), i0.c.q(cVar.g()), aVar, null, i(i0.c.q(cVar.g()), i7, i8), mVar, bitmap);
    }

    private int g() {
        return j1.i.e(c().getWidth(), c().getHeight(), c().getConfig());
    }

    private static i0.i i(j jVar, int i7, int i8) {
        return jVar.k().a(f1.d.h(o0.h.f9675b).b0(true).T(i7, i8));
    }

    private void l() {
        if (!this.f100f || this.f101g) {
            return;
        }
        if (this.f102h) {
            this.f95a.h();
            this.f102h = false;
        }
        this.f101g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f95a.e());
        this.f95a.c();
        this.f106l = new a(this.f96b, this.f95a.a(), jUptimeMillis);
        this.f103i.clone().a(f1.d.Z(new d())).j(this.f95a).h(this.f106l);
    }

    private void n() {
        Bitmap bitmap = this.f107m;
        if (bitmap != null) {
            this.f99e.d(bitmap);
            this.f107m = null;
        }
    }

    private void p() {
        if (this.f100f) {
            return;
        }
        this.f100f = true;
        this.f105k = false;
        l();
    }

    private void q() {
        this.f100f = false;
    }

    void a() {
        this.f97c.clear();
        n();
        q();
        a aVar = this.f104j;
        if (aVar != null) {
            this.f98d.m(aVar);
            this.f104j = null;
        }
        a aVar2 = this.f106l;
        if (aVar2 != null) {
            this.f98d.m(aVar2);
            this.f106l = null;
        }
        this.f95a.clear();
        this.f105k = true;
    }

    ByteBuffer b() {
        return this.f95a.g().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f104j;
        return aVar != null ? aVar.j() : this.f107m;
    }

    int d() {
        a aVar = this.f104j;
        if (aVar != null) {
            return aVar.f110e;
        }
        return -1;
    }

    Bitmap e() {
        return this.f107m;
    }

    int f() {
        return this.f95a.d();
    }

    int h() {
        return c().getHeight();
    }

    int j() {
        return this.f95a.f() + g();
    }

    int k() {
        return c().getWidth();
    }

    void m(a aVar) {
        if (this.f105k) {
            this.f96b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (aVar.j() != null) {
            n();
            a aVar2 = this.f104j;
            this.f104j = aVar;
            for (int size = this.f97c.size() - 1; size >= 0; size--) {
                ((b) this.f97c.get(size)).a();
            }
            if (aVar2 != null) {
                this.f96b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        this.f101g = false;
        l();
    }

    void o(m mVar, Bitmap bitmap) {
        this.f108n = (m) j1.h.d(mVar);
        this.f107m = (Bitmap) j1.h.d(bitmap);
        this.f103i = this.f103i.a(new f1.d().c0(mVar));
    }

    void r(b bVar) {
        if (this.f105k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        boolean zIsEmpty = this.f97c.isEmpty();
        if (this.f97c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        this.f97c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f97c.remove(bVar);
        if (this.f97c.isEmpty()) {
            q();
        }
    }

    g(p0.d dVar, j jVar, k0.a aVar, Handler handler, i0.i iVar, m mVar, Bitmap bitmap) {
        this.f97c = new ArrayList();
        this.f100f = false;
        this.f101g = false;
        this.f102h = false;
        this.f98d = jVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f99e = dVar;
        this.f96b = handler;
        this.f103i = iVar;
        this.f95a = aVar;
        o(mVar, bitmap);
    }
}
