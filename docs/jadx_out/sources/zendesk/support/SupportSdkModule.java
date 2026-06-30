package zendesk.support;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.gson.Gson;
import com.squareup.picasso.p;
import com.squareup.picasso.q;
import e7.b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import okhttp3.OkHttpClient;
import w4.a;
import zendesk.core.ActionHandler;
import zendesk.core.ApplicationConfiguration;
import zendesk.core.SessionStorage;
import zendesk.support.requestlist.RequestInfoDataSource;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class SupportSdkModule {
    private static final int MAX_DISK_CACHE_SIZE = 20971520;

    SupportSdkModule() {
    }

    b configurationHelper() {
        return new b();
    }

    Executor mainThreadExecutor() {
        return new Executor() { // from class: zendesk.support.SupportSdkModule.1
            Handler handler = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(@NonNull Runnable runnable) {
                this.handler.post(runnable);
            }
        };
    }

    p okHttp3Downloader(OkHttpClient okHttpClient) {
        return new p(okHttpClient);
    }

    Gson provides() {
        return new Gson();
    }

    List<ActionHandler> providesActionHandlers() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeepLinkToRequestActionHandler());
        return arrayList;
    }

    q providesPicasso(Context context, p pVar, ExecutorService executorService) {
        return new q.b(context).c(pVar).d(executorService).b(Bitmap.Config.RGB_565).a();
    }

    a providesRequestDiskLruCache(SessionStorage sessionStorage) {
        try {
            return a.s(new File(sessionStorage.getZendeskDataDir(), "request"), 1, 1, 20971520L);
        } catch (IOException e8) {
            e8.printStackTrace();
            return null;
        }
    }

    @SuppressLint({"RestrictedApi"})
    String providesZendeskUrl(ApplicationConfiguration applicationConfiguration) {
        return applicationConfiguration.getZendeskUrl();
    }

    RequestInfoDataSource.LocalDataSource requestInfoDataSource(SupportUiStorage supportUiStorage, Executor executor, ExecutorService executorService) {
        return new RequestInfoDataSource.LocalDataSource(new RequestInfoDataSource.Disk(executor, executorService, supportUiStorage, RequestInfoDataSource.LOCAL));
    }

    SupportUiStorage supportUiStorage(a aVar, Gson gson) {
        return new SupportUiStorage(aVar, gson);
    }
}
