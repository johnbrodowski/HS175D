package zendesk.core;

import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class ActionDescription {
    private final int icon;
    private final String localizedAccessibilityLabel;
    private final String localizedLabel;

    public ActionDescription(@Nullable String str, @Nullable String str2, @DrawableRes int i7) {
        this.localizedLabel = str;
        this.localizedAccessibilityLabel = str2;
        this.icon = i7;
    }

    @DrawableRes
    public int getIcon() {
        return this.icon;
    }

    @Nullable
    public String getLocalizedAccessibilityLabel() {
        return this.localizedAccessibilityLabel;
    }

    @Nullable
    public String getLocalizedLabel() {
        return this.localizedLabel;
    }
}
