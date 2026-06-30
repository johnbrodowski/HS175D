package zendesk.belvedere;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    private boolean canceled = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f13412a;

        a(Object obj) {
            this.f13412a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.success(this.f13412a);
        }
    }

    public void cancel() {
        this.canceled = true;
    }

    void internalSuccess(Object obj) {
        if (this.canceled) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new a(obj));
    }

    public abstract void success(Object obj);
}
