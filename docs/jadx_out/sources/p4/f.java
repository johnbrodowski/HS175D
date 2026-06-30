package p4;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f extends b {
    public String f(h4.b bVar, h4.d dVar) throws JSONException {
        e(bVar);
        JSONObject jSONObject = new JSONObject();
        this.f10068e = jSONObject;
        jSONObject.put("platform", dVar.c());
        this.f10068e.put("name", dVar.a());
        this.f10068e.put("password", dVar.b());
        this.f10067d.put("params", this.f10068e);
        return this.f10067d.toString();
    }

    @Override // p4.b
    public String toString() {
        return "UserRequest{jsonObject=" + this.f10067d + '}';
    }
}
