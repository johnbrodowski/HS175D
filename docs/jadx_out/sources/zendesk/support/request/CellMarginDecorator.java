package zendesk.support.request;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import com.zendesk.sdk.R$dimen;

/* JADX INFO: loaded from: classes2.dex */
class CellMarginDecorator extends RecyclerView.ItemDecoration {
    public static final int CELL = 1;
    public static final int CELL_LAST = 16;
    public static final int CELL_START_BLOCK = 2;
    public static final int CELL_WITH_LABEL = 8;
    private final ComponentRequestAdapter dataSource;
    private final int groupVerticalMargin;
    private final int verticalMargin;

    CellMarginDecorator(ComponentRequestAdapter componentRequestAdapter, Context context) {
        this.dataSource = componentRequestAdapter;
        this.verticalMargin = context.getResources().getDimensionPixelOffset(R$dimen.zs_request_message_margin_vertical);
        this.groupVerticalMargin = context.getResources().getDimensionPixelOffset(R$dimen.zs_request_message_group_margin_vertical);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getItemOffsets(android.graphics.Rect r8, android.view.View r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.State r11) {
        /*
            r7 = this;
            int r9 = r10.getChildAdapterPosition(r9)
            r10 = -1
            if (r9 != r10) goto L8
            return
        L8:
            zendesk.support.request.ComponentRequestAdapter r10 = r7.dataSource
            zendesk.support.request.CellType$Base r9 = r10.getMessageForPos(r9)
            int r10 = r9.getPositionType()
            android.graphics.Rect r9 = r9.getInsets()
            r11 = r10 & 2
            r0 = 2
            r1 = 0
            r2 = 1
            if (r11 != r0) goto L1f
            r11 = r2
            goto L20
        L1f:
            r11 = r1
        L20:
            r0 = r10 & 8
            r3 = 8
            if (r0 != r3) goto L28
            r0 = r2
            goto L29
        L28:
            r0 = r1
        L29:
            r3 = r10 & 16
            r4 = 16
            if (r3 != r4) goto L31
            r3 = r2
            goto L32
        L31:
            r3 = r1
        L32:
            r4 = r10 & 1
            if (r4 != r2) goto L37
            r1 = r2
        L37:
            int r2 = r9.left
            int r2 = -r2
            int r4 = r9.top
            int r4 = -r4
            int r5 = r9.right
            int r5 = -r5
            int r6 = r9.bottom
            int r6 = -r6
            if (r11 == 0) goto L4c
            if (r0 == 0) goto L4c
            int r10 = r7.groupVerticalMargin
        L49:
            int r4 = r4 + r10
        L4a:
            int r6 = r6 + r10
            goto L70
        L4c:
            if (r11 == 0) goto L54
            int r10 = r7.groupVerticalMargin
            int r4 = r4 + r10
            int r10 = r7.verticalMargin
            goto L4a
        L54:
            if (r0 == 0) goto L5c
            int r10 = r7.verticalMargin
            int r4 = r4 + r10
            int r10 = r7.groupVerticalMargin
            goto L4a
        L5c:
            if (r1 == 0) goto L61
            int r10 = r7.verticalMargin
            goto L49
        L61:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r11 = "RequestActivity"
            java.lang.String r0 = "Unknown position type: %s"
            c5.a.b(r11, r0, r10)
        L70:
            if (r3 == 0) goto L75
            int r9 = r9.bottom
            int r6 = -r9
        L75:
            r8.set(r2, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zendesk.support.request.CellMarginDecorator.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @VisibleForTesting
    CellMarginDecorator(ComponentRequestAdapter componentRequestAdapter, int i7, int i8) {
        this.dataSource = componentRequestAdapter;
        this.verticalMargin = i7;
        this.groupVerticalMargin = i8;
    }
}
