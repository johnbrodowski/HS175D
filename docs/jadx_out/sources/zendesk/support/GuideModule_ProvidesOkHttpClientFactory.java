package zendesk.support;

import h5.b;
import h5.d;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideModule_ProvidesOkHttpClientFactory implements b {
    private final GuideModule module;

    public GuideModule_ProvidesOkHttpClientFactory(GuideModule guideModule) {
        this.module = guideModule;
    }

    public static GuideModule_ProvidesOkHttpClientFactory create(GuideModule guideModule) {
        return new GuideModule_ProvidesOkHttpClientFactory(guideModule);
    }

    public static OkHttpClient providesOkHttpClient(GuideModule guideModule) {
        return (OkHttpClient) d.f(guideModule.providesOkHttpClient());
    }

    @Override // f6.a
    public OkHttpClient get() {
        return providesOkHttpClient(this.module);
    }
}
