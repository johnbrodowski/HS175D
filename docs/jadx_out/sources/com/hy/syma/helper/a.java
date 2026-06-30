package com.hy.syma.helper;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f5785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application.ActivityLifecycleCallbacks f5786b = new C0043a();

    /* JADX INFO: renamed from: com.hy.syma.helper.a$a, reason: collision with other inner class name */
    class C0043a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5787a = 0;

        C0043a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            int i7 = this.f5787a + 1;
            this.f5787a = i7;
            if (i7 != 1 || a.this.f5785a == null) {
                return;
            }
            a.this.f5785a.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i7 = this.f5787a - 1;
            this.f5787a = i7;
            if (i7 != 0 || a.this.f5785a == null) {
                return;
            }
            a.this.f5785a.b();
        }
    }

    public interface b {
        void a();

        void b();
    }

    public void b(Application application, b bVar) {
        this.f5785a = bVar;
        application.registerActivityLifecycleCallbacks(this.f5786b);
    }
}
