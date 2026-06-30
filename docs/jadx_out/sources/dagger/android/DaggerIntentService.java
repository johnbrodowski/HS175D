package dagger.android;

import android.app.IntentService;
import g5.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerIntentService extends IntentService {
    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        a.b(this);
        super.onCreate();
    }
}
