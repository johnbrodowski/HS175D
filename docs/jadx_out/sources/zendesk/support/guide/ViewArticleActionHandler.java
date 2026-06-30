package zendesk.support.guide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import c5.a;
import com.google.gson.JsonElement;
import e5.f;
import e7.c;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;

/* JADX INFO: loaded from: classes2.dex */
class ViewArticleActionHandler implements ActionHandler {
    private static final String HC_PATH_ELEMENT_ARTICLE = "articles";
    private static final String HC_PATH_ELEMENT_HC = "hc";
    private static final String HC_PATH_ELEMENT_NAME_SEPARATOR = "-";
    private static final String HELP_CENTER_ARTICLE_ID = "help_center_article_id";
    private static final String HELP_CENTER_ARTICLE_TITLE = "help_center_article_title";
    static final String HELP_CENTER_VIEW_ARTICLE = "help_center_view_article";
    private static final String LOG_TAG = "ViewArticleActionHandle";

    static class ActionPayload {
        private final String action;
        private final Map<String, Object> payload;

        private ActionPayload(String str, Map<String, Object> map) {
            this.action = str;
            this.payload = map;
        }

        static ActionPayload invalid(String str) {
            return new ActionPayload(str, null);
        }

        static ActionPayload valid(String str, Map<String, Object> map) {
            return new ActionPayload(str, map);
        }

        public String getAction() {
            return this.action;
        }

        public Map<String, Object> getPayload() {
            return this.payload;
        }

        boolean isValid() {
            return f.b(this.action) && this.payload != null;
        }
    }

    ViewArticleActionHandler() {
    }

    @NonNull
    public static Map<String, Object> data(long j7, @NonNull String str) {
        HashMap map = new HashMap();
        map.put(HELP_CENTER_ARTICLE_ID, Long.valueOf(j7));
        map.put(HELP_CENTER_ARTICLE_TITLE, str);
        return map;
    }

    @Override // zendesk.core.ActionHandler
    public boolean canHandle(String str) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl == null) {
            return false;
        }
        return parse(httpUrl).isValid();
    }

    @Override // zendesk.core.ActionHandler
    public ActionDescription getActionDescription() {
        return null;
    }

    @Override // zendesk.core.ActionHandler
    public int getPriority() {
        return 0;
    }

    @Override // zendesk.core.ActionHandler
    public void handle(@Nullable Map<String, Object> map, @NonNull Context context) {
        HttpUrl httpUrl;
        if (map == null) {
            a.k(LOG_TAG, "Property map is null, cannot open article.", new Object[0]);
            return;
        }
        String str = (String) map.get(HELP_CENTER_VIEW_ARTICLE);
        if (f.d(str) || (httpUrl = HttpUrl.parse(str)) == null) {
            return;
        }
        ActionPayload actionPayload = parse(httpUrl);
        if (actionPayload.isValid() && actionPayload.payload.containsKey(HELP_CENTER_ARTICLE_ID)) {
            long jLongValue = ((Long) actionPayload.payload.get(HELP_CENTER_ARTICLE_ID)).longValue();
            e7.a aVarF = c.f(map, e7.a.class);
            ViewArticleActivity.builder(jLongValue).show(context, aVarF != null ? aVarF.getConfigurations() : Collections.emptyList());
        }
    }

    @VisibleForTesting
    ActionPayload parse(@NonNull HttpUrl httpUrl) {
        String strTrim;
        List<String> listPathSegments = httpUrl.pathSegments();
        if (listPathSegments.size() < 3 || listPathSegments.size() > 4) {
            return ActionPayload.invalid(HELP_CENTER_VIEW_ARTICLE);
        }
        int iIndexOf = listPathSegments.indexOf(HC_PATH_ELEMENT_ARTICLE);
        if (HC_PATH_ELEMENT_HC.equals(listPathSegments.get(0))) {
            if (iIndexOf == 1 || iIndexOf == 2) {
                if (iIndexOf + 2 != listPathSegments.size()) {
                    return ActionPayload.invalid(HELP_CENTER_VIEW_ARTICLE);
                }
                String str = listPathSegments.get(iIndexOf + 1);
                String[] strArrSplit = str.split(HC_PATH_ELEMENT_NAME_SEPARATOR);
                if (e5.a.h(strArrSplit)) {
                    return ActionPayload.invalid(HELP_CENTER_VIEW_ARTICLE);
                }
                try {
                    long j7 = Long.parseLong(strArrSplit[0]);
                    StringBuilder sb = new StringBuilder(str.length());
                    if (strArrSplit.length > 1) {
                        int length = strArrSplit.length;
                        for (int i7 = 1; i7 < length; i7++) {
                            sb.append(strArrSplit[i7]);
                            sb.append(' ');
                        }
                        strTrim = sb.toString().trim();
                    } else {
                        strTrim = "";
                    }
                    return ActionPayload.valid(HELP_CENTER_VIEW_ARTICLE, data(j7, strTrim));
                } catch (NumberFormatException unused) {
                    return ActionPayload.invalid(HELP_CENTER_VIEW_ARTICLE);
                }
            }
        }
        return ActionPayload.invalid(HELP_CENTER_VIEW_ARTICLE);
    }

    @Override // zendesk.core.ActionHandler
    public void updateSettings(Map<String, JsonElement> map) {
    }
}
