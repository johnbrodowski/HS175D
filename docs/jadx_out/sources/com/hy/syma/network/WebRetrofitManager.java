package com.hy.syma.network;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes.dex */
public class WebRetrofitManager {
    private static volatile WebRetrofitManager instance;
    private Retrofit mRetrofit;

    private WebRetrofitManager() {
        OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.mRetrofit = new Retrofit.Builder().baseUrl(NetConstant.HOST_MV_URL).client(builderNewBuilder.connectTimeout(2500L, timeUnit).readTimeout(2500L, timeUnit).writeTimeout(2500L, timeUnit).addInterceptor(new BaseUrlInterceptor()).build()).addConverterFactory(ScalarsConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
    }

    public static WebRetrofitManager getInstance() {
        if (instance == null) {
            synchronized (WebRetrofitManager.class) {
                try {
                    if (instance == null) {
                        instance = new WebRetrofitManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private Retrofit initRetrofit() {
        return this.mRetrofit;
    }

    public Retrofit getRetrofit() {
        if (this.mRetrofit == null) {
            this.mRetrofit = getInstance().initRetrofit();
        }
        return this.mRetrofit;
    }
}
