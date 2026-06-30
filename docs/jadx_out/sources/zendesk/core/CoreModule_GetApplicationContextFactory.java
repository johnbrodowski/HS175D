package zendesk.core;

import android.content.Context;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class CoreModule_GetApplicationContextFactory implements b {
    private final CoreModule module;

    public CoreModule_GetApplicationContextFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetApplicationContextFactory create(CoreModule coreModule) {
        return new CoreModule_GetApplicationContextFactory(coreModule);
    }

    public static Context getApplicationContext(CoreModule coreModule) {
        return (Context) d.f(coreModule.getApplicationContext());
    }

    @Override // f6.a
    public Context get() {
        return getApplicationContext(this.module);
    }
}
