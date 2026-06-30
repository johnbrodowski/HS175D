package t4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Handler;
import android.util.Log;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.network.AppService;
import com.hy.syma.network.HKYCallback;
import com.hy.syma.network.PlatformService;
import com.hy.syma.network.WebRetrofitManager;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static void a(Context context, Handler handler, int i7, int i8) {
        h4.b bVar = new h4.b("12345678");
        SettingHelper settingHelperO = SettingHelper.O(context);
        RequestBody requestBodyCreate = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", settingHelperO.f0());
            jSONObject.put("uuid", settingHelperO.w());
            jSONObject.put("firmwareVersion", settingHelperO.u0());
            String strG = new p4.d().g(bVar, jSONObject.toString());
            requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), strG);
            Log.i("OKHttpUtil", "HeadPresenter activation " + strG);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        ((PlatformService) WebRetrofitManager.getInstance().getRetrofit().create(PlatformService.class)).activate(requestBodyCreate).enqueue(new HKYCallback(handler, i7, i8));
    }

    public static void b(Context context, Handler handler, int i7, int i8) {
        SettingHelper settingHelperO = SettingHelper.O(context);
        h4.b bVar = new h4.b("123");
        PackageInfo packageInfoB = a0.b(context);
        h4.a aVar = new h4.a();
        aVar.n(a0.d());
        aVar.s(a0.c());
        aVar.t(context.getString(packageInfoB.applicationInfo.labelRes));
        aVar.z(packageInfoB.versionName);
        aVar.u(settingHelperO.g0());
        aVar.v(settingHelperO.W());
        aVar.y(new g(context).a().toString());
        aVar.x(settingHelperO.q0());
        aVar.p(settingHelperO.b());
        aVar.q(settingHelperO.d0());
        aVar.r(settingHelperO.e0());
        aVar.o(settingHelperO.V());
        aVar.w(settingHelperO.X());
        RequestBody requestBodyCreate = null;
        try {
            String strG = new p4.a().g(bVar, aVar);
            requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), strG);
            Log.i("OKHttpUtil", "HeadPresenter appActivate json:" + strG);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        ((AppService) WebRetrofitManager.getInstance().getRetrofit().create(AppService.class)).activate(requestBodyCreate).enqueue(new HKYCallback(handler, i7, i8));
    }

    public static void c(Context context, Handler handler, int i7, int i8) {
        RequestBody requestBodyCreate = null;
        try {
            String strF = new p4.e().f(new h4.b("123"), Integer.valueOf(SettingHelper.O(context).b()));
            requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), strF);
            Log.i("OKHttpUtil", "HeadPresenter appOnline " + strF);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        ((AppService) WebRetrofitManager.getInstance().getRetrofit().create(AppService.class)).online(requestBodyCreate).enqueue(new HKYCallback(handler, i7, i8));
    }
}
