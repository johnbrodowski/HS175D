package zendesk.support;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface RequestMigrator {
    void clearLegacyRequestStorage();

    List<RequestData> getLegacyRequests();
}
