package zendesk.support;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EndUserComment {

    @SerializedName("uploads")
    private List<String> attachments;
    private String value;

    @NonNull
    public List<String> getAttachments() {
        return a.c(this.attachments);
    }

    public void setAttachments(List<String> list) {
        this.attachments = list;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
