package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.gms.base.R$color;
import com.google.android.gms.base.R$drawable;
import com.google.android.gms.base.R$string;

/* JADX INFO: loaded from: classes.dex */
public final class SignInButtonImpl extends Button {
    public SignInButtonImpl(Context context) {
        this(context, null);
    }

    private static int b(int i7, int i8, int i9, int i10) {
        if (i7 == 0) {
            return i8;
        }
        if (i7 == 1) {
            return i9;
        }
        if (i7 == 2) {
            return i10;
        }
        StringBuilder sb = new StringBuilder(33);
        sb.append("Unknown color scheme: ");
        sb.append(i7);
        throw new IllegalStateException(sb.toString());
    }

    public final void a(Resources resources, int i7, int i8) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i9 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i9);
        setMinWidth(i9);
        int i10 = R$drawable.common_google_signin_btn_icon_dark;
        int i11 = R$drawable.common_google_signin_btn_icon_light;
        int iB = b(i8, i10, i11, i11);
        int i12 = R$drawable.common_google_signin_btn_text_dark;
        int i13 = R$drawable.common_google_signin_btn_text_light;
        int iB2 = b(i8, i12, i13, i13);
        if (i7 == 0 || i7 == 1) {
            iB = iB2;
        } else if (i7 != 2) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Unknown button size: ");
            sb.append(i7);
            throw new IllegalStateException(sb.toString());
        }
        Drawable drawableWrap = DrawableCompat.wrap(resources.getDrawable(iB));
        DrawableCompat.setTintList(drawableWrap, resources.getColorStateList(R$color.common_google_signin_btn_tint));
        DrawableCompat.setTintMode(drawableWrap, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawableWrap);
        int i14 = R$color.common_google_signin_btn_text_dark;
        int i15 = R$color.common_google_signin_btn_text_light;
        setTextColor((ColorStateList) u1.g.j(resources.getColorStateList(b(i8, i14, i15, i15))));
        if (i7 == 0) {
            setText(resources.getString(R$string.common_signin_button_text));
        } else if (i7 == 1) {
            setText(resources.getString(R$string.common_signin_button_text_long));
        } else {
            if (i7 != 2) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown button size: ");
                sb2.append(i7);
                throw new IllegalStateException(sb2.toString());
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (x1.f.a(getContext())) {
            setGravity(19);
        }
    }

    public SignInButtonImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
    }
}
