package zendesk.support;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.a;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import e7.c;
import java.util.Map;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;
import zendesk.support.requestlist.RequestListActivity;
import zendesk.support.requestlist.RequestListConfiguration;

/* JADX INFO: loaded from: classes2.dex */
class RequestListActionHandler implements ActionHandler {
    private static final String LOG_TAG = "RequestListActionHandler";
    private boolean conversationsEnabled;

    RequestListActionHandler() {
    }

    @Override // zendesk.core.ActionHandler
    public boolean canHandle(@NonNull String str) {
        return str.equals("action_conversation_list") && this.conversationsEnabled;
    }

    @Override // zendesk.core.ActionHandler
    @Nullable
    public ActionDescription getActionDescription() {
        return null;
    }

    @Override // zendesk.core.ActionHandler
    public int getPriority() {
        return 0;
    }

    @Override // zendesk.core.ActionHandler
    public void handle(@Nullable Map<String, Object> map, @NonNull Context context) {
        RequestListActivity.builder().show(context, (RequestListConfiguration) c.f(map, RequestListConfiguration.class));
    }

    @Override // zendesk.core.ActionHandler
    public void updateSettings(Map<String, JsonElement> map) {
        JsonElement jsonElement;
        if (map == null) {
            jsonElement = null;
        } else {
            try {
                jsonElement = map.get("support");
            } catch (JsonSyntaxException e8) {
                a.j(LOG_TAG, "Unable to read settings.", e8, new Object[0]);
                return;
            }
        }
        SupportSettings supportSettings = (SupportSettings) new GsonBuilder().create().fromJson(jsonElement, SupportSettings.class);
        if (supportSettings != null) {
            this.conversationsEnabled = supportSettings.getConversations().isEnabled();
        }
    }
}
