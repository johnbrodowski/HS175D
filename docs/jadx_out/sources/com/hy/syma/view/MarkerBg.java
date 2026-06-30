package com.hy.syma.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.hy.syma.R$drawable;

/* JADX INFO: loaded from: classes.dex */
public class MarkerBg extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f6370a;

    public MarkerBg(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        setBackgroundResource(R$drawable.dianbg);
        TextView textView = new TextView(context);
        this.f6370a = textView;
        addView(textView);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f6370a.getLayoutParams();
        layoutParams.gravity = 49;
        this.f6370a.setLayoutParams(layoutParams);
        this.f6370a.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f6370a.setTextSize(10.0f);
    }

    public void setText(String str) {
        TextView textView = this.f6370a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public MarkerBg(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public MarkerBg(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a(context);
    }
}
