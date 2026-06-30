package zendesk.support;

import com.google.gson.Gson;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportSdkModule_ProvidesFactory implements b {
    private final SupportSdkModule module;

    public SupportSdkModule_ProvidesFactory(SupportSdkModule supportSdkModule) {
        this.module = supportSdkModule;
    }

    public static SupportSdkModule_ProvidesFactory create(SupportSdkModule supportSdkModule) {
        return new SupportSdkModule_ProvidesFactory(supportSdkModule);
    }

    public static Gson provides(SupportSdkModule supportSdkModule) {
        return (Gson) d.f(supportSdkModule.provides());
    }

    @Override // f6.a
    public Gson get() {
        return provides(this.module);
    }
}
