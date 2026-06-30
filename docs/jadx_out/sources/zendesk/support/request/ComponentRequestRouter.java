package zendesk.support.request;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import c5.a;
import com.zendesk.sdk.R$id;
import e5.f;
import java.util.concurrent.atomic.AtomicReference;
import zendesk.support.request.StateError;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;

/* JADX INFO: loaded from: classes2.dex */
class ComponentRequestRouter implements Listener<RequestScreen> {
    private final AppCompatActivity activity;
    private final RequestComponent component;
    private RequestView currentScreen;
    private final RequestViewConversationsDisabled disabledView;
    private final RequestViewConversationsEnabled enabledView;
    private final boolean isCleanStart;
    private final RequestViewLoading loadingView;
    private final ViewGroup root;
    private final AtomicReference<RequestScreen> screen = new AtomicReference<>();

    /* JADX INFO: renamed from: zendesk.support.request.ComponentRequestRouter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$support$request$ComponentRequestRouter$RequestScreen;

        static {
            int[] iArr = new int[RequestScreen.values().length];
            $SwitchMap$zendesk$support$request$ComponentRequestRouter$RequestScreen = iArr;
            try {
                iArr[RequestScreen.Loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$support$request$ComponentRequestRouter$RequestScreen[RequestScreen.EmailForm.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$support$request$ComponentRequestRouter$RequestScreen[RequestScreen.Conversation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$support$request$ComponentRequestRouter$RequestScreen[RequestScreen.Fin.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static class RequestRouterSelector implements StateSelector<RequestScreen> {
        RequestRouterSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        @Nullable
        public RequestScreen selectData(@NonNull State state) {
            StateConfig stateConfigFromState = StateConfig.fromState(state);
            StateConversation stateConversationFromState = StateConversation.fromState(state);
            StateSettings settings = stateConfigFromState.getSettings();
            StateError stateErrorFromState = StateError.fromState(state);
            boolean zHasSettings = settings.hasSettings();
            boolean zB = f.b(stateConversationFromState.getRemoteId());
            boolean zIsConversationsEnabled = settings.isConversationsEnabled();
            boolean zHasIdentityEmailAddress = settings.hasIdentityEmailAddress();
            boolean zIsNeverRequestEmailOn = settings.isNeverRequestEmailOn();
            if (stateErrorFromState.getState() == StateError.ErrorType.NoAccess) {
                a.e("RequestActivity", "Network returned 'No Access'. Ticket is not longer valid. Error: '%s'", stateErrorFromState.getMessage());
                return RequestScreen.Fin;
            }
            if (!zHasSettings) {
                return RequestScreen.Loading;
            }
            if (zIsConversationsEnabled) {
                return RequestScreen.Conversation;
            }
            if (zB) {
                a.k("RequestActivity", "Conversations are disabled. Exiting RequestActivity", new Object[0]);
                return RequestScreen.Fin;
            }
            if (zHasIdentityEmailAddress || !zIsNeverRequestEmailOn) {
                return RequestScreen.EmailForm;
            }
            a.k("RequestActivity", "Conversations are disabled, never request email is enabled, with this configuration tickets would go into a black hole. Exiting RequestActivity.", new Object[0]);
            return RequestScreen.Fin;
        }
    }

    enum RequestScreen {
        Loading,
        EmailForm,
        Conversation,
        Fin
    }

    ComponentRequestRouter(AppCompatActivity appCompatActivity, ViewGroup viewGroup, RequestViewConversationsDisabled requestViewConversationsDisabled, RequestViewConversationsEnabled requestViewConversationsEnabled, RequestViewLoading requestViewLoading, RequestComponent requestComponent, boolean z7) {
        this.activity = appCompatActivity;
        this.root = viewGroup;
        this.disabledView = requestViewConversationsDisabled;
        this.enabledView = requestViewConversationsEnabled;
        this.loadingView = requestViewLoading;
        this.component = requestComponent;
        this.isCleanStart = z7;
    }

    static ComponentRequestRouter create(AppCompatActivity appCompatActivity, boolean z7, RequestComponent requestComponent) {
        return new ComponentRequestRouter(appCompatActivity, (ViewGroup) appCompatActivity.findViewById(R$id.activity_request_root), (RequestViewConversationsDisabled) appCompatActivity.findViewById(R$id.activity_request_conversation_disabled), (RequestViewConversationsEnabled) appCompatActivity.findViewById(R$id.activity_request_conversation), (RequestViewLoading) appCompatActivity.findViewById(R$id.activity_request_loading), requestComponent, z7);
    }

    private void displayView(View view, View... viewArr) {
        TransitionManager.beginDelayedTransition(this.root, new Fade());
        view.setVisibility(0);
        for (View view2 : viewArr) {
            view2.setVisibility(8);
        }
        this.activity.invalidateOptionsMenu();
        TransitionManager.endTransitions(this.root);
    }

    RequestView getCurrentScreen() {
        return this.currentScreen;
    }

    StateSelector<RequestScreen> getSelector() {
        return new RequestRouterSelector();
    }

    @Override // zendesk.support.suas.Listener
    public void update(@NonNull RequestScreen requestScreen) {
        if (this.screen.getAndSet(requestScreen) == requestScreen) {
            return;
        }
        int i7 = AnonymousClass1.$SwitchMap$zendesk$support$request$ComponentRequestRouter$RequestScreen[requestScreen.ordinal()];
        if (i7 == 1) {
            a.b("RequestActivity", "Installing screen: 'Loading Screen'", new Object[0]);
            RequestViewLoading requestViewLoading = this.loadingView;
            this.currentScreen = requestViewLoading;
            displayView(requestViewLoading, this.disabledView, this.enabledView);
            return;
        }
        if (i7 == 2) {
            a.b("RequestActivity", "Installing screen: 'Conversations Disabled Screen'", new Object[0]);
            RequestViewConversationsDisabled requestViewConversationsDisabled = this.disabledView;
            this.currentScreen = requestViewConversationsDisabled;
            displayView(requestViewConversationsDisabled, this.enabledView, this.loadingView);
            this.disabledView.init(this.component);
            return;
        }
        if (i7 != 3) {
            if (i7 != 4) {
                return;
            }
            a.b("RequestActivity", "Installing screen: 'Finish'", new Object[0]);
            this.activity.finish();
            return;
        }
        a.b("RequestActivity", "Installing screen: 'Conversations Enabled Screen'", new Object[0]);
        RequestViewConversationsEnabled requestViewConversationsEnabled = this.enabledView;
        this.currentScreen = requestViewConversationsEnabled;
        displayView(requestViewConversationsEnabled, this.disabledView, this.loadingView);
        this.enabledView.init(this.component, this.isCleanStart);
    }
}
