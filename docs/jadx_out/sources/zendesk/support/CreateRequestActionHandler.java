package zendesk.support;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import c5.a;
import com.google.gson.JsonElement;
import com.zendesk.sdk.R$drawable;
import com.zendesk.sdk.R$string;
import e7.c;
import java.util.List;
import java.util.Map;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;
import zendesk.core.Zendesk;
import zendesk.support.request.RequestActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class CreateRequestActionHandler implements ActionHandler {
    private static final String LOG_TAG = "CreateRequestActionHandler";
    private final Context context;

    CreateRequestActionHandler(Context context) {
        this.context = context;
    }

    private static boolean isInitialized() {
        if (Support.INSTANCE.isInitialized() && Zendesk.INSTANCE.isInitialized()) {
            return true;
        }
        a.k(LOG_TAG, "Support SDK contact handler returning false because Support.init(..) or Zendesk.init(..) has not been called!", new Object[0]);
        return false;
    }

    @Override // zendesk.core.ActionHandler
    public boolean canHandle(@NonNull String str) {
        return isInitialized() && "action_contact_option".equals(str);
    }

    @SuppressLint({"RestrictedApi"})
    @VisibleForTesting
    List<e7.a> extractConfigs(Map<String, Object> map) {
        e7.a aVarF = c.f(map, e7.a.class);
        if (aVarF != null) {
            return aVarF.getConfigurations();
        }
        return null;
    }

    @Override // zendesk.core.ActionHandler
    public ActionDescription getActionDescription() {
        String string = this.context.getString(R$string.zs_request_contact_option_leave_a_message);
        return new ActionDescription(string, string, R$drawable.zs_contact_leave_message);
    }

    @Override // zendesk.core.ActionHandler
    public int getPriority() {
        return 0;
    }

    @Override // zendesk.core.ActionHandler
    @SuppressLint({"RestrictedApi"})
    public void handle(@Nullable Map<String, Object> map, @NonNull Context context) {
        if (isInitialized()) {
            List<e7.a> listExtractConfigs = extractConfigs(map);
            if (listExtractConfigs != null) {
                RequestActivity.builder().show(context, listExtractConfigs);
            } else {
                RequestActivity.builder().show(context, new e7.a[0]);
            }
        }
    }

    @Override // zendesk.core.ActionHandler
    public void updateSettings(Map<String, JsonElement> map) {
    }
}
