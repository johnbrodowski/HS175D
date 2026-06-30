package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface RequestStorage {
    @NonNull
    List<RequestData> getRequestData();

    boolean isRequestDataExpired();

    void markRequestAsRead(String str, int i7);

    void markRequestAsUnread(String str);

    void storeRequestData(@Nullable List<RequestData> list);

    void updateRequestData(List<Request> list);
}
