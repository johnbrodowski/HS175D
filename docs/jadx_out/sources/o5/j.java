package o5;

import i5.r;
import z5.n;

/* JADX INFO: loaded from: classes.dex */
public final class j extends g implements l5.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r f9961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final v5.c f9962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile l5.b f9963d = e.INSTANCE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    l5.b f9964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f9965f;

    public j(r rVar, l5.b bVar, int i7) {
        this.f9961b = rVar;
        this.f9964e = bVar;
        this.f9962c = new v5.c(i7);
    }

    void a() {
        l5.b bVar = this.f9964e;
        this.f9964e = null;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    void b() {
        if (this.f9958a.getAndIncrement() != 0) {
            return;
        }
        v5.c cVar = this.f9962c;
        r rVar = this.f9961b;
        int iAddAndGet = 1;
        while (true) {
            Object objPoll = cVar.poll();
            if (objPoll == null) {
                iAddAndGet = this.f9958a.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                Object objPoll2 = cVar.poll();
                if (objPoll == this.f9963d) {
                    if (n.j(objPoll2)) {
                        l5.b bVarF = n.f(objPoll2);
                        this.f9963d.dispose();
                        if (this.f9965f) {
                            bVarF.dispose();
                        } else {
                            this.f9963d = bVarF;
                        }
                    } else if (n.k(objPoll2)) {
                        cVar.clear();
                        a();
                        Throwable thG = n.g(objPoll2);
                        if (this.f9965f) {
                            c6.a.s(thG);
                        } else {
                            this.f9965f = true;
                            rVar.onError(thG);
                        }
                    } else if (n.i(objPoll2)) {
                        cVar.clear();
                        a();
                        if (!this.f9965f) {
                            this.f9965f = true;
                            rVar.onComplete();
                        }
                    } else {
                        rVar.onNext(n.h(objPoll2));
                    }
                }
            }
        }
    }

    public void c(l5.b bVar) {
        this.f9962c.m(bVar, n.c());
        b();
    }

    public void d(Throwable th, l5.b bVar) {
        if (this.f9965f) {
            c6.a.s(th);
        } else {
            this.f9962c.m(bVar, n.e(th));
            b();
        }
    }

    @Override // l5.b
    public void dispose() {
        if (this.f9965f) {
            return;
        }
        this.f9965f = true;
        a();
    }

    public boolean e(Object obj, l5.b bVar) {
        if (this.f9965f) {
            return false;
        }
        this.f9962c.m(bVar, n.l(obj));
        b();
        return true;
    }

    public boolean f(l5.b bVar) {
        if (this.f9965f) {
            return false;
        }
        this.f9962c.m(this.f9963d, n.d(bVar));
        b();
        return true;
    }
}
