package zendesk.core;

import android.content.Context;
import f6.a;
import h5.b;
import h5.d;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskStorageModule_ProvidesBelvedereDirFactory implements b {
    private final a contextProvider;

    public ZendeskStorageModule_ProvidesBelvedereDirFactory(a aVar) {
        this.contextProvider = aVar;
    }

    public static ZendeskStorageModule_ProvidesBelvedereDirFactory create(a aVar) {
        return new ZendeskStorageModule_ProvidesBelvedereDirFactory(aVar);
    }

    public static File providesBelvedereDir(Context context) {
        return (File) d.f(ZendeskStorageModule.providesBelvedereDir(context));
    }

    @Override // f6.a
    public File get() {
        return providesBelvedereDir((Context) this.contextProvider.get());
    }
}
