package zendesk.support.request;

import d5.a;
import d5.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zendesk.support.Comment;
import zendesk.support.CreateRequest;
import zendesk.support.EndUserComment;
import zendesk.support.Request;
import zendesk.support.RequestProvider;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.request.AttachmentUploadService;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;

/* JADX INFO: loaded from: classes2.dex */
class ActionCreateComment implements AsyncMiddleware.AsyncAction {
    private final ActionFactory af;
    private f attachmentCallback;
    private final AttachmentUploadService attachmentUploader;
    private final StateMessage message;
    private final RequestProvider requestProvider;

    static class CreateCommentResult {
        private final long commentRemoteId;
        private final AttachmentUploadService.AttachmentUploadResult localToRemoteAttachments;
        private final StateMessage message;
        private final String requestId;

        CreateCommentResult(StateMessage stateMessage, String str, long j7, AttachmentUploadService.AttachmentUploadResult attachmentUploadResult) {
            this.message = stateMessage;
            this.requestId = str;
            this.commentRemoteId = j7;
            this.localToRemoteAttachments = attachmentUploadResult;
        }

        long getCommentRemoteId() {
            return this.commentRemoteId;
        }

        AttachmentUploadService.AttachmentUploadResult getLocalToRemoteAttachments() {
            return this.localToRemoteAttachments;
        }

        StateMessage getMessage() {
            return this.message;
        }

        String getRequestId() {
            return this.requestId;
        }
    }

    ActionCreateComment(ActionFactory actionFactory, RequestProvider requestProvider, AttachmentUploadService attachmentUploadService, StateMessage stateMessage) {
        this.af = actionFactory;
        this.requestProvider = requestProvider;
        this.message = stateMessage;
        this.attachmentUploader = attachmentUploadService;
    }

