package dagger.android;

import android.app.Application;
import g5.b;
import g5.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerApplication extends Application implements c {
    private void c() {
        synchronized (this) {
            b();
            throw null;
        }
    }

    @Override // g5.c
    public b a() {
        c();
        return null;
    }

    protected abstract b b();

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        c();
    }
}
