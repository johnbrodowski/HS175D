package o0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f9776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f9777b = new Handler(Looper.getMainLooper(), new a());

    private static class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((s) message.obj).recycle();
            return true;
        }
    }

    v() {
    }

    public void a(s sVar) {
        j1.i.a();
        if (this.f9776a) {
            this.f9777b.obtainMessage(1, sVar).sendToTarget();
            return;
        }
        this.f9776a = true;
        sVar.recycle();
        this.f9776a = false;
    }
}
