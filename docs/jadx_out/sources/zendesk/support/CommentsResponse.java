package zendesk.support;

import androidx.annotation.NonNull;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CommentsResponse extends ResponseWrapper {
    private List<CommentResponse> comments;
    private List<Object> organizations;
    private List<User> users;

    @NonNull
    public List<CommentResponse> getComments() {
        return a.c(this.comments);
    }

    @NonNull
    public List<Object> getOrganizations() {
        return a.c(this.organizations);
    }

    @NonNull
    public List<User> getUsers() {
        return a.c(this.users);
    }
}
