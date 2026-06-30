package zendesk.support;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import zendesk.core.ActionHandlerRegistry;
import zendesk.core.SdkStartUpProvider;
import zendesk.core.Zendesk;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class SupportSdkStartupProvider extends SdkStartUpProvider {

    @Nullable
    private CreateRequestActionHandler createRequestActionHandler;

    @Nullable
    private RequestListActionHandler requestListActionHandler;

    @Override // zendesk.core.SdkStartUpProvider
    protected void onStartUp(Context context) {
        ActionHandlerRegistry actionHandlerRegistry = Zendesk.INSTANCE.actionHandlerRegistry();
        CreateRequestActionHandler createRequestActionHandler = this.createRequestActionHandler;
        if (createRequestActionHandler != null) {
            actionHandlerRegistry.remove(createRequestActionHandler);
        }
        RequestListActionHandler requestListActionHandler = this.requestListActionHandler;
        if (requestListActionHandler != null) {
            actionHandlerRegistry.remove(requestListActionHandler);
        }
        this.createRequestActionHandler = new CreateRequestActionHandler(context);
        this.requestListActionHandler = new RequestListActionHandler();
        actionHandlerRegistry.add(this.createRequestActionHandler);
        actionHandlerRegistry.add(this.requestListActionHandler);
    }
}
