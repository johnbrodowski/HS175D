package zendesk.support;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.TaskStackBuilder;
import com.google.gson.JsonElement;
import e7.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;
import zendesk.support.requestlist.RequestListActivity;

/* JADX INFO: loaded from: classes2.dex */
class DeepLinkToRequestActionHandler implements ActionHandler {
    private static final String BACK_STACK_ACTIVITIES = "back_stack_activities";
    private static final String REQUEST_INTENT = "request_ui_config";
    static final String REQUEST_VIEW_CONVERSATION = "request_view_conversation";

    DeepLinkToRequestActionHandler() {
    }

    static Map<String, Object> data(Intent intent, List<Intent> list) {
        HashMap map = new HashMap();
        map.put(REQUEST_INTENT, intent);
        map.put(BACK_STACK_ACTIVITIES, list);
        return map;
    }

    @Override // zendesk.core.ActionHandler
    public boolean canHandle(String str) {
        return str.equals(REQUEST_VIEW_CONVERSATION);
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
        TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(context);
        if (map != null) {
            Iterator it = ((List) map.get(BACK_STACK_ACTIVITIES)).iterator();
            while (it.hasNext()) {
                taskStackBuilderCreate.addNextIntentWithParentStack((Intent) it.next());
            }
        }
        taskStackBuilderCreate.addNextIntentWithParentStack(RequestListActivity.builder().intent(context, new a[0]));
        if (map != null) {
            taskStackBuilderCreate.addNextIntentWithParentStack((Intent) map.get(REQUEST_INTENT));
        }
        taskStackBuilderCreate.startActivities();
    }

    @Override // zendesk.core.ActionHandler
    public void updateSettings(Map<String, JsonElement> map) {
    }
}
