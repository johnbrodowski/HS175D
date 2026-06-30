package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class j extends k {
    j(b bVar) {
        super(bVar);
    }

    @Override // pl.droidsonroids.gif.k
    public void a() {
        b bVar = this.f10196a;
        long jS = bVar.f10145g.s(bVar.f10144f);
        if (jS >= 0) {
            this.f10196a.f10141c = SystemClock.uptimeMillis() + jS;
            if (this.f10196a.isVisible() && this.f10196a.f10140b) {
                b bVar2 = this.f10196a;
                if (!bVar2.f10150l) {
                    bVar2.f10139a.remove(this);
                    b bVar3 = this.f10196a;
                    bVar3.f10154p = bVar3.f10139a.schedule(this, jS, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.f10196a.f10146h.isEmpty() && this.f10196a.b() == this.f10196a.f10145g.j() - 1) {
                b bVar4 = this.f10196a;
                bVar4.f10151m.sendEmptyMessageAtTime(bVar4.c(), this.f10196a.f10141c);
            }
        } else {
            b bVar5 = this.f10196a;
            bVar5.f10141c = Long.MIN_VALUE;
            bVar5.f10140b = false;
        }
        if (!this.f10196a.isVisible() || this.f10196a.f10151m.hasMessages(-1)) {
            return;
        }
        this.f10196a.f10151m.sendEmptyMessageAtTime(-1, 0L);
    }
}
