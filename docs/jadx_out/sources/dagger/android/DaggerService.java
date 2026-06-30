package dagger.android;

import android.app.Service;
import g5.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        a.b(this);
        super.onCreate();
    }
}
