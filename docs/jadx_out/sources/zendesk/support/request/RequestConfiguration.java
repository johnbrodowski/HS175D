package zendesk.support.request;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import e5.e;
import e5.f;
import e7.a;
import e7.c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import zendesk.support.AttachmentFile;
import zendesk.support.CustomField;
import zendesk.support.DeepLinkingBroadcastReceiver;
import zendesk.support.Request;
import zendesk.support.RequestStatus;
import zendesk.support.requestlist.RequestInfo;

/* JADX INFO: loaded from: classes2.dex */
public class RequestConfiguration implements a {
    public static final long NO_TICKET_FORM_ID = -1;
    private final List<a> configurations;
    private final List<CustomField> customFields;
    private final List<AttachmentFile> files;
    private final boolean hasAgentReplies;
    private final String localRequestId;
    private final String requestId;
    private final RequestStatus requestStatus;
    private final String requestSubject;
    private final List<String> tags;
    private final long ticketFormId;

    public static class Builder {
        private String requestSubject = "";
        private List<String> tags = new ArrayList(0);
        private String requestId = "";
        private String localRequestId = "";
        private RequestStatus requestStatus = null;
        private boolean hasAgentReplies = false;
        private List<CustomField> customFields = new ArrayList(0);
        private long ticketFormId = -1;
        private List<AttachmentFile> files = new ArrayList(0);
        private List<a> configurations = new ArrayList();

        private void setConfigurations(@NonNull List<a> list) {
            this.configurations = list;
            RequestConfiguration requestConfiguration = (RequestConfiguration) c.d(list, RequestConfiguration.class);
            if (requestConfiguration != null) {
                this.requestSubject = requestConfiguration.getRequestSubject();
                this.tags = requestConfiguration.getTags();
                this.ticketFormId = requestConfiguration.ticketFormId;
                this.customFields = requestConfiguration.customFields;
                this.files = requestConfiguration.getFilesAsAttachments();
            }
        }

        @NonNull
        public a config() {
            return new RequestConfiguration(this.requestSubject, this.tags, this.requestId, this.localRequestId, this.requestStatus, this.customFields, this.ticketFormId, this.files, this.hasAgentReplies, this.configurations);
        }

        public Intent deepLinkIntent(Context context, Intent... intentArr) {
            ArrayList arrayList = new ArrayList(Arrays.asList(intentArr));
            Intent intent = new Intent(context, (Class<?>) DeepLinkingBroadcastReceiver.class);
            intent.putExtra(DeepLinkingBroadcastReceiver.EXTRA_REQUEST_INTENT, intent(context, new a[0]));
            intent.putExtra(DeepLinkingBroadcastReceiver.EXTRA_BACK_STACK_ACTIVITIES, arrayList);
            return intent;
        }

        public Intent intent(Context context, a... aVarArr) {
            return intent(context, Arrays.asList(aVarArr));
        }

        public void show(@NonNull Context context, a... aVarArr) {
            context.startActivity(intent(context, aVarArr));
        }

        public Builder withCustomFields(@NonNull List<CustomField> list) {
            this.customFields = list;
            return this;
        }

        public Builder withFiles(List<File> list) {
            ArrayList arrayList = new ArrayList(list.size());
            for (File file : list) {
                arrayList.add(new AttachmentFile(file.getName(), e.b(e5.c.a(file.getName())), file));
            }
            this.files = arrayList;
            return this;
        }

        public Builder withRequest(@NonNull Request request) {
            this.requestId = request.getId();
            this.requestStatus = request.getStatus();
            this.hasAgentReplies = e5.a.i(request.getLastCommentingAgents());
            return this;
        }

        public Builder withRequestId(@NonNull String str) {
            this.requestId = str;
            return this;
        }

        public Builder withRequestInfo(@NonNull RequestInfo requestInfo) {
            String localId = requestInfo.getLocalId();
            if (f.b(localId)) {
                this.localRequestId = localId;
            }
            String remoteId = requestInfo.getRemoteId();
            if (f.b(remoteId)) {
                this.requestId = remoteId;
            }
            this.requestStatus = requestInfo.getRequestStatus();
            this.hasAgentReplies = e5.a.i(requestInfo.getAgentInfos());
            return this;
        }

        public Builder withRequestSubject(@NonNull String str) {
            this.requestSubject = str;
            return this;
        }

        public Builder withTags(@NonNull String... strArr) {
            this.tags = e5.a.c(Arrays.asList(strArr));
            return this;
        }

        public Builder withTicketForm(long j7, @NonNull List<CustomField> list) {
            this.ticketFormId = j7;
            this.customFields = list;
            return this;
        }

        @SuppressLint({"RestrictedApi"})
        public Intent intent(Context context, List<a> list) {
            setConfigurations(list);
            a aVarConfig = config();
            Intent intent = new Intent(context, (Class<?>) RequestActivity.class);
            c.c(intent, aVarConfig);
            return intent;
        }

        public void show(@NonNull Context context, List<a> list) {
            context.startActivity(intent(context, list));
        }

        public Builder withTags(@NonNull List<String> list) {
            this.tags = e5.a.c(list);
            return this;
        }

        public Intent deepLinkIntent(Context context, List<a> list, Intent... intentArr) {
            ArrayList arrayList = new ArrayList(Arrays.asList(intentArr));
            Intent intent = new Intent(context, (Class<?>) DeepLinkingBroadcastReceiver.class);
            intent.putExtra(DeepLinkingBroadcastReceiver.EXTRA_REQUEST_INTENT, intent(context, list));
            intent.putExtra(DeepLinkingBroadcastReceiver.EXTRA_BACK_STACK_ACTIVITIES, arrayList);
            return intent;
        }

        public Builder withFiles(File... fileArr) {
            return withFiles(Arrays.asList(fileArr));
        }
    }

    RequestConfiguration(String str, List<String> list, String str2, String str3, RequestStatus requestStatus, List<CustomField> list2, long j7, List<AttachmentFile> list3, boolean z7, List<a> list4) {
        this.requestSubject = str;
        this.tags = e5.a.e(list);
        this.requestId = str2;
        this.localRequestId = str3;
        this.requestStatus = requestStatus;
        this.hasAgentReplies = z7;
        this.customFields = list2;
        this.ticketFormId = j7;
        this.files = list3;
        this.configurations = list4;
    }

    @Override // e7.a
    @SuppressLint({"RestrictedApi"})
    public List<a> getConfigurations() {
        return c.a(this.configurations, this);
    }

    public List<CustomField> getCustomFields() {
        return this.customFields;
    }

    public List<StateRequestAttachment> getFiles() {
        ArrayList arrayList = new ArrayList(this.files.size());
        Iterator<AttachmentFile> it = this.files.iterator();
        while (it.hasNext()) {
            arrayList.add(StateRequestAttachment.convert(it.next()));
        }
        return arrayList;
    }

    public List<AttachmentFile> getFilesAsAttachments() {
        return this.files;
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public String getRequestSubject() {
        return this.requestSubject;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public StateRequestTicketForm getTicketForm() {
        return new StateRequestTicketForm(this.ticketFormId, this.customFields);
    }

    public long getTicketFormId() {
        return this.ticketFormId;
    }

    boolean hasAgentReplies() {
        return this.hasAgentReplies;
    }
}
