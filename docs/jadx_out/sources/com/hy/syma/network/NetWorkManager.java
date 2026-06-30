package com.hy.syma.network;

import android.os.Handler;
import android.util.Log;
import java.io.File;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public class NetWorkManager {
    private static final String TAG = "NetWorkManager";
    private Handler handler;
    private WebRetrofitManager webRetrofitManager;

    public Handler getHandler() {
        return this.handler;
    }

    public void setHandler(Handler handler) {
        this.handler = handler;
    }

    public void uploadFile(int i7, int i8, File file, final int i9, final int i10) {
        if (this.webRetrofitManager == null) {
            this.webRetrofitManager = WebRetrofitManager.getInstance();
        }
        Call<ResponseBody> callFileUpload = ((MusicInfoService) this.webRetrofitManager.getRetrofit().create(MusicInfoService.class)).fileUpload(RequestBody.create(MediaType.parse("text/plain"), String.valueOf(i8)), RequestBody.create(MediaType.parse("text/plain"), String.valueOf(i7)), MultipartBody.Part.createFormData("file", file.getName(), RequestBody.create(MediaType.parse("application/octet-stream"), file)));
        Log.i(TAG, "loadCall:" + callFileUpload.toString() + " \n");
        callFileUpload.enqueue(new Callback<ResponseBody>() { // from class: com.hy.syma.network.NetWorkManager.1
            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable th) {
                Log.i(NetWorkManager.TAG, "onFailure");
                NetWorkManager.this.handler.sendMessage(NetWorkManager.this.handler.obtainMessage(i10, th.toString() + "\n" + call.toString()));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Log.i(NetWorkManager.TAG, "onResponse response:" + response.toString());
                if (NetWorkManager.this.handler != null) {
                    NetWorkManager.this.handler.sendMessage(NetWorkManager.this.handler.obtainMessage(i9, Integer.valueOf(response.code())));
                }
            }
        });
    }
}
