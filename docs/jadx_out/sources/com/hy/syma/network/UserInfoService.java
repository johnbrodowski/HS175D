package com.hy.syma.network;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
public interface UserInfoService {
    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/user/coverLogin")
    Call<ResponseBody> coverLogin(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/user/deregister")
    Call<ResponseBody> deregister(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/user/emailPasswordCode")
    Call<ResponseBody> emailPasswordCode(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/user/emailRegisterCode")
    Call<ResponseBody> emailRegisterCode(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/user/login")
    Call<ResponseBody> login(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/user/register")
    Call<ResponseBody> register(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/user/updatePassword")
    Call<ResponseBody> updatePassword(@Body RequestBody requestBody);
}
