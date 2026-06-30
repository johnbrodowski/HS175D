package zendesk.support.request;

import e5.f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zendesk.support.Attachment;
import zendesk.support.User;

/* JADX INFO: loaded from: classes2.dex */
class StateRequestUser implements Serializable {
    private final String avatar;
    private final long id;
    private final boolean isAgent;
    private final String name;

    StateRequestUser(String str, String str2, boolean z7, long j7) {
        this.name = str;
        this.avatar = str2;
        this.isAgent = z7;
        this.id = j7;
    }

    static boolean containsAgent(List<StateRequestUser> list) {
        Iterator<StateRequestUser> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isAgent()) {
                return true;
            }
        }
        return false;
    }

    static List<StateRequestUser> convert(List<User> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (User user : list) {
            if (user.getId() != null) {
                Attachment photo = user.getPhoto();
                arrayList.add(new StateRequestUser(user.getName(), (photo == null || !f.b(photo.getContentUrl())) ? "" : photo.getContentUrl(), user.isAgent(), user.getId().longValue()));
            }
        }
        return arrayList;
    }

    String getAvatar() {
        return this.avatar;
    }

    long getId() {
        return this.id;
    }

    String getName() {
        return this.name;
    }

    boolean isAgent() {
        return this.isAgent;
    }
}
