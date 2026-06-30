package zendesk.support.request;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.zendesk.sdk.R$id;
import e5.a;
import e5.f;
import java.util.ArrayList;
import java.util.List;
import zendesk.belvedere.MediaResult;
import zendesk.belvedere.d;
import zendesk.support.RequestStatus;
import zendesk.support.UiUtils;
import zendesk.support.request.ViewMessageComposer;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;

/* JADX INFO: loaded from: classes2.dex */
class ComponentMessageComposer implements Listener<MessageComposerModel>, ViewMessageComposer.InputListener, d.b {
    private final ActionFactory actionFactory;
    private final AppCompatActivity activity;
    private final Dispatcher dispatcher;
    private final d imageStream;
    private final ViewMessageComposer messageComposerView;
    private final MessageComposerSelector messageFieldSelector = new MessageComposerSelector();
    private final AttachmentHelper attachmentHelper = new AttachmentHelper(R$id.attachments_indicator_icon, R$id.message_composer_send_btn);

    static class MessageComposerModel {
        private final boolean attachmentsButtonEnabled;
        private final List<StateRequestAttachment> extraAttachments;
        private final long maxFileSize;
        private final boolean messageComposerVisible;
        private final List<StateRequestAttachment> requestAttachments;
        private final boolean sendButtonEnabled;

        MessageComposerModel(List<StateRequestAttachment> list, List<StateRequestAttachment> list2, long j7, boolean z7, boolean z8, boolean z9) {
            this.requestAttachments = list;
            this.extraAttachments = list2;
            this.maxFileSize = j7;
            this.sendButtonEnabled = z7;
            this.attachmentsButtonEnabled = z8;
            this.messageComposerVisible = z9;
        }

        List<StateRequestAttachment> getExtraAttachments() {
            return this.extraAttachments;
        }

        long getMaxFileSize() {
            return this.maxFileSize;
        }

        List<StateRequestAttachment> getRequestAttachments() {
            return this.requestAttachments;
        }

        boolean isAttachmentsButtonEnabled() {
            return this.attachmentsButtonEnabled;
        }

        boolean isMessageComposerVisible() {
            return this.messageComposerVisible;
        }

        boolean isSendButtonEnabled() {
            return this.sendButtonEnabled;
        }
    }

    static class MessageComposerSelector implements StateSelector<MessageComposerModel> {
        MessageComposerSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        public MessageComposerModel selectData(@NonNull State state) {
            StateAttachments stateAttachmentsFromState = StateAttachments.fromState(state);
            StateConfig stateConfigFromState = StateConfig.fromState(state);
            StateConversation stateConversationFromState = StateConversation.fromState(state);
            return new MessageComposerModel(a.c(stateAttachmentsFromState.getSelectedAttachments()), new ArrayList(stateAttachmentsFromState.getAllSelectedAttachments()), stateConfigFromState.getSettings().getMaxAttachmentSize(), f.b(stateConversationFromState.getRemoteId()), stateConfigFromState.getSettings().isAttachmentsEnabled(), stateConversationFromState.getStatus() != RequestStatus.Closed);
        }
    }

    ComponentMessageComposer(AppCompatActivity appCompatActivity, d dVar, ViewMessageComposer viewMessageComposer, Dispatcher dispatcher, ActionFactory actionFactory) {
        this.activity = appCompatActivity;
        this.messageComposerView = viewMessageComposer;
        this.dispatcher = dispatcher;
        this.actionFactory = actionFactory;
        this.imageStream = dVar;
        viewMessageComposer.addListener(this);
        initImagePicker();
    }

    private void initImagePicker() {
        this.imageStream.c(this);
        if (this.imageStream.e().getInputTrap().hasFocus()) {
            this.messageComposerView.requestFocusForInput();
        }
        if (this.imageStream.q()) {
            this.messageComposerView.post(new Runnable() { // from class: zendesk.support.request.ComponentMessageComposer.1
                @Override // java.lang.Runnable
                public void run() {
                    ComponentMessageComposer.this.onAddAttachmentsRequested();
                }
            });
        }
    }

    public StateSelector<MessageComposerModel> getSelector() {
        return this.messageFieldSelector;
    }

    boolean hasUnsavedInput() {
        return f.b(this.messageComposerView.getMessage()) || a.i(this.attachmentHelper.getSelectedAttachments());
    }

    @Override // zendesk.support.request.ViewMessageComposer.InputListener
    public void onAddAttachmentsRequested() {
        if (this.imageStream.g()) {
            this.imageStream.dismiss();
        } else {
            this.attachmentHelper.showImagePicker(this.activity);
        }
    }

    @Override // zendesk.belvedere.d.b
    public void onDismissed() {
        this.messageComposerView.requestFocusForInput();
    }

    @Override // zendesk.belvedere.d.b
    public void onMediaDeselected(List<MediaResult> list) {
        this.dispatcher.dispatch(this.actionFactory.deselectAttachment(list));
        if (this.imageStream.g()) {
            return;
        }
        onAddAttachmentsRequested();
    }

    @Override // zendesk.belvedere.d.b
    public void onMediaSelected(List<MediaResult> list) {
        this.dispatcher.dispatch(this.actionFactory.selectAttachment(list));
        if (this.imageStream.g()) {
            return;
        }
        onAddAttachmentsRequested();
    }

    @Override // zendesk.support.request.ViewMessageComposer.InputListener
    public void onSendMessageRequested(@NonNull String str) {
        if (this.imageStream.g()) {
            this.imageStream.dismiss();
        }
        this.dispatcher.dispatch(this.actionFactory.createCommentAsync(str, this.attachmentHelper.getSelectedAttachments()));
        this.dispatcher.dispatch(this.actionFactory.clearAttachments());
        this.dispatcher.dispatch(this.actionFactory.updateCommentsAsync());
    }

    @Override // zendesk.belvedere.d.b
    public void onVisible() {
        this.messageComposerView.post(new Runnable() { // from class: zendesk.support.request.ComponentMessageComposer.2
            @Override // java.lang.Runnable
            public void run() {
                ComponentMessageComposer.this.messageComposerView.triggerStateUpdate();
            }
        });
    }

    @Override // zendesk.support.suas.Listener
    public void update(@NonNull MessageComposerModel messageComposerModel) {
        this.attachmentHelper.updateMaxFileSize(messageComposerModel.getMaxFileSize());
        this.attachmentHelper.updateAttachments(messageComposerModel.getRequestAttachments(), messageComposerModel.getExtraAttachments());
        this.messageComposerView.setAttachmentsCount(messageComposerModel.getRequestAttachments().size());
        this.messageComposerView.enableSendButton(messageComposerModel.isSendButtonEnabled());
        this.messageComposerView.enableAttachmentsButton(messageComposerModel.isAttachmentsButtonEnabled());
        this.messageComposerView.hide(!messageComposerModel.isMessageComposerVisible());
        if (messageComposerModel.isMessageComposerVisible()) {
            return;
        }
        UiUtils.dismissKeyboard(this.messageComposerView);
    }
}
