package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class User implements Serializable {
    private boolean agent;
    private Long id;
    private String name;
    private Long organizationId;
    private Attachment photo;
    private List<String> tags;
    private Map<String, String> userFields;

    public User(Long l7, String str, Attachment attachment, boolean z7, Long l8, List<String> list, Map<String, String> map) {
        this.id = l7;
        this.name = str;
        this.photo = attachment;
        this.agent = z7;
        this.organizationId = l8;
        this.tags = list;
        this.userFields = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        User user = (User) obj;
        if (this.agent != user.agent) {
            return false;
        }
        Long l7 = this.id;
        if (l7 == null ? user.id != null : !l7.equals(user.id)) {
            return false;
        }
        Attachment attachment = this.photo;
        if (attachment == null ? user.photo != null : !attachment.equals(user.photo)) {
            return false;
        }
        Long l8 = this.organizationId;
        if (l8 == null ? user.organizationId != null : !l8.equals(user.organizationId)) {
            return false;
        }
        List<String> list = this.tags;
        if (list == null ? user.tags != null : !list.equals(user.tags)) {
            return false;
        }
        Map<String, String> map = this.userFields;
        Map<String, String> map2 = user.userFields;
        return map != null ? map.equals(map2) : map2 == null;
    }

    @Nullable
    public Long getId() {
        return this.id;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @Nullable
    public Long getOrganizationId() {
        return this.organizationId;
    }

    @Nullable
    public Attachment getPhoto() {
        return this.photo;
    }

    @NonNull
    public List<String> getTags() {
        return a.c(this.tags);
    }

    @NonNull
    public Map<String, String> getUserFields() {
        return a.d(this.userFields);
    }

    public int hashCode() {
        Long l7 = this.id;
        int iHashCode = (l7 != null ? l7.hashCode() : 0) * 31;
        Attachment attachment = this.photo;
        int iHashCode2 = (((iHashCode + (attachment != null ? attachment.hashCode() : 0)) * 31) + (this.agent ? 1 : 0)) * 31;
        Long l8 = this.organizationId;
        int iHashCode3 = (iHashCode2 + (l8 != null ? l8.hashCode() : 0)) * 31;
        List<String> list = this.tags;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        Map<String, String> map = this.userFields;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public boolean isAgent() {
        return this.agent;
    }

    public User() {
        this.id = -1L;
        this.name = "";
        this.photo = null;
        this.agent = false;
        this.organizationId = -1L;
        this.tags = new ArrayList();
        this.userFields = new HashMap();
    }
}
