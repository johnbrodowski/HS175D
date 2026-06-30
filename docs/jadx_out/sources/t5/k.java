package t5;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static void a(i5.p pVar) {
        z5.f fVar = new z5.f();
        r5.p pVar2 = new r5.p(p5.a.g(), fVar, fVar, p5.a.g());
        pVar.subscribe(pVar2);
        z5.e.a(fVar, pVar2);
        Throwable th = fVar.f13283a;
        if (th != null) {
            throw z5.j.c(th);
        }
    }

    public static void b(i5.p pVar, i5.r rVar) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        r5.h hVar = new r5.h(linkedBlockingQueue);
        rVar.onSubscribe(hVar);
        pVar.subscribe(hVar);
        while (!hVar.a()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e8) {
                    hVar.dispose();
                    rVar.onError(e8);
                    return;
                }
            }
            if (hVar.a() || pVar == r5.h.f10391b || z5.n.b(objPoll, rVar)) {
                return;
            }
        }
    }

    public static void c(i5.p pVar, n5.f fVar, n5.f fVar2, n5.a aVar) {
        p5.b.e(fVar, "onNext is null");
        p5.b.e(fVar2, "onError is null");
        p5.b.e(aVar, "onComplete is null");
        b(pVar, new r5.p(fVar, fVar2, aVar, p5.a.g()));
    }
}
