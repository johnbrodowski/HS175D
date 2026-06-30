package p4;

import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class c extends b {
    public String f(h4.b bVar, String str) throws JSONException {
        e(bVar);
        this.f10067d.put("params", str);
        return this.f10067d.toString();
    }

    @Override // p4.b
    public String toString() {
        return "EmailRequest{jsonObject=" + this.f10067d + '}';
    }
}
