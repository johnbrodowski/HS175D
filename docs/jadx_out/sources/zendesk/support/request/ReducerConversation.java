package zendesk.support.request;

import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import e5.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import zendesk.belvedere.MediaResult;
import zendesk.support.CommentResponse;
import zendesk.support.CommentsResponse;
import zendesk.support.Request;
import zendesk.support.RequestStatus;
import zendesk.support.request.ActionCreateComment;
import zendesk.support.request.StateConversation;
import zendesk.support.suas.Action;
import zendesk.support.suas.Reducer;

/* JADX INFO: loaded from: classes2.dex */
class ReducerConversation extends Reducer<StateConversation> {
    ReducerConversation() {
    }

    @Override // zendesk.support.suas.Reducer
    public /* bridge */ /* synthetic */ StateConversation reduce(@NonNull StateConversation stateConversation, @NonNull Action action) {
        return reduce2(stateConversation, (Action<?>) action);
    }

    @Override // zendesk.support.suas.Reducer
    @NonNull
    public StateConversation getInitialState() {
        return new StateConversation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: reduce, reason: avoid collision after fix types in other method */
    public StateConversation reduce2(@NonNull StateConversation stateConversation, @NonNull Action<?> action) {
        String actionType = action.getActionType();
        actionType.hashCode();
        switch (actionType) {
            case "REQUEST_CLOSED":
                return stateConversation.newBuilder().setStatus(RequestStatus.Closed).build();
            case "CREATE_COMMENT_SUCCESS":
            case "CREATE_REQUEST_SUCCESS":
                ActionCreateComment.CreateCommentResult createCommentResult = (ActionCreateComment.CreateCommentResult) action.getData();
                StateIdMapper stateIdMapperAddIdMapping = stateConversation.getMessageIdMapper().addIdMapping(Long.valueOf(createCommentResult.getCommentRemoteId()), Long.valueOf(createCommentResult.getMessage().getId()));
                StateIdMapper attachmentIdMapper = stateConversation.getAttachmentIdMapper();
                for (Map.Entry<Long, Long> entry : createCommentResult.getLocalToRemoteAttachments().getLocalToRemoteIdMap().entrySet()) {
                    attachmentIdMapper = attachmentIdMapper.addIdMapping(entry.getValue(), entry.getKey());
                }
                return stateConversation.newBuilder().setRemoteId(createCommentResult.getRequestId()).setMessageIdMapper(stateIdMapperAddIdMapping).setAttachmentIdMapper(attachmentIdMapper).setMessages(StateMessageMergeUtil.mergeMessages(stateConversation.getMessages(), Collections.singletonList(createCommentResult.getMessage()))).build();
            case "CREATE_COMMENT_ERROR":
            case "CREATE_REQUEST_ERROR":
                return stateConversation.newBuilder().setMessages(StateMessageMergeUtil.mergeMessages(stateConversation.getMessages(), Collections.singletonList((StateMessage) action.getData()))).build();
            case "LOAD_COMMENTS_UPDATE_SUCCESS":
            case "LOAD_COMMENTS_INITIAL_SUCCESS":
                Pair pair = (Pair) action.getData();
                List<CommentResponse> comments = ((CommentsResponse) pair.first).getComments();
                Collections.reverse(comments);
                Pair<Map<Long, StateRequestAttachment>, StateIdMapper> pairConvert = StateRequestAttachment.convert(comments, (Map<Long, MediaResult>) pair.second, stateConversation.getAttachmentIdMapper());
                Pair<List<StateMessage>, StateIdMapper> pairConvert2 = StateMessage.convert(comments, stateConversation.getMessageIdMapper(), pairConvert.first);
                return stateConversation.newBuilder().setMessages(StateMessageMergeUtil.mergeMessages(stateConversation.getMessages(), pairConvert2.first)).setAttachmentIdMapper(pairConvert.second.copy()).setMessageIdMapper(pairConvert2.second.copy()).setUsers(StateMessageMergeUtil.mergeUsers(stateConversation.getUsers(), StateRequestUser.convert(((CommentsResponse) pair.first).getUsers()))).build();
            case "DELETE_MESSAGE":
                return stateConversation.newBuilder().setMessages(StateMessageMergeUtil.removeMessageById(((StateMessage) action.getData()).getId(), stateConversation.getMessages())).build();
            case "START_CONFIG":
                RequestConfiguration requestConfiguration = (RequestConfiguration) action.getData();
                return stateConversation.newBuilder().setLocalId(requestConfiguration.getLocalRequestId()).setRemoteId(requestConfiguration.getRequestId()).setStatus(requestConfiguration.getRequestStatus()).setHasAgentReplies(requestConfiguration.hasAgentReplies()).build();
            case "ATTACHMENT_DOWNLOADED":
                Pair pair2 = (Pair) action.getData();
                StateRequestAttachment stateRequestAttachment = (StateRequestAttachment) pair2.first;
                MediaResult mediaResult = (MediaResult) pair2.second;
                StateRequestAttachment stateRequestAttachmentBuild = stateRequestAttachment.newBuilder().setLocalFile(mediaResult.B()).setLocalUri(mediaResult.H().toString()).build();
                List<StateMessage> messages = stateConversation.getMessages();
                ArrayList arrayList = new ArrayList(messages.size());
                Iterator<StateMessage> it = messages.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().withUpdatedAttachment(stateRequestAttachmentBuild));
                }
                return stateConversation.newBuilder().setMessages(arrayList).build();
            case "CLEAR_MESSAGES":
                return stateConversation.newBuilder().setMessages(Collections.emptyList()).setMessageIdMapper(new StateIdMapper()).setAttachmentIdMapper(new StateIdMapper()).build();
            case "LOAD_REQUEST_SUCCESS":
                Request request = (Request) action.getData();
                return stateConversation.newBuilder().setStatus(request.getStatus()).setHasAgentReplies(a.i(request.getLastCommentingAgents())).build();
            case "LOAD_COMMENTS_FROM_CACHE_SUCCESS":
                StateConversation stateConversation2 = (StateConversation) action.getData();
                return stateConversation.newBuilder().setMessages(stateConversation2.getMessages()).setAttachmentIdMapper(stateConversation2.getAttachmentIdMapper()).setMessageIdMapper(stateConversation2.getMessageIdMapper()).setUsers(stateConversation2.getUsers()).build();
            case "CREATE_COMMENT":
            case "CREATE_REQUEST":
                StateConversation.Builder builderNewBuilder = stateConversation.newBuilder();
                StateMessage stateMessage = (StateMessage) action.getData();
                List<StateMessage> listC = a.c(stateConversation.getMessages());
                listC.add(stateMessage);
                return builderNewBuilder.setMessages(listC).build();
            default:
                return null;
        }
    }
}
