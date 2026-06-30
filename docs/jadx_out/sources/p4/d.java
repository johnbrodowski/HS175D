package p4;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d extends b {
    public h4.c f(String str) throws JSONException {
        a(str);
        String string = this.f10067d.getString("params");
        h4.c cVar = new h4.c();
        JSONObject jSONObject = new JSONObject(string);
        cVar.c(jSONObject.optInt("platformFactoryId", -1));
        cVar.d(jSONObject.optInt("platformId", -1));
        return cVar;
    }

    public String g(h4.b bVar, String str) throws JSONException {
        e(bVar);
        this.f10067d.put("params", str);
        return this.f10067d.toString();
    }
}
