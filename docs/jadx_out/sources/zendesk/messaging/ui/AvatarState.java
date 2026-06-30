package zendesk.messaging.ui;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class AvatarState {
    private final String avatarLetter;
    private final Integer avatarRes;
    private final String avatarUrl;
    private final Object uniqueIdentifier;

    public AvatarState(@NonNull Object obj, @Nullable String str, @Nullable String str2, @Nullable @DrawableRes Integer num) {
        this.uniqueIdentifier = obj;
        this.avatarLetter = str;
        this.avatarUrl = str2;
        this.avatarRes = num;
    }

    String getAvatarLetter() {
        return this.avatarLetter;
    }

    Integer getAvatarRes() {
        return this.avatarRes;
    }

    String getAvatarUrl() {
        return this.avatarUrl;
    }

    Object getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }
}