    private void addComment(final AsyncMiddleware.Callback callback, final Dispatcher dispatcher, final StateConversation stateConversation, final AttachmentUploadService.AttachmentUploadResult attachmentUploadResult) {
        EndUserComment endUserComment = new EndUserComment();
        endUserComment.setValue(this.message.getBody());
        endUserComment.setAttachments(getAttachmentToken(attachmentUploadResult.getRequestAttachments()));
        final String remoteId = stateConversation.getRemoteId();
        this.requestProvider.addComment(remoteId, endUserComment, new f() { // from class: zendesk.support.request.ActionCreateComment.2
            @Override // d5.f
            public void onError(a aVar) {
                c5.a.k("RequestActivity", "Unable to add comment to request. Error: '%s'. Message Id: %d", aVar.d(), Long.valueOf(ActionCreateComment.this.message.getId()));
                if (aVar.f() && aVar.getStatus() == 422) {
                    c5.a.k("RequestActivity", "This request (%s) is closed. Error: '%s'. Message Id: %d", remoteId, aVar.d(), Long.valueOf(ActionCreateComment.this.message.getId()));
                    dispatcher.dispatch(ActionCreateComment.this.af.requestClosed());
                }
                dispatcher.dispatch(ActionCreateComment.this.af.createCommentError(aVar, ActionCreateComment.this.message.withError(aVar)));
                callback.done();
            }

            @Override // d5.f
            public void onSuccess(Comment comment) {
                dispatcher.dispatch(ActionCreateComment.this.af.createCommentSuccess(new CreateCommentResult(ActionCreateComment.this.message.withAttachments(attachmentUploadResult.getRequestAttachments()).withDelivered(), remoteId, comment.getId().longValue(), attachmentUploadResult)));
                ActionCreateComment.this.requestProvider.markRequestAsRead(remoteId, stateConversation.getMessageIdMapper().getRemoteIds().size());
                callback.done();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createMessage(StateConversation stateConversation, StateConfig stateConfig, Dispatcher dispatcher, AsyncMiddleware.Callback callback, AttachmentUploadService.AttachmentUploadResult attachmentUploadResult) {
        if (e5.f.b(stateConversation.getRemoteId())) {
            c5.a.b("RequestActivity", "Adding a comment to an existing request. Message Id %s", Long.valueOf(this.message.getId()));
            addComment(callback, dispatcher, stateConversation, attachmentUploadResult);
        } else {
            c5.a.b("RequestActivity", "Creating a new request. Message Id %s", Long.valueOf(this.message.getId()));
            createRequest(callback, dispatcher, attachmentUploadResult, stateConfig);
        }
    }

    private void createRequest(final AsyncMiddleware.Callback callback, final Dispatcher dispatcher, final AttachmentUploadService.AttachmentUploadResult attachmentUploadResult, StateConfig stateConfig) {
        CreateRequest createRequest = new CreateRequest();
        createRequest.setDescription(this.message.getBody());
        createRequest.setAttachments(getAttachmentToken(attachmentUploadResult.getRequestAttachments()));
        if (e5.a.i(stateConfig.getTags())) {
            createRequest.setTags(stateConfig.getTags());
        }
        if (e5.f.b(stateConfig.getSubject())) {
            createRequest.setSubject(stateConfig.getSubject());
        }
        if (stateConfig.getTicketForm() != null) {
            if (stateConfig.getTicketForm().getId() != -1) {
                createRequest.setTicketFormId(Long.valueOf(stateConfig.getTicketForm().getId()));
            }
            createRequest.setCustomFields(stateConfig.getTicketForm().getTicketFieldsForApi());
        }
        this.requestProvider.createRequest(createRequest, new f() { // from class: zendesk.support.request.ActionCreateComment.3
            @Override // d5.f
            public void onError(a aVar) {
                dispatcher.dispatch(ActionCreateComment.this.af.createRequestError(aVar, ActionCreateComment.this.message.withError(aVar)));
                callback.done();
            }

            @Override // d5.f
            public void onSuccess(Request request) {
                dispatcher.dispatch(ActionCreateComment.this.af.createRequestSuccess(new CreateCommentResult(ActionCreateComment.this.message.withAttachments(attachmentUploadResult.getRequestAttachments()).withDelivered(), request.getId(), request.getLastComment().getId().longValue(), attachmentUploadResult)));
                callback.done();
                if (request.getId() != null) {
                    ActionCreateComment.this.requestProvider.markRequestAsRead(request.getId(), 1);
                }
            }
        });
    }

    private List<String> getAttachmentToken(List<StateRequestAttachment> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<StateRequestAttachment> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getToken());
        }
        return arrayList;
    }

    private void waitForAttachments(final Dispatcher dispatcher, GetState getState, final AsyncMiddleware.Callback callback) {
        final StateConversation stateConversationFromState = StateConversation.fromState(getState.getState());
        final StateConfig stateConfigFromState = StateConfig.fromState(getState.getState());
        c5.a.b("RequestActivity", "Waiting for attachments to be uploaded. Message Id: %s", Long.valueOf(this.message.getId()));
        f fVar = new f() { // from class: zendesk.support.request.ActionCreateComment.1
            @Override // d5.f
            public void onError(a aVar) {
                c5.a.k("RequestActivity", "Attachment upload error. '%s'. Message Id: %s", aVar.d(), Long.valueOf(ActionCreateComment.this.message.getId()));
                StateMessage stateMessageWithError = ActionCreateComment.this.message.withError(aVar);
                if (e5.f.b(stateConversationFromState.getRemoteId())) {
                    dispatcher.dispatch(ActionCreateComment.this.af.createCommentError(aVar, stateMessageWithError));
                } else {
                    dispatcher.dispatch(ActionCreateComment.this.af.createRequestError(aVar, stateMessageWithError));
                }
                callback.done();
            }

            @Override // d5.f
            public void onSuccess(AttachmentUploadService.AttachmentUploadResult attachmentUploadResult) {
                c5.a.b("RequestActivity", "Attachments resolved and uploaded. Message Id: %s", Long.valueOf(ActionCreateComment.this.message.getId()));
                ActionCreateComment.this.createMessage(stateConversationFromState, stateConfigFromState, dispatcher, callback, attachmentUploadResult);
            }
        };
        this.attachmentCallback = fVar;
        this.attachmentUploader.setResultListener(fVar);
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
        List<StateRequestAttachment> attachments = this.message.getAttachments();
        String localId = StateConversation.fromState(getState.getState()).getLocalId();
        if (e5.a.i(attachments)) {
            c5.a.b("RequestActivity", "Start uploading %d attachments. Message Id: %s", Integer.valueOf(attachments.size()), Long.valueOf(this.message.getId()));
            this.attachmentUploader.start(localId);
        }
        dispatcher.dispatch(this.af.createComment(this.message.withPending()));
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(Dispatcher dispatcher, GetState getState, AsyncMiddleware.Callback callback) {
        waitForAttachments(dispatcher, getState, callback);
    }
}
