package zendesk.support.requestlist;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Set;
import zendesk.support.RequestStatus;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RequestInfo {
    private final List<AgentInfo> agentInfos;
    private final Set<String> failedMessageIds;
    private final MessageInfo firstMessageInfo;
    private final MessageInfo lastMessageInfo;

    @Nullable
    private final Date lastUpdated;
    private final String localId;
    private final String remoteId;
    private final RequestStatus requestStatus;
    private final boolean unread;

    public static class AgentInfo {
        private final String avatar;
        private final String id;
        private final String name;

        public AgentInfo(String str, String str2, String str3) {
            this.id = str;
            this.name = str2;
            this.avatar = str3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            AgentInfo agentInfo = (AgentInfo) obj;
            String str = this.id;
            if (str == null ? agentInfo.id != null : !str.equals(agentInfo.id)) {
                return false;
            }
            String str2 = this.name;
            if (str2 == null ? agentInfo.name != null : !str2.equals(agentInfo.name)) {
                return false;
            }
            String str3 = this.avatar;
            String str4 = agentInfo.avatar;
            return str3 != null ? str3.equals(str4) : str4 == null;
        }

        String getAvatar() {
            return this.avatar;
        }

        String getId() {
            return this.id;
        }

        String getName() {
            return this.name;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.avatar;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }
    }

    static class LastUpdatedComparator implements Comparator<RequestInfo> {
        LastUpdatedComparator() {
        }

        @Override // java.util.Comparator
        public int compare(RequestInfo requestInfo, RequestInfo requestInfo2) {
            if (requestInfo2 == null) {
                return 1;
            }
            if (requestInfo.getLastUpdated() == null) {
                return requestInfo2.getLastUpdated() == null ? 0 : -1;
            }
            if (requestInfo2.getLastUpdated() == null) {
                return 1;
            }
            return requestInfo2.getLastUpdated().compareTo(requestInfo.getLastUpdated());
        }
    }

    public static class MessageInfo {
        private final String body;
        private final Date date;
        private final String id;

        public MessageInfo(String str, Date date, String str2) {
            this.id = str;
            this.date = date;
            this.body = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            MessageInfo messageInfo = (MessageInfo) obj;
            String str = this.id;
            if (str == null ? messageInfo.id != null : !str.equals(messageInfo.id)) {
                return false;
            }
            Date date = this.date;
            if (date == null ? messageInfo.date != null : !date.equals(messageInfo.date)) {
                return false;
            }
            String str2 = this.body;
            String str3 = messageInfo.body;
            return str2 != null ? str2.equals(str3) : str3 == null;
        }

        String getBody() {
            return this.body;
        }

        Date getDate() {
            return this.date;
        }

        String getId() {
            return this.id;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            Date date = this.date;
            int iHashCode2 = (iHashCode + (date != null ? date.hashCode() : 0)) * 31;
            String str2 = this.body;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }
    }

    public RequestInfo(String str, String str2, RequestStatus requestStatus, boolean z7, @Nullable Date date, List<AgentInfo> list, MessageInfo messageInfo, MessageInfo messageInfo2, Set<String> set) {
        this.localId = str;
        this.remoteId = str2;
        this.requestStatus = requestStatus;
        this.unread = z7;
        this.lastUpdated = date;
        this.agentInfos = list;
        this.firstMessageInfo = messageInfo;
        this.lastMessageInfo = messageInfo2;
        this.failedMessageIds = set;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RequestInfo requestInfo = (RequestInfo) obj;
        if (this.unread != requestInfo.unread) {
            return false;
        }
        String str = this.localId;
        if (str == null ? requestInfo.localId != null : !str.equals(requestInfo.localId)) {
            return false;
        }
        String str2 = this.remoteId;
        if (str2 == null ? requestInfo.remoteId != null : !str2.equals(requestInfo.remoteId)) {
            return false;
        }
        if (this.requestStatus != requestInfo.requestStatus) {
            return false;
        }
        Date date = this.lastUpdated;
        if (date == null ? requestInfo.lastUpdated != null : !date.equals(requestInfo.lastUpdated)) {
            return false;
        }
        List<AgentInfo> list = this.agentInfos;
        if (list == null ? requestInfo.agentInfos != null : !list.equals(requestInfo.agentInfos)) {
            return false;
        }
        MessageInfo messageInfo = this.firstMessageInfo;
        if (messageInfo == null ? requestInfo.firstMessageInfo != null : !messageInfo.equals(requestInfo.firstMessageInfo)) {
            return false;
        }
        MessageInfo messageInfo2 = this.lastMessageInfo;
        if (messageInfo2 == null ? requestInfo.lastMessageInfo != null : !messageInfo2.equals(requestInfo.lastMessageInfo)) {
            return false;
        }
        Set<String> set = this.failedMessageIds;
        return set != null ? set.equals(requestInfo.failedMessageIds) : requestInfo.failedMessageIds == null;
    }

    public List<AgentInfo> getAgentInfos() {
        return this.agentInfos;
    }

    Set<String> getFailedMessageIds() {
        return this.failedMessageIds;
    }

    MessageInfo getFirstMessageInfo() {
        return this.firstMessageInfo;
    }

    MessageInfo getLastMessageInfo() {
        return this.lastMessageInfo;
    }

    @Nullable
    Date getLastUpdated() {
        return this.lastUpdated;
    }

    public String getLocalId() {
        return this.localId;
    }

    public String getRemoteId() {
        return this.remoteId;
    }

    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public int hashCode() {
        String str = this.localId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.remoteId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        RequestStatus requestStatus = this.requestStatus;
        int iHashCode3 = (((iHashCode2 + (requestStatus != null ? requestStatus.hashCode() : 0)) * 31) + (this.unread ? 1 : 0)) * 31;
        Date date = this.lastUpdated;
        int iHashCode4 = (iHashCode3 + (date != null ? date.hashCode() : 0)) * 31;
        List<AgentInfo> list = this.agentInfos;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        MessageInfo messageInfo = this.firstMessageInfo;
        int iHashCode6 = (iHashCode5 + (messageInfo != null ? messageInfo.hashCode() : 0)) * 31;
        MessageInfo messageInfo2 = this.lastMessageInfo;
        int iHashCode7 = (iHashCode6 + (messageInfo2 != null ? messageInfo2.hashCode() : 0)) * 31;
        Set<String> set = this.failedMessageIds;
        return iHashCode7 + (set != null ? set.hashCode() : 0);
    }

    boolean isClosed() {
        return RequestStatus.Closed.equals(this.requestStatus);
    }

    boolean isUnread() {
        return this.unread;
    }
}
