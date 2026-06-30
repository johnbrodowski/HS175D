package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class User {
    private final Long id = -1L;
    private final String name = "";
    private final Attachment photo = null;
    private final boolean agent = false;
    private final List<String> tags = new ArrayList();
    private final Map<String, String> userFields = new HashMap();

    @Nullable
    public Long getId() {
        return this.id;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @Nullable
    public String getPhoto() {
        Attachment attachment = this.photo;
        if (attachment == null) {
            return null;
        }
        return attachment.getContentUrl();
    }

    @NonNull
    public List<String> getTags() {
        return a.c(this.tags);
    }

    @NonNull
    public Map<String, String> getUserFields() {
        return a.d(this.userFields);
    }

    public boolean isAgent() {
        return this.agent;
    }
}
