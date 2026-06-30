package zendesk.messaging;

import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import e7.a;
import h.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import zendesk.messaging.Event;
import zendesk.messaging.ObservableCounter;
import zendesk.messaging.Update;

/* JADX INFO: loaded from: classes2.dex */
class MessagingModel implements EventListener {
    private static final AttachmentSettings DEFAULT_ATTACHMENT_SETTINGS;
    private static final Update DEFAULT_INPUT_STATE_UPDATE;
    private static final Update DEFAULT_MENU_ITEMS;
    private final List<a> configurations;
    private final MessagingConversationLog conversationLog;
    private final AgentDetails defaultAgentDetails;
    private final Map<Engine, List<MessagingItem>> engineItems;
    private final List<Engine> engines;
    private final MutableLiveData<AttachmentSettings> liveAttachmentSettings;
    private final MutableLiveData<Boolean> liveComposerEnabled;
    private final MutableLiveData<String> liveComposerHint;
    private final MutableLiveData<ConnectionState> liveConnection;
    private final SingleLiveEvent<DialogContent> liveDialogUpdates;
    private final SingleLiveEvent<Banner> liveInterfaceUpdates;
    private final MutableLiveData<Integer> liveKeyboardInputType;
    private final MutableLiveData<List<MenuItem>> liveMenuItems;
    private final MutableLiveData<List<MessagingItem>> liveMessagingItems;
    private final SingleLiveEvent<Update.Action.Navigation> liveNavigationUpdates;
    private final MutableLiveData<Typing> liveTyping;

    static {
        AttachmentSettings attachmentSettings = new AttachmentSettings(0L, false);
        DEFAULT_ATTACHMENT_SETTINGS = attachmentSettings;
        DEFAULT_INPUT_STATE_UPDATE = new Update.State.UpdateInputFieldState("", Boolean.TRUE, attachmentSettings, 131073);
        DEFAULT_MENU_ITEMS = new Update.ApplyMenuItems(new MenuItem[0]);
    }

    MessagingModel(@NonNull Resources resources, @NonNull List<Engine> list, @NonNull MessagingConfiguration messagingConfiguration, @NonNull MessagingConversationLog messagingConversationLog) {
        this.engines = new ArrayList(list.size());
        Iterator<Engine> it = list.iterator();
        while (it.hasNext()) {
            c.a(it.next());
        }
        this.conversationLog = messagingConversationLog;
        this.configurations = messagingConfiguration.getConfigurations();
        this.defaultAgentDetails = messagingConfiguration.getBotAgentDetails(resources);
        this.engineItems = new LinkedHashMap();
        this.liveMessagingItems = new MutableLiveData<>();
        this.liveMenuItems = new MutableLiveData<>();
        this.liveTyping = new MutableLiveData<>();
        this.liveConnection = new MutableLiveData<>();
        this.liveComposerHint = new MutableLiveData<>();
        this.liveKeyboardInputType = new MutableLiveData<>();
        this.liveComposerEnabled = new MutableLiveData<>();
        this.liveAttachmentSettings = new MutableLiveData<>();
        this.liveNavigationUpdates = new SingleLiveEvent<>();
        this.liveInterfaceUpdates = new SingleLiveEvent<>();
        this.liveDialogUpdates = new SingleLiveEvent<>();
    }

    private void startEngine(@NonNull Engine engine) {
        throw null;
    }

    private void startInitialEngine(final List<Engine> list) {
        if (e5.a.g(list)) {
            return;
        }
        if (list.size() == 1) {
            c.a(list.get(0));
            startEngine(null);
            return;
        }
        final ArrayList arrayList = new ArrayList();
        final ObservableCounter observableCounter = new ObservableCounter(new ObservableCounter.OnCountCompletedListener() { // from class: zendesk.messaging.MessagingModel.1
        });
        observableCounter.increment(list.size());
        Iterator<Engine> it = list.iterator();
        if (it.hasNext()) {
            c.a(it.next());
            new Object() { // from class: zendesk.messaging.MessagingModel.2
            };
            throw null;
        }
    }

