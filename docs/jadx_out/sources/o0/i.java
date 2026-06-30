package o0;

import android.os.Looper;
import android.os.MessageQueue;
import android.util.Log;
import androidx.core.util.Pools;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import k1.a;
import o0.f;
import o0.n;
import q0.a;
import q0.h;

/* JADX INFO: loaded from: classes.dex */
public class i implements k, h.a, n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f9679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f9680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q0.h f9681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f9682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f9683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f9684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f9685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f9686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ReferenceQueue f9687i;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f.e f9688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Pools.Pool f9689b = k1.a.d(150, new C0097a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9690c;

        /* JADX INFO: renamed from: o0.i$a$a, reason: collision with other inner class name */
        class C0097a implements a.d {
            C0097a() {
            }

            @Override // k1.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public o0.f b() {
                a aVar = a.this;
                return new o0.f(aVar.f9688a, aVar.f9689b);
            }
        }

        a(f.e eVar) {
            this.f9688a = eVar;
        }

        o0.f a(i0.e eVar, Object obj, l lVar, l0.h hVar, int i7, int i8, Class cls, Class cls2, i0.g gVar, h hVar2, Map map, boolean z7, boolean z8, l0.j jVar, f.b bVar) {
            o0.f fVar = (o0.f) this.f9689b.acquire();
            int i9 = this.f9690c;
            this.f9690c = i9 + 1;
            return fVar.n(eVar, obj, lVar, hVar, i7, i8, cls, cls2, gVar, hVar2, map, z7, z8, jVar, bVar, i9);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r0.a f9692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final r0.a f9693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final r0.a f9694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final k f9695d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Pools.Pool f9696e = k1.a.d(150, new a());

        class a implements a.d {
            a() {
            }

            @Override // k1.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public j b() {
                b bVar = b.this;
                return new j(bVar.f9692a, bVar.f9693b, bVar.f9694c, bVar.f9695d, bVar.f9696e);
            }
        }

        b(r0.a aVar, r0.a aVar2, r0.a aVar3, k kVar) {
            this.f9692a = aVar;
            this.f9693b = aVar2;
            this.f9694c = aVar3;
            this.f9695d = kVar;
        }

        j a(l0.h hVar, boolean z7, boolean z8) {
            return ((j) this.f9696e.acquire()).l(hVar, z7, z8);
        }
    }

    private static class c implements f.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0103a f9698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile q0.a f9699b;

        public c(a.InterfaceC0103a interfaceC0103a) {
            this.f9698a = interfaceC0103a;
        }

        @Override // o0.f.e
        public q0.a a() {
            if (this.f9699b == null) {
                synchronized (this) {
                    try {
                        if (this.f9699b == null) {
                            this.f9699b = this.f9698a.build();
                        }
                        if (this.f9699b == null) {
                            this.f9699b = new q0.b();
                        }
                    } finally {
                    }
                }
            }
            return this.f9699b;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f9700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f1.e f9701b;

        public d(f1.e eVar, j jVar) {
            this.f9701b = eVar;
            this.f9700a = jVar;
        }

        public void a() {
            this.f9700a.o(this.f9701b);
        }
    }

    private static class e implements MessageQueue.IdleHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f9702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReferenceQueue f9703b;

        public e(Map map, ReferenceQueue referenceQueue) {
            this.f9702a = map;
            this.f9703b = referenceQueue;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            f fVar = (f) this.f9703b.poll();
            if (fVar == null) {
                return true;
            }
            this.f9702a.remove(fVar.f9704a);
            return true;
        }
    }

    private static class f extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l0.h f9704a;

        public f(l0.h hVar, n nVar, ReferenceQueue referenceQueue) {
            super(nVar, referenceQueue);
            this.f9704a = hVar;
        }
    }

    public i(q0.h hVar, a.InterfaceC0103a interfaceC0103a, r0.a aVar, r0.a aVar2, r0.a aVar3) {
        this(hVar, interfaceC0103a, aVar, aVar2, aVar3, null, null, null, null, null, null);
    }

    private n e(l0.h hVar) {
        s sVarC = this.f9681c.c(hVar);
        if (sVarC == null) {
            return null;
        }
        return sVarC instanceof n ? (n) sVarC : new n(sVarC, true);
    }

    private ReferenceQueue f() {
        if (this.f9687i == null) {
            this.f9687i = new ReferenceQueue();
            Looper.myQueue().addIdleHandler(new e(this.f9683e, this.f9687i));
        }
        return this.f9687i;
    }

    private n h(l0.h hVar, boolean z7) {
        n nVar = null;
        if (!z7) {
            return null;
        }
        WeakReference weakReference = (WeakReference) this.f9683e.get(hVar);
        if (weakReference != null) {
            nVar = (n) weakReference.get();
            if (nVar != null) {
                nVar.a();
            } else {
                this.f9683e.remove(hVar);
            }
        }
        return nVar;
    }

    private n i(l0.h hVar, boolean z7) {
        if (!z7) {
            return null;
        }
        n nVarE = e(hVar);
        if (nVarE != null) {
            nVarE.a();
            this.f9683e.put(hVar, new f(hVar, nVarE, f()));
        }
        return nVarE;
    }

    private static void j(String str, long j7, l0.h hVar) {
        Log.v("Engine", str + " in " + j1.d.a(j7) + "ms, key: " + hVar);
    }

    @Override // o0.n.a
    public void a(l0.h hVar, n nVar) {
        j1.i.a();
        this.f9683e.remove(hVar);
        if (nVar.d()) {
            this.f9681c.e(hVar, nVar);
        } else {
            this.f9684f.a(nVar);
        }
    }

    @Override // o0.k
    public void b(j jVar, l0.h hVar) {
        j1.i.a();
        if (jVar.equals((j) this.f9679a.get(hVar))) {
            this.f9679a.remove(hVar);
        }
    }

    @Override // o0.k
    public void c(l0.h hVar, n nVar) {
        j1.i.a();
        if (nVar != null) {
            nVar.f(hVar, this);
            if (nVar.d()) {
                this.f9683e.put(hVar, new f(hVar, nVar, f()));
            }
        }
        this.f9679a.remove(hVar);
    }

    @Override // q0.h.a
    public void d(s sVar) {
        j1.i.a();
        this.f9684f.a(sVar);
    }

    public d g(i0.e eVar, Object obj, l0.h hVar, int i7, int i8, Class cls, Class cls2, i0.g gVar, h hVar2, Map map, boolean z7, l0.j jVar, boolean z8, boolean z9, boolean z10, f1.e eVar2) {
        j1.i.a();
        long jB = j1.d.b();
        l lVarA = this.f9680b.a(obj, hVar, i7, i8, map, cls, cls2, jVar);
        n nVarI = i(lVarA, z8);
        if (nVarI != null) {
            eVar2.b(nVarI, l0.a.MEMORY_CACHE);
            if (Log.isLoggable("Engine", 2)) {
                j("Loaded resource from cache", jB, lVarA);
            }
            return null;
        }
        n nVarH = h(lVarA, z8);
        if (nVarH != null) {
            eVar2.b(nVarH, l0.a.MEMORY_CACHE);
            if (Log.isLoggable("Engine", 2)) {
                j("Loaded resource from active resources", jB, lVarA);
            }
            return null;
        }
        j jVar2 = (j) this.f9679a.get(lVarA);
        if (jVar2 != null) {
            jVar2.d(eVar2);
            if (Log.isLoggable("Engine", 2)) {
                j("Added to existing load", jB, lVarA);
            }
            return new d(eVar2, jVar2);
        }
        j jVarA = this.f9682d.a(lVarA, z8, z9);
        o0.f fVarA = this.f9686h.a(eVar, obj, lVarA, hVar, i7, i8, cls, cls2, gVar, hVar2, map, z7, z10, jVar, jVarA);
        this.f9679a.put(lVarA, jVarA);
        jVarA.d(eVar2);
        jVarA.p(fVarA);
        if (Log.isLoggable("Engine", 2)) {
            j("Started new load", jB, lVarA);
        }
        return new d(eVar2, jVarA);
    }

    public void k(s sVar) {
        j1.i.a();
        if (!(sVar instanceof n)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((n) sVar).e();
    }

    i(q0.h hVar, a.InterfaceC0103a interfaceC0103a, r0.a aVar, r0.a aVar2, r0.a aVar3, Map map, m mVar, Map map2, b bVar, a aVar4, v vVar) {
        this.f9681c = hVar;
        c cVar = new c(interfaceC0103a);
        this.f9685g = cVar;
        this.f9683e = map2 == null ? new HashMap() : map2;
        this.f9680b = mVar == null ? new m() : mVar;
        this.f9679a = map == null ? new HashMap() : map;
        this.f9682d = bVar == null ? new b(aVar, aVar2, aVar3, this) : bVar;
        this.f9686h = aVar4 == null ? new a(cVar) : aVar4;
        this.f9684f = vVar == null ? new v() : vVar;
        hVar.d(this);
    }
}
