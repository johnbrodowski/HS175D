package zendesk.support.guide;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideSdkModule_ConfigurationHelperFactory implements b {
    private final GuideSdkModule module;

    public GuideSdkModule_ConfigurationHelperFactory(GuideSdkModule guideSdkModule) {
        this.module = guideSdkModule;
    }

    public static e7.b configurationHelper(GuideSdkModule guideSdkModule) {
        return (e7.b) d.f(guideSdkModule.configurationHelper());
    }

    public static GuideSdkModule_ConfigurationHelperFactory create(GuideSdkModule guideSdkModule) {
        return new GuideSdkModule_ConfigurationHelperFactory(guideSdkModule);
    }

    @Override // f6.a
    public e7.b get() {
        return configurationHelper(this.module);
    }
}
