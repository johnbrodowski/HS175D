package com.hy.syma.network;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
public interface AppService {
    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/appInfo/activate")
    Call<ResponseBody> activate(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/appInfo/online")
    Call<ResponseBody> online(@Body RequestBody requestBody);
}
