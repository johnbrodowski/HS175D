package p4;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {
    public Integer f(String str) {
        a(str);
        return Integer.valueOf(this.f10067d.getInt("params"));
    }

    public String g(h4.b bVar, h4.a aVar) throws JSONException {
        e(bVar);
        JSONObject jSONObject = new JSONObject();
        this.f10068e = jSONObject;
        jSONObject.put("appSystem", aVar.a());
        this.f10068e.put("uuid", aVar.l());
        this.f10068e.put("userId", aVar.k());
        this.f10068e.put("version", aVar.m());
        this.f10068e.put("position", aVar.i());
        this.f10068e.put("platformFactoryId", aVar.h());
        this.f10068e.put("name", aVar.g());
        this.f10068e.put("model", aVar.f());
        this.f10068e.put("appId", aVar.c());
        this.f10068e.put("lat", aVar.d());
        this.f10068e.put("lon", aVar.e());
        this.f10068e.put("city", aVar.b());
        this.f10068e.put("province", aVar.j());
        this.f10067d.put("params", this.f10068e);
        return this.f10067d.toString();
    }
}
