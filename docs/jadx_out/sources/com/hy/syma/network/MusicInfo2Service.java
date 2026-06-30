package com.hy.syma.network;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
public interface MusicInfo2Service {
    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findACG")
    Call<ResponseBody> findACG(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findAbsolute")
    Call<ResponseBody> findAbsolute(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findAdorable")
    Call<ResponseBody> findAdorable(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findBrainwash")
    Call<ResponseBody> findBrainwash(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCAngry")
    Call<ResponseBody> findCCAngry(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCBright")
    Call<ResponseBody> findCCBright(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCClam")
    Call<ResponseBody> findCCClam(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCDark")
    Call<ResponseBody> findCCDark(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findDefault")
    Call<ResponseBody> findCCDefault(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCDramatic")
    Call<ResponseBody> findCCDramatic(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCFunky")
    Call<ResponseBody> findCCFunky(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCHappy")
    Call<ResponseBody> findCCHappy(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCInspirational")
    Call<ResponseBody> findCCInspirational(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCAngry")
    Call<ResponseBody> findCCRomantic(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/CCMusicInfo/findCCSad")
    Call<ResponseBody> findCCSad(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findChinese")
    Call<ResponseBody> findChinese(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findCure")
    Call<ResponseBody> findCure(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findDJ")
    Call<ResponseBody> findDJ(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findDefault")
    Call<ResponseBody> findDefault(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findDouYin")
    Call<ResponseBody> findDouYin(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findElectronic")
    Call<ResponseBody> findElectronic(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findEurope")
    Call<ResponseBody> findEurope(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findExcitation")
    Call<ResponseBody> findExcitation(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findFunny")
    Call<ResponseBody> findFunny(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findHot")
    Call<ResponseBody> findHot(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findJapanese")
    Call<ResponseBody> findJapanese(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findKey")
    Call<ResponseBody> findKey(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findKeyType")
    Call<ResponseBody> findKeyType(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findKorean")
    Call<ResponseBody> findKorean(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findLastNew")
    Call<ResponseBody> findLastNew(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findRap")
    Call<ResponseBody> findRap(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findRock")
    Call<ResponseBody> findRock(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findSadness")
    Call<ResponseBody> findSadness(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findSport")
    Call<ResponseBody> findSport(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findSweet")
    Call<ResponseBody> findSweet(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findTikTok")
    Call<ResponseBody> findTikTok(@Body RequestBody requestBody);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("hyChip2/musicInfo/findTravel")
    Call<ResponseBody> findTravel(@Body RequestBody requestBody);
}
