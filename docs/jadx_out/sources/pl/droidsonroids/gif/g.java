package pl.droidsonroids.gif;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class g extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f10194a;

    g(b bVar) {
        super(Looper.getMainLooper());
        this.f10194a = new WeakReference(bVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        b bVar = (b) this.f10194a.get();
        if (bVar == null) {
            return;
        }
        if (message.what == -1) {
            bVar.invalidateSelf();
            return;
        }
        Iterator it = bVar.f10146h.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }
}
