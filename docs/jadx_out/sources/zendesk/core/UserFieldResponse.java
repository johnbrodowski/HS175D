package zendesk.core;

import androidx.annotation.NonNull;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class UserFieldResponse {
    private List<UserField> userFields;

    UserFieldResponse() {
    }

    @NonNull
    List<UserField> getUserFields() {
        return a.c(this.userFields);
    }
}
