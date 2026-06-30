package zendesk.core;

import com.google.gson.Gson;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskApplicationModule_ProvideGsonFactory implements b {

    private static final class InstanceHolder {
        private static final ZendeskApplicationModule_ProvideGsonFactory INSTANCE = new ZendeskApplicationModule_ProvideGsonFactory();

        private InstanceHolder() {
        }
    }

    public static ZendeskApplicationModule_ProvideGsonFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Gson provideGson() {
        return (Gson) d.f(ZendeskApplicationModule.provideGson());
    }

    @Override // f6.a
    public Gson get() {
        return provideGson();
    }
}
