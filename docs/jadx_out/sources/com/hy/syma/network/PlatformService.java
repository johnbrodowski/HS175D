package com.hy.syma.network;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
public interface PlatformService {
    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/platform/activate")
    Call<ResponseBody> activate(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/platform/getInformation")
    Call<ResponseBody> getInformation(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/centerMall/getInformation")
    Call<ResponseBody> getMallInformation(@Body RequestBody requestBody);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/instruction/searchByAppName")
    Call<ResponseBody> loadInstructionList(@Body RequestBody requestBody);
}