    @NonNull
    MutableLiveData<AttachmentSettings> getLiveAttachmentSettings() {
        return this.liveAttachmentSettings;
    }

    @NonNull
    MutableLiveData<Boolean> getLiveComposerEnabled() {
        return this.liveComposerEnabled;
    }

    @NonNull
    MutableLiveData<String> getLiveComposerHint() {
        return this.liveComposerHint;
    }

    @NonNull
    LiveData<ConnectionState> getLiveConnection() {
        return this.liveConnection;
    }

    @NonNull
    SingleLiveEvent<DialogContent> getLiveDialogUpdates() {
        return this.liveDialogUpdates;
    }

    @NonNull
    SingleLiveEvent<Banner> getLiveInterfaceUpdates() {
        return this.liveInterfaceUpdates;
    }

    @NonNull
    public MutableLiveData<Integer> getLiveKeyboardInputType() {
        return this.liveKeyboardInputType;
    }

    @NonNull
    LiveData<List<MenuItem>> getLiveMenuItems() {
        return this.liveMenuItems;
    }

    @NonNull
    LiveData<List<MessagingItem>> getLiveMessagingItems() {
        return this.liveMessagingItems;
    }

    @NonNull
    SingleLiveEvent<Update.Action.Navigation> getLiveNavigationUpdates() {
        return this.liveNavigationUpdates;
    }

    @NonNull
    LiveData<Typing> getLiveTyping() {
        return this.liveTyping;
    }

    @Override // zendesk.messaging.EventListener
    public void onEvent(@NonNull Event event) {
        this.conversationLog.addEvent(event);
        if (event.getType().equals("transfer_option_clicked")) {
            Event.EngineSelection engineSelection = (Event.EngineSelection) event;
            Iterator<Engine> it = this.engines.iterator();
            if (it.hasNext()) {
                c.a(it.next());
                engineSelection.getSelectedEngine();
                throw null;
            }
        }
    }

    void start() {
        update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(false));
        startInitialEngine(this.engines);
    }

    void stop() {
    }

    public void update(@NonNull Update update) {
        String type = update.getType();
        type.hashCode();
        switch (type) {
            case "update_input_field_state":
                Update.State.UpdateInputFieldState updateInputFieldState = (Update.State.UpdateInputFieldState) update;
                String hint = updateInputFieldState.getHint();
                if (hint != null) {
                    this.liveComposerHint.postValue(hint);
                }
                Boolean boolIsEnabled = updateInputFieldState.isEnabled();
                if (boolIsEnabled != null) {
                    this.liveComposerEnabled.postValue(boolIsEnabled);
                }
                AttachmentSettings attachmentSettings = updateInputFieldState.getAttachmentSettings();
                if (attachmentSettings != null) {
                    this.liveAttachmentSettings.postValue(attachmentSettings);
                }
                Integer inputType = updateInputFieldState.getInputType();
                if (inputType != null) {
                    this.liveKeyboardInputType.postValue(inputType);
                    return;
                } else {
                    this.liveKeyboardInputType.postValue(131073);
                    return;
                }
            case "apply_messaging_items":
                c.a(update);
                throw null;
            case "show_banner":
                c.a(update);
                throw null;
            case "hide_typing":
                this.liveTyping.postValue(new Typing(false));
                return;
            case "show_dialog":
                c.a(update);
                throw null;
            case "apply_menu_items":
                this.liveMenuItems.postValue(((Update.ApplyMenuItems) update).getMenuItems());
                return;
            case "show_typing":
                c.a(update);
                throw null;
            case "update_connection_state":
                c.a(update);
                throw null;
            case "navigation":
                c.a(update);
                this.liveNavigationUpdates.postValue(null);
                return;
            default:
                return;
        }
    }
}
