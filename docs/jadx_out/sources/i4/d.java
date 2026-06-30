package i4;

import com.hy.syma.network.NetConstant;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import rx.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Retrofit f8507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f8508b;

    public d(b bVar) {
        this.f8508b = bVar;
        this.f8507a = new Retrofit.Builder().baseUrl(NetConstant.HOST_URL).client(new OkHttpClient.Builder().addInterceptor(new a(bVar)).retryOnConnectionFailure(true).connectTimeout(15L, TimeUnit.SECONDS).build()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
    }

    public void a(String str, String str2, Subscriber subscriber) {
        this.f8508b.onStart();
    }
}
