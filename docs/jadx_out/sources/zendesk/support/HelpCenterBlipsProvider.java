package zendesk.support;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface HelpCenterBlipsProvider {
    void articleView(@NonNull Article article);

    void articleVote(Long l7, int i7);

    void helpCenterSearch(@NonNull String str);
}
