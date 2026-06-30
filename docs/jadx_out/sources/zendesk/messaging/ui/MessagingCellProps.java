package zendesk.messaging.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
class MessagingCellProps {
    private final int avatarVisibility;
    private final int cellSpacing;
    private final int labelVisibility;

    MessagingCellProps(int i7, int i8, int i9) {
        this.labelVisibility = i7;
        this.cellSpacing = i8;
        this.avatarVisibility = i9;
    }

    void apply(@NonNull View view) {
        apply(view, null, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MessagingCellProps messagingCellProps = (MessagingCellProps) obj;
        return this.labelVisibility == messagingCellProps.labelVisibility && this.cellSpacing == messagingCellProps.cellSpacing;
    }

    public int hashCode() {
        return (this.labelVisibility * 31) + this.cellSpacing;
    }

    void apply(@NonNull View view, @Nullable View view2) {
        apply(view, view2, null);
    }

    void apply(@NonNull View view, @Nullable View view2, @Nullable View view3) {
        if (view2 != null) {
            view2.setVisibility(this.labelVisibility);
        }
        if (view3 != null) {
            view3.setVisibility(this.avatarVisibility);
        }
        ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin = this.cellSpacing;
        view.requestLayout();
    }
}
