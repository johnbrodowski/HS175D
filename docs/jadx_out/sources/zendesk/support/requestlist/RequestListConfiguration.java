package zendesk.support.requestlist;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import e7.a;
import e7.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RequestListConfiguration implements a {
    private final List<a> configurations;
    private final boolean contactUsButtonVisible;

    public static class Builder {
        private List<a> configurations = new ArrayList();
        private boolean contactUsButtonVisible = true;

        private void setConfigurations(@NonNull List<a> list) {
            this.configurations = list;
        }

        @NonNull
        public a config() {
            return new RequestListConfiguration(this);
        }

        public Intent intent(@NonNull Context context, a... aVarArr) {
            return intent(context, Arrays.asList(aVarArr));
        }

        public void show(@NonNull Context context, a... aVarArr) {
            context.startActivity(intent(context, aVarArr));
        }

        public Builder withContactUsButtonVisible(boolean z7) {
            this.contactUsButtonVisible = z7;
            return this;
        }

        @SuppressLint({"RestrictedApi"})
        public Intent intent(@NonNull Context context, List<a> list) {
            setConfigurations(list);
            a aVarConfig = config();
            Intent intent = new Intent(context, (Class<?>) RequestListActivity.class);
            c.c(intent, aVarConfig);
            return intent;
        }

        public void show(@NonNull Context context, List<a> list) {
            context.startActivity(intent(context, list));
        }
    }

    @Override // e7.a
    @SuppressLint({"RestrictedApi"})
    public List<a> getConfigurations() {
        return c.a(this.configurations, this);
    }

    boolean isContactUsButtonVisible() {
        return this.contactUsButtonVisible;
    }

    private RequestListConfiguration(Builder builder) {
        this.contactUsButtonVisible = builder.contactUsButtonVisible;
        this.configurations = builder.configurations;
    }
}
