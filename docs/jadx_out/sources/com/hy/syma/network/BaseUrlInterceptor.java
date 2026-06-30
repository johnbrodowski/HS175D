package com.hy.syma.network;

import android.util.Log;
import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class BaseUrlInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        HttpUrl httpUrlUrl = request.url();
        Request.Builder builderNewBuilder = request.newBuilder();
        List<String> listHeaders = request.headers(NetConstant.HEAD);
        if (listHeaders == null || listHeaders.size() <= 0) {
            return chain.proceed(request);
        }
        builderNewBuilder.removeHeader("NetConstant.HEAD");
        String str = listHeaders.get(0);
        HttpUrl httpUrl = NetConstant.HEAD_ITEM_MUSIC1.equals(str) ? HttpUrl.parse(NetConstant.HOST_URL) : NetConstant.HEAD_ITEM_MV.equals(str) ? HttpUrl.parse(NetConstant.HOST_MV_URL) : null;
        HttpUrl httpUrlBuild = httpUrlUrl.newBuilder().scheme(httpUrl.scheme()).host(httpUrl.host()).port(httpUrl.port()).build();
        Log.d("getVerificationPhone", "getVerificationPhone:" + httpUrlBuild);
        return chain.proceed(builderNewBuilder.url(httpUrlBuild).build());
    }
}
