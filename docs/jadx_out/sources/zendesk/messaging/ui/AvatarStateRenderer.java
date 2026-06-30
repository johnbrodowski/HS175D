package zendesk.messaging.ui;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.squareup.picasso.q;
import e5.f;
import zendesk.messaging.R$drawable;

/* JADX INFO: loaded from: classes2.dex */
class AvatarStateRenderer {

    @DrawableRes
    private static final int DEFAULT_AVATAR_DRAWABLE = R$drawable.zui_ic_default_avatar_16;
    private final q picasso;

    public AvatarStateRenderer(@NonNull q qVar) {
        this.picasso = qVar;
    }

    void render(@NonNull AvatarState avatarState, @NonNull AvatarView avatarView) {
        if (f.b(avatarState.getAvatarUrl())) {
            avatarView.showImage(this.picasso, avatarState.getAvatarUrl());
            return;
        }
        if (avatarState.getAvatarRes() != null) {
            avatarView.showDrawable(avatarState.getAvatarRes().intValue());
        } else if (f.b(avatarState.getAvatarLetter()) && avatarState.getAvatarLetter().matches("[a-zA-Z]")) {
            avatarView.showLetter(avatarState.getAvatarLetter(), avatarState.getUniqueIdentifier());
        } else {
            avatarView.showDefault(DEFAULT_AVATAR_DRAWABLE, avatarState.getUniqueIdentifier());
        }
    }
}
