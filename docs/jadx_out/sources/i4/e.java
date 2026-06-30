package i4;

import com.hy.syma.network.NetConstant;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile e f8509b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Retrofit f8510a;

    private e() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f8510a = new Retrofit.Builder().baseUrl(NetConstant.HOST_URL).addConverterFactory(ScalarsConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(builder.connectTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).readTimeout(5L, timeUnit).build()).build();
    }

    public static e a() {
        if (f8509b == null) {
            synchronized (e.class) {
                try {
                    if (f8509b == null) {
                        f8509b = new e();
                    }
                } finally {
                }
            }
        }
        return f8509b;
    }

    private Retrofit c() {
        return this.f8510a;
    }

    public Retrofit b() {
        if (this.f8510a == null) {
            this.f8510a = a().c();
        }
        return this.f8510a;
    }
}
