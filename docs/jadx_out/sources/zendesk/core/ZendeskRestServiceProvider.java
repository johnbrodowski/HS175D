package zendesk.core;

import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskRestServiceProvider implements RestServiceProvider {
    private final OkHttpClient coreOkHttpClient;
    private final OkHttpClient mediaHttpClient;

    @VisibleForTesting
    final Retrofit retrofit;

    @VisibleForTesting
    final OkHttpClient standardOkHttpClient;

    ZendeskRestServiceProvider(Retrofit retrofit, OkHttpClient okHttpClient, OkHttpClient okHttpClient2, OkHttpClient okHttpClient3) {
        this.retrofit = retrofit;
        this.mediaHttpClient = okHttpClient;
        this.standardOkHttpClient = okHttpClient2;
        this.coreOkHttpClient = okHttpClient3;
    }

    private OkHttpClient.Builder createNonAuthenticatedOkHttpClient() {
        OkHttpClient.Builder builderNewBuilder = this.standardOkHttpClient.newBuilder();
        Iterator<Interceptor> it = builderNewBuilder.interceptors().iterator();
        while (it.hasNext()) {
            if (it.next() instanceof ZendeskAuthHeaderInterceptor) {
                it.remove();
            }
        }
        return builderNewBuilder;
    }

    @Override // zendesk.core.RestServiceProvider
    public <E> E createRestService(Class<E> cls, String str, String str2) {
        return (E) this.retrofit.newBuilder().client(this.standardOkHttpClient.newBuilder().addInterceptor(new UserAgentAndClientHeadersInterceptor(str, str2)).build()).build().create(cls);
    }

    @Override // zendesk.core.RestServiceProvider
    public <E> E createUnauthenticatedRestService(Class<E> cls, String str, String str2, CustomNetworkConfig customNetworkConfig) {
        OkHttpClient.Builder builderCreateNonAuthenticatedOkHttpClient = createNonAuthenticatedOkHttpClient();
        customNetworkConfig.configureOkHttpClient(builderCreateNonAuthenticatedOkHttpClient);
        builderCreateNonAuthenticatedOkHttpClient.addInterceptor(new UserAgentAndClientHeadersInterceptor(str, str2));
        Retrofit.Builder builderNewBuilder = this.retrofit.newBuilder();
        customNetworkConfig.configureRetrofit(builderNewBuilder);
        return (E) builderNewBuilder.client(builderCreateNonAuthenticatedOkHttpClient.build()).build().create(cls);
    }

    @Override // zendesk.core.RestServiceProvider
    public OkHttpClient getCoreOkHttpClient() {
        return this.coreOkHttpClient;
    }

    @Override // zendesk.core.RestServiceProvider
    public OkHttpClient getMediaOkHttpClient() {
        return this.mediaHttpClient;
    }

    @Override // zendesk.core.RestServiceProvider
    public <E> E createRestService(Class<E> cls, String str, String str2, CustomNetworkConfig customNetworkConfig) {
        OkHttpClient.Builder builderNewBuilder = this.standardOkHttpClient.newBuilder();
        customNetworkConfig.configureOkHttpClient(builderNewBuilder);
        builderNewBuilder.addInterceptor(new UserAgentAndClientHeadersInterceptor(str, str2));
        Retrofit.Builder builderNewBuilder2 = this.retrofit.newBuilder();
        customNetworkConfig.configureRetrofit(builderNewBuilder2);
        return (E) builderNewBuilder2.client(builderNewBuilder.build()).build().create(cls);
    }
}
