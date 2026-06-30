package p4;

import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f10064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f10065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f10066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected JSONObject f10067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected JSONObject f10068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f10069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Gson f10070g = new Gson();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f10071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f10072i;

    protected void a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        this.f10067d = jSONObject;
        c(jSONObject.getString("id"));
        b(this.f10067d.getString("code"));
        d(this.f10067d.getString(NotificationCompat.CATEGORY_MESSAGE));
    }

    public void b(String str) {
        this.f10071h = str;
    }

    public void c(String str) {
        this.f10064a = str;
    }

    public void d(String str) {
        this.f10072i = str;
    }

    protected void e(h4.b bVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.f10067d = jSONObject;
        jSONObject.put("id", bVar.a());
        this.f10067d.put("sign", bVar.b());
        this.f10067d.put("ver", bVar.c());
    }

    public String toString() {
        return "BaseRequest{id='" + this.f10064a + "', sign='" + this.f10065b + "', ver='" + this.f10066c + "', code='" + this.f10071h + "', msg='" + this.f10072i + "', params='" + this.f10069f + "'}";
    }
}
