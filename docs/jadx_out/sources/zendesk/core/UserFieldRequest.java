package zendesk.core;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class UserFieldRequest {
    private final Map<String, Map<String, String>> user;

    UserFieldRequest(Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("user_fields", map);
        this.user = map2;
    }
}
