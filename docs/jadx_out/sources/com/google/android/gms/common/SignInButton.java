package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.base.R$styleable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.SignInButtonImpl;
import z1.f;

/* JADX INFO: loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f1011d;

    public SignInButton(Context context) {
        this(context, null);
    }

    public final void a(int i7, int i8) {
        this.f1008a = i7;
        this.f1009b = i8;
        Context context = getContext();
        View view = this.f1010c;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f1010c = u1.h.c(context, this.f1008a, this.f1009b);
        } catch (f.a unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i9 = this.f1008a;
            int i10 = this.f1009b;
            SignInButtonImpl signInButtonImpl = new SignInButtonImpl(context);
            signInButtonImpl.a(context.getResources(), i9, i10);
            this.f1010c = signInButtonImpl;
        }
        addView(this.f1010c);
        this.f1010c.setEnabled(isEnabled());
        this.f1010c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.f1011d;
        if (onClickListener == null || view != this.f1010c) {
            return;
        }
        onClickListener.onClick(this);
    }

    public final void setColorScheme(int i7) {
        a(this.f1008a, i7);
    }

    @Override // android.view.View
    public final void setEnabled(boolean z7) {
        super.setEnabled(z7);
        this.f1010c.setEnabled(z7);
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f1011d = onClickListener;
        View view = this.f1010c;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public final void setScopes(Scope[] scopeArr) {
        a(this.f1008a, this.f1009b);
    }

    public final void setSize(int i7) {
        a(i7, this.f1009b);
    }

    public SignInButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SignInButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1011d = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.SignInButton, 0, 0);
        try {
            this.f1008a = typedArrayObtainStyledAttributes.getInt(R$styleable.SignInButton_buttonSize, 0);
            this.f1009b = typedArrayObtainStyledAttributes.getInt(R$styleable.SignInButton_colorScheme, 2);
            typedArrayObtainStyledAttributes.recycle();
            a(this.f1008a, this.f1009b);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
