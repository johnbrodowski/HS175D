package org.libsdl.app;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;
import rx.Observable;

/* JADX INFO: loaded from: classes.dex */
public interface MusicInfoService {
    @POST("hyChip/upload/params")
    @Multipart
    Call<ResponseBody> fileUpload(@Part("gesture") RequestBody requestBody, @Part("sight") RequestBody requestBody2, @Part MultipartBody.Part part);

    @GET("hyChip/musicInfo/findPage")
    Observable<String> getPageList(@Query("start") int i7, @Query("size") int i8);
}
