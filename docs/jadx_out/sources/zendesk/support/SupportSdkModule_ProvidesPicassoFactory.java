package zendesk.support;

import android.content.Context;
import com.squareup.picasso.p;
import com.squareup.picasso.q;
import f6.a;
import h5.b;
import h5.d;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportSdkModule_ProvidesPicassoFactory implements b {
    private final a contextProvider;
    private final a executorServiceProvider;
    private final SupportSdkModule module;
    private final a okHttp3DownloaderProvider;

    public SupportSdkModule_ProvidesPicassoFactory(SupportSdkModule supportSdkModule, a aVar, a aVar2, a aVar3) {
        this.module = supportSdkModule;
        this.contextProvider = aVar;
        this.okHttp3DownloaderProvider = aVar2;
        this.executorServiceProvider = aVar3;
    }

    public static SupportSdkModule_ProvidesPicassoFactory create(SupportSdkModule supportSdkModule, a aVar, a aVar2, a aVar3) {
        return new SupportSdkModule_ProvidesPicassoFactory(supportSdkModule, aVar, aVar2, aVar3);
    }

    public static q providesPicasso(SupportSdkModule supportSdkModule, Context context, p pVar, ExecutorService executorService) {
        return (q) d.f(supportSdkModule.providesPicasso(context, pVar, executorService));
    }

    @Override // f6.a
    public q get() {
        return providesPicasso(this.module, (Context) this.contextProvider.get(), (p) this.okHttp3DownloaderProvider.get(), (ExecutorService) this.executorServiceProvider.get());
    }
}
