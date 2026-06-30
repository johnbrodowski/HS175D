package com.hy.syma.network;

import i5.l;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes.dex */
public interface MusicInfoService {
    @Streaming
    @GET
    l download(@Url String str);

    @POST("hyChip/upload/params")
    @Multipart
    Call<ResponseBody> fileUpload(@Part("gesture") RequestBody requestBody, @Part("sight") RequestBody requestBody2, @Part MultipartBody.Part part);

    @POST("HyServer/servlet/testPost")
    @Multipart
    Call<ResponseBody> fileUploadTest(@Part("gesture") RequestBody requestBody, @Part("sight") RequestBody requestBody2);

    @GET("hyChip/musicInfo/findPage")
    l getPageList(@Query("start") int i7, @Query("size") int i8);

    @GET("hyChip/musicInfo/testGet")
    l getTest();

    @POST("hyChip/musicInfo/testPost")
    @Multipart
    Call<ResponseBody> testPost(@Part("id") RequestBody requestBody);
}
