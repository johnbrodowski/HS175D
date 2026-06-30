package zendesk.support;

import h5.b;
import h5.d;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportModule_ProvidesOkHttpClientFactory implements b {
    private final SupportModule module;

    public SupportModule_ProvidesOkHttpClientFactory(SupportModule supportModule) {
        this.module = supportModule;
    }

    public static SupportModule_ProvidesOkHttpClientFactory create(SupportModule supportModule) {
        return new SupportModule_ProvidesOkHttpClientFactory(supportModule);
    }

    public static OkHttpClient providesOkHttpClient(SupportModule supportModule) {
        return (OkHttpClient) d.f(supportModule.providesOkHttpClient());
    }

    @Override // f6.a
    public OkHttpClient get() {
        return providesOkHttpClient(this.module);
    }
}
