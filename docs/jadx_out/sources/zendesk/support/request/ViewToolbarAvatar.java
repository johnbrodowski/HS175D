package zendesk.support.request;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import androidx.core.view.GravityCompat;
import com.squareup.picasso.q;
import com.zendesk.sdk.R$attr;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$dimen;
import com.zendesk.sdk.R$id;
import e5.a;
import e5.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import zendesk.support.UiUtils;
import zendesk.support.ZendeskAvatarView;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class ViewToolbarAvatar extends FrameLayout {
    private static final int[] IMAGE_VIEW_IDS = {R$id.zs_request_toolbar_avatar_1, R$id.zs_request_toolbar_avatar_2, R$id.zs_request_toolbar_avatar_3, R$id.zs_request_toolbar_avatar_4, R$id.zs_request_toolbar_avatar_5};
    static final int MAX_IMAGES = 5;
    private final List<ZendeskAvatarView> avatarViews;
    private int imageRadius;
    private int strokeColor;
    private int strokeWidth;
    private List<Pair<String, String>> userInfo;

    public ViewToolbarAvatar(Context context) {
        this(context, null);
    }

    private void bindData(q qVar) {
        for (int i7 = 0; i7 < this.avatarViews.size(); i7++) {
            ZendeskAvatarView zendeskAvatarView = this.avatarViews.get(i7);
            if (i7 < this.userInfo.size()) {
                Pair<String, String> pair = this.userInfo.get(i7);
                if (f.b(pair.first)) {
                    zendeskAvatarView.showUserWithAvatarImage(qVar, pair.first, pair.second, this.imageRadius);
                } else {
                    zendeskAvatarView.showUserWithName(pair.second);
                }
                zendeskAvatarView.setVisibility(0);
            } else {
                zendeskAvatarView.setVisibility(8);
            }
        }
    }

    private ZendeskAvatarView createAndAddView(int i7) {
        ZendeskAvatarView zendeskAvatarView = new ZendeskAvatarView(getContext());
        zendeskAvatarView.setId(IMAGE_VIEW_IDS[i7]);
        zendeskAvatarView.setStroke(this.strokeColor, this.strokeWidth);
        int i8 = this.imageRadius * 2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i8, i8);
        layoutParams.gravity = GravityCompat.END;
        layoutParams.setMarginEnd(i7 * 2 * (i8 / 3));
        addView(zendeskAvatarView, layoutParams);
        return zendeskAvatarView;
    }

    void setImageUrls(q qVar, List<Pair<String, String>> list) {
        if (list.size() > 5) {
            this.userInfo = list.subList(0, 5);
        } else {
            this.userInfo = a.c(list);
        }
        Collections.reverse(this.userInfo);
        bindData(qVar);
    }

    public ViewToolbarAvatar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewToolbarAvatar(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.avatarViews = new ArrayList(5);
        this.userInfo = new ArrayList(5);
        this.imageRadius = context.getResources().getDimensionPixelOffset(R$dimen.zs_request_toolbar_avatar_radius);
        this.strokeWidth = context.getResources().getDimensionPixelOffset(R$dimen.zs_request_toolbar_avatar_stroke_width);
        this.strokeColor = UiUtils.themeAttributeToColor(R$attr.colorPrimary, getContext(), R$color.zs_request_fallback_color_primary);
        for (int i8 = 0; i8 < 5; i8++) {
            ZendeskAvatarView zendeskAvatarViewCreateAndAddView = createAndAddView(i8);
            zendeskAvatarViewCreateAndAddView.setVisibility(8);
            this.avatarViews.add(zendeskAvatarViewCreateAndAddView);
        }
    }
}
