package zendesk.core;

import android.content.Context;
import f6.a;
import h5.b;
import h5.d;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskStorageModule_ProvidesCacheDirFactory implements b {
    private final a contextProvider;

    public ZendeskStorageModule_ProvidesCacheDirFactory(a aVar) {
        this.contextProvider = aVar;
    }

    public static ZendeskStorageModule_ProvidesCacheDirFactory create(a aVar) {
        return new ZendeskStorageModule_ProvidesCacheDirFactory(aVar);
    }

    public static File providesCacheDir(Context context) {
        return (File) d.f(ZendeskStorageModule.providesCacheDir(context));
    }

    @Override // f6.a
    public File get() {
        return providesCacheDir((Context) this.contextProvider.get());
    }
}
