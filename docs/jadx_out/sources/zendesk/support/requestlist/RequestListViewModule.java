package zendesk.support.requestlist;

import androidx.annotation.RestrictTo;
import com.squareup.picasso.q;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RequestListViewModule {
    private final RequestListActivity activity;
    private final RequestListConfiguration config;

    public RequestListViewModule(RequestListActivity requestListActivity, RequestListConfiguration requestListConfiguration) {
        this.activity = requestListActivity;
        this.config = requestListConfiguration;
    }

    RequestListView view(q qVar) {
        return new RequestListView(this.activity, this.config, qVar);
    }
}
