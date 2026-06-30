package com.hy.syma.network;

import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.PartMap;

/* JADX INFO: loaded from: classes.dex */
public interface FlightRecordService {
    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/flightRecord/insert")
    @Multipart
    Call<ResponseBody> insert(@Part("content") RequestBody requestBody, @PartMap Map<String, RequestBody> map);

    @Headers({NetConstant.HOST_MV_HEAD})
    @POST("hyChip3/flightRecord/search")
    Call<ResponseBody> search(@Body RequestBody requestBody);
}
