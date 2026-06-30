package zendesk.messaging.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import c5.a;
import zendesk.commonui.d;
import zendesk.messaging.R$attr;
import zendesk.messaging.R$color;
import zendesk.messaging.R$dimen;
import zendesk.messaging.R$drawable;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ResponseOptionView extends AppCompatTextView {
    public ResponseOptionView(Context context) {
        super(context);
        init();
    }

    private void init() {
        setBackgroundDrawable(ContextCompat.getDrawable(getContext(), R$drawable.zui_background_response_option));
        int iC = d.c(R$attr.colorPrimary, getContext(), R$color.zui_color_primary);
        setTextColor(iC);
        Drawable drawableMutate = getBackground().mutate();
        if (!(drawableMutate instanceof GradientDrawable)) {
            a.k("ResponseOptionView", "Unable to set stroke on background as background is not of type GradientDrawable", new Object[0]);
        } else {
            ((GradientDrawable) drawableMutate).setStroke((int) getResources().getDimension(R$dimen.zui_cell_response_option_stroke_width), iC);
        }
    }

    public ResponseOptionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ResponseOptionView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
