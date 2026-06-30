package zendesk.messaging.ui;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.squareup.picasso.q;
import e5.a;
import h.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import zendesk.messaging.AgentDetails;
import zendesk.messaging.AttachmentSettings;
import zendesk.messaging.Engine;
import zendesk.messaging.EventFactory;
import zendesk.messaging.EventListener;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.R$layout;
import zendesk.messaging.components.DateProvider;
import zendesk.messaging.ui.ActionOptionsView;
import zendesk.messaging.ui.MessagingState;
import zendesk.messaging.ui.TypingIndicatorView;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class MessagingCellFactory {
    private final AvatarStateFactory avatarStateFactory;
    private final AvatarStateRenderer avatarStateRenderer;
    private final MessagingCellPropsFactory cellPropsFactory;
    private final DateProvider dateProvider;
    private final EventFactory eventFactory;
    private final EventListener eventListener;
    private final boolean multilineResponseOptionsEnabled;
    static final String TYPING_INDICATOR_ID = UUID.randomUUID().toString();
    private static final AgentDetails DEFAULT_TYPING_INDICATOR_LABEL_STATE = new AgentDetails("", "", false);

    /* JADX INFO: renamed from: zendesk.messaging.ui.MessagingCellFactory$1, reason: invalid class name */
    abstract class AnonymousClass1 implements OnArticleSuggestionSelectionListener {
    }

    private static class TypingItem extends MessagingItem.Response {
        /* synthetic */ TypingItem(Date date, String str, AgentDetails agentDetails, AnonymousClass1 anonymousClass1) {
            this(date, str, agentDetails);
        }

        private TypingItem(Date date, String str, AgentDetails agentDetails) {
            super(date, str, agentDetails);
        }
    }

    MessagingCellFactory(MessagingCellPropsFactory messagingCellPropsFactory, DateProvider dateProvider, EventListener eventListener, EventFactory eventFactory, AvatarStateRenderer avatarStateRenderer, AvatarStateFactory avatarStateFactory, boolean z7) {
        this.cellPropsFactory = messagingCellPropsFactory;
        this.dateProvider = dateProvider;
        this.eventListener = eventListener;
        this.eventFactory = eventFactory;
        this.avatarStateRenderer = avatarStateRenderer;
        this.avatarStateFactory = avatarStateFactory;
        this.multilineResponseOptionsEnabled = z7;
    }

    private static MessagingCell<ActionOptionsView.State, ActionOptionsView> createActionOptionsCell(MessagingItem.TransferResponse transferResponse, MessagingCellProps messagingCellProps, EventListener eventListener, EventFactory eventFactory, AvatarStateFactory avatarStateFactory, AvatarStateRenderer avatarStateRenderer) {
        ArrayList arrayList = new ArrayList();
        Iterator<Engine.TransferOptionDescription> it = transferResponse.getEngineOptions().iterator();
        if (it.hasNext()) {
            c.a(it.next());
            throw null;
        }
        return new MessagingCell<>(transferResponse.getId(), new ActionOptionsView.State(transferResponse.getMessage(), transferResponse.getAgentDetails().getAgentName(), transferResponse.getAgentDetails().isBot(), messagingCellProps, arrayList, transferResponse.isEnabled(), avatarStateFactory.createAvatarState(transferResponse.getAgentDetails()), avatarStateRenderer), R$layout.zui_cell_action_options, ActionOptionsView.class);
    }

    @Nullable
    private static MessagingCell createCell(MessagingItem messagingItem, MessagingCellProps messagingCellProps, q qVar, AttachmentSettings attachmentSettings, AvatarStateRenderer avatarStateRenderer, AvatarStateFactory avatarStateFactory, EventListener eventListener, EventFactory eventFactory, boolean z7) {
        if (messagingItem instanceof MessagingItem.Response) {
            return createResponseCell((MessagingItem.Response) messagingItem, messagingCellProps, qVar, eventListener, eventFactory, avatarStateRenderer, avatarStateFactory);
        }
        return null;
    }

    @Nullable
    private static MessagingCell createResponseCell(MessagingItem.Response response, MessagingCellProps messagingCellProps, q qVar, EventListener eventListener, EventFactory eventFactory, AvatarStateRenderer avatarStateRenderer, AvatarStateFactory avatarStateFactory) {
        if (response instanceof MessagingItem.TransferResponse) {
            return createActionOptionsCell((MessagingItem.TransferResponse) response, messagingCellProps, eventListener, eventFactory, avatarStateFactory, avatarStateRenderer);
        }
        if (response instanceof TypingItem) {
            return createTypingIndicatorCell((TypingItem) response, messagingCellProps, avatarStateRenderer, avatarStateFactory);
        }
        return null;
    }

    private static MessagingCell<TypingIndicatorView.State, TypingIndicatorView> createTypingIndicatorCell(TypingItem typingItem, MessagingCellProps messagingCellProps, AvatarStateRenderer avatarStateRenderer, AvatarStateFactory avatarStateFactory) {
        return new MessagingCell<>(TYPING_INDICATOR_ID, new TypingIndicatorView.State(messagingCellProps, typingItem.getAgentDetails().getAgentName(), typingItem.getAgentDetails().isBot(), avatarStateFactory.createAvatarState(typingItem.getAgentDetails()), avatarStateRenderer), R$layout.zui_cell_typing_indicator, TypingIndicatorView.class);
    }

    List<MessagingCell> createCells(List<MessagingItem> list, MessagingState.TypingState typingState, q qVar, AttachmentSettings attachmentSettings) {
        if (list == null) {
            return Collections.emptyList();
        }
        List<MessagingItem> listC = a.c(list);
        if (typingState != null && typingState.isTyping()) {
            listC.add(new TypingItem(this.dateProvider.now(), TYPING_INDICATOR_ID, typingState.getAgentDetails() != null ? typingState.getAgentDetails() : DEFAULT_TYPING_INDICATOR_LABEL_STATE, null));
        }
        List<MessagingCellProps> listCreate = this.cellPropsFactory.create(listC);
        ArrayList arrayList = new ArrayList(listC.size());
        for (int i7 = 0; i7 < listC.size(); i7++) {
            MessagingCell messagingCellCreateCell = createCell(listC.get(i7), listCreate.get(i7), qVar, attachmentSettings, this.avatarStateRenderer, this.avatarStateFactory, this.eventListener, this.eventFactory, this.multilineResponseOptionsEnabled);
            if (messagingCellCreateCell != null) {
                arrayList.add(messagingCellCreateCell);
            }
        }
        return arrayList;
    }
}
