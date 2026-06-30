package zendesk.support.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import zendesk.support.RequestStatus;
import zendesk.support.suas.State;

/* JADX INFO: loaded from: classes2.dex */
class StateConversation implements Serializable {
    private final StateIdMapper attachmentIdMapper;
    private final boolean hasAgentReplies;
    private final String localId;
    private final StateIdMapper messageIdMapper;
    private final List<StateMessage> messages;
    private final String remoteId;
    private final RequestStatus status;
    private final List<StateRequestUser> users;

    static class Builder {
        private StateIdMapper attachmentIdMapper;
        private boolean hasAgentReplies;
        private String localId;
        private StateIdMapper messageIdMapper;
        private List<StateMessage> messages;
        private String remoteId;
        private RequestStatus status;
        private List<StateRequestUser> users;

        StateConversation build() {
            return new StateConversation(this.localId, this.remoteId, this.status, this.hasAgentReplies, this.messages, this.users, this.attachmentIdMapper, this.messageIdMapper);
        }

        Builder setAttachmentIdMapper(StateIdMapper stateIdMapper) {
            this.attachmentIdMapper = stateIdMapper;
            return this;
        }

        Builder setHasAgentReplies(boolean z7) {
            this.hasAgentReplies = z7;
            return this;
        }

        Builder setLocalId(String str) {
            this.localId = str;
            return this;
        }

        Builder setMessageIdMapper(StateIdMapper stateIdMapper) {
            this.messageIdMapper = stateIdMapper;
            return this;
        }

        Builder setMessages(List<StateMessage> list) {
            this.messages = list;
            return this;
        }

        Builder setRemoteId(String str) {
            this.remoteId = str;
            return this;
        }

        Builder setStatus(RequestStatus requestStatus) {
            this.status = requestStatus;
            return this;
        }

        Builder setUsers(List<StateRequestUser> list) {
            this.users = list;
            if (!this.hasAgentReplies) {
                this.hasAgentReplies = StateRequestUser.containsAgent(list);
            }
            return this;
        }

        private Builder(String str, String str2, RequestStatus requestStatus, boolean z7, List<StateMessage> list, List<StateRequestUser> list2, StateIdMapper stateIdMapper, StateIdMapper stateIdMapper2) {
            this.localId = str;
            this.remoteId = str2;
            this.status = requestStatus;
            this.hasAgentReplies = z7;
            this.messages = list;
            this.users = list2;
            this.attachmentIdMapper = stateIdMapper;
            this.messageIdMapper = stateIdMapper2;
        }
    }

    static StateConversation fromState(State state) {
        StateConversation stateConversation = (StateConversation) state.getState(StateConversation.class);
        return stateConversation != null ? stateConversation : new StateConversation();
    }

    StateIdMapper getAttachmentIdMapper() {
        return this.attachmentIdMapper;
    }

    String getLocalId() {
        return this.localId;
    }

    StateIdMapper getMessageIdMapper() {
        return this.messageIdMapper;
    }

    List<StateMessage> getMessages() {
        return this.messages;
    }

    String getRemoteId() {
        return this.remoteId;
    }

    RequestStatus getStatus() {
        return this.status;
    }

    List<StateRequestUser> getUsers() {
        return this.users;
    }

    boolean hasAgentReplies() {
        return this.hasAgentReplies;
    }

    Builder newBuilder() {
        return new Builder(this.localId, this.remoteId, this.status, this.hasAgentReplies, this.messages, this.users, this.attachmentIdMapper, this.messageIdMapper);
    }

    public String toString() {
        return "Conversation{localId='" + this.localId + "', remoteId='" + this.remoteId + "', messages=" + this.messages + ", users=" + this.users + ", attachmentIdMapper=" + this.attachmentIdMapper + ", messageIdMapper=" + this.messageIdMapper + '}';
    }

    private StateConversation(String str, String str2, RequestStatus requestStatus, boolean z7, List<StateMessage> list, List<StateRequestUser> list2, StateIdMapper stateIdMapper, StateIdMapper stateIdMapper2) {
        this.localId = str;
        this.remoteId = str2;
        this.status = requestStatus;
        this.hasAgentReplies = z7;
        this.messages = list;
        this.users = list2;
        this.attachmentIdMapper = stateIdMapper;
        this.messageIdMapper = stateIdMapper2;
    }

    StateConversation() {
        this.localId = "";
        this.remoteId = "";
        this.status = null;
        this.hasAgentReplies = false;
        this.messages = new ArrayList();
        this.users = new ArrayList();
        this.attachmentIdMapper = new StateIdMapper();
        this.messageIdMapper = new StateIdMapper();
    }
}
