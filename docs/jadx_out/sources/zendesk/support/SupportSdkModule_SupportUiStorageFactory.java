package zendesk.support;

import com.google.gson.Gson;
import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportSdkModule_SupportUiStorageFactory implements b {
    private final a diskLruCacheProvider;
    private final a gsonProvider;
    private final SupportSdkModule module;

    public SupportSdkModule_SupportUiStorageFactory(SupportSdkModule supportSdkModule, a aVar, a aVar2) {
        this.module = supportSdkModule;
        this.diskLruCacheProvider = aVar;
        this.gsonProvider = aVar2;
    }

    public static SupportSdkModule_SupportUiStorageFactory create(SupportSdkModule supportSdkModule, a aVar, a aVar2) {
        return new SupportSdkModule_SupportUiStorageFactory(supportSdkModule, aVar, aVar2);
    }

    public static SupportUiStorage supportUiStorage(SupportSdkModule supportSdkModule, w4.a aVar, Gson gson) {
        return (SupportUiStorage) d.f(supportSdkModule.supportUiStorage(aVar, gson));
    }

    @Override // f6.a
    public SupportUiStorage get() {
        return supportUiStorage(this.module, (w4.a) this.diskLruCacheProvider.get(), (Gson) this.gsonProvider.get());
    }
}
