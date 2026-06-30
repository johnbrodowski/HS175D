package com.hy.syma.network;

import android.os.Handler;
import androidx.core.app.NotificationCompat;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public class HKYCallback implements Callback<ResponseBody> {
    private int MSG_ERROR;
    private int MSG_SUCCESS;
    private Handler handler;

    public HKYCallback(Handler handler, int i7, int i8) {
        this.handler = handler;
        this.MSG_SUCCESS = i7;
        this.MSG_ERROR = i8;
    }

    @Override // retrofit2.Callback
    public void onFailure(Call<ResponseBody> call, Throwable th) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(this.MSG_ERROR, "register:" + th.toString() + "\n" + call.toString()));
    }

    @Override // retrofit2.Callback
    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
        if (!response.isSuccessful()) {
            Handler handler = this.handler;
            handler.sendMessage(handler.obtainMessage(this.MSG_ERROR, response.toString()));
            return;
        }
        try {
            String str = new String(response.body().bytes());
            JSONObject jSONObject = new JSONObject(str);
            if ("200".equals(jSONObject.getString("code"))) {
                Handler handler2 = this.handler;
                handler2.sendMessage(handler2.obtainMessage(this.MSG_SUCCESS, str));
            } else {
                Handler handler3 = this.handler;
                handler3.sendMessage(handler3.obtainMessage(this.MSG_ERROR, jSONObject.getString(NotificationCompat.CATEGORY_MESSAGE)));
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }
}
