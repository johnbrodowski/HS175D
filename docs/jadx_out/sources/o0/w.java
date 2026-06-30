package o0;

import android.util.Log;
import java.util.Collections;
import java.util.List;
import m0.b;
import o0.d;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
class w implements d, b.a, d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a f9779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f9781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f9782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile m.a f9783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f9784g;

    public w(e eVar, d.a aVar) {
        this.f9778a = eVar;
        this.f9779b = aVar;
    }

    private void g(Object obj) {
        long jB = j1.d.b();
        try {
            l0.d dVarN = this.f9778a.n(obj);
            c cVar = new c(dVarN, obj, this.f9778a.i());
            this.f9784g = new b(this.f9783f.f10696a, this.f9778a.m());
            this.f9778a.c().a(this.f9784g, cVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f9784g + ", data: " + obj + ", encoder: " + dVarN + ", duration: " + j1.d.a(jB));
            }
            this.f9783f.f10698c.b();
            this.f9781d = new a(Collections.singletonList(this.f9783f.f10696a), this.f9778a, this);
        } catch (Throwable th) {
            this.f9783f.f10698c.b();
            throw th;
        }
    }

    private boolean h() {
        return this.f9780c < this.f9778a.f().size();
    }

    @Override // o0.d.a
    public void a() {
        throw new UnsupportedOperationException();
    }

    @Override // o0.d.a
    public void b(l0.h hVar, Exception exc, m0.b bVar, l0.a aVar) {
        this.f9779b.b(hVar, exc, bVar, this.f9783f.f10698c.f());
    }

    @Override // m0.b.a
    public void c(Exception exc) {
        this.f9779b.b(this.f9784g, exc, this.f9783f.f10698c, this.f9783f.f10698c.f());
    }

    @Override // o0.d
    public void cancel() {
        m.a aVar = this.f9783f;
        if (aVar != null) {
            aVar.f10698c.cancel();
        }
    }

    @Override // o0.d.a
    public void d(l0.h hVar, Object obj, m0.b bVar, l0.a aVar, l0.h hVar2) {
        this.f9779b.d(hVar, obj, bVar, this.f9783f.f10698c.f(), hVar);
    }

    @Override // m0.b.a
    public void e(Object obj) {
        h hVarD = this.f9778a.d();
        if (obj == null || !hVarD.c(this.f9783f.f10698c.f())) {
            this.f9779b.d(this.f9783f.f10696a, obj, this.f9783f.f10698c, this.f9783f.f10698c.f(), this.f9784g);
        } else {
            this.f9782e = obj;
            this.f9779b.a();
        }
    }

    @Override // o0.d
    public boolean f() {
        Object obj = this.f9782e;
        if (obj != null) {
            this.f9782e = null;
            g(obj);
        }
        a aVar = this.f9781d;
        if (aVar != null && aVar.f()) {
            return true;
        }
        this.f9781d = null;
        this.f9783f = null;
        boolean z7 = false;
        while (!z7 && h()) {
            List listF = this.f9778a.f();
            int i7 = this.f9780c;
            this.f9780c = i7 + 1;
            this.f9783f = (m.a) listF.get(i7);
            if (this.f9783f != null && (this.f9778a.d().c(this.f9783f.f10698c.f()) || this.f9778a.q(this.f9783f.f10698c.a()))) {
                this.f9783f.f10698c.d(this.f9778a.j(), this);
                z7 = true;
            }
        }
        return z7;
    }
}
