package zendesk.belvedere;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class SelectableView extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f13397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f13398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f13399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f13400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f13401e;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SelectableView.this.g(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SelectableView.this.c(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    interface c {
        boolean a(boolean z7);
    }

    public SelectableView(@NonNull Context context) {
        super(context);
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(float f7) {
        getChild().setAlpha(f7);
    }

    private void d(boolean z7) {
        if (!z7) {
            this.f13399c.setVisibility(8);
            return;
        }
        this.f13399c.setVisibility(0);
        this.f13399c.bringToFront();
        ViewCompat.setElevation(this.f13399c, ViewCompat.getElevation(this.f13398b) + 1.0f);
    }

    private ImageView e(int i7) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        ImageView imageView = new ImageView(getContext());
        imageView.setId(zendesk.belvedere.ui.R$id.belvedere_selectable_view_checkbox);
        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), zendesk.belvedere.ui.R$drawable.belvedere_ic_check_circle));
        ViewCompat.setBackground(imageView, ContextCompat.getDrawable(getContext(), zendesk.belvedere.ui.R$drawable.belvedere_ic_check_bg));
        imageView.setLayoutParams(layoutParams);
        imageView.setVisibility(8);
        v.b(imageView, i7);
        return imageView;
    }

    private void f() {
        setClickable(true);
        setFocusable(true);
        setOnClickListener(this);
        ImageView imageViewE = e(v.a(getContext(), zendesk.belvedere.ui.R$attr.colorPrimary));
        this.f13399c = imageViewE;
        addView(imageViewE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(float f7) {
        getChild().setScaleX(f7);
        getChild().setScaleY(f7);
    }

    private View getChild() {
        View view = this.f13398b;
        if (view != null) {
            return view;
        }
        if (getChildCount() != 2) {
            throw new RuntimeException("More then one child added to SelectableView");
        }
        int i7 = 0;
        while (true) {
            if (i7 >= getChildCount()) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getId() != zendesk.belvedere.ui.R$id.belvedere_selectable_view_checkbox) {
                this.f13398b = childAt;
                break;
            }
            i7++;
        }
        return this.f13398b;
    }

    private void setContentDesc(boolean z7) {
        if (z7) {
            setContentDescription(this.f13400d);
        } else {
            setContentDescription(this.f13401e);
        }
    }

    public void h(String str, String str2) {
        this.f13400d = str;
        this.f13401e = str2;
        setContentDesc(isSelected());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ValueAnimator valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2;
        boolean z7 = !isSelected();
        c cVar = this.f13397a;
        if (cVar != null ? cVar.a(z7) : true) {
            setSelected(z7);
            if (z7) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.9f);
                valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.8f);
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
                valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
            }
            valueAnimatorOfFloat.addUpdateListener(new a());
            valueAnimatorOfFloat2.addUpdateListener(new b());
            valueAnimatorOfFloat2.setDuration(75L);
            valueAnimatorOfFloat.setDuration(75L);
            valueAnimatorOfFloat.start();
            valueAnimatorOfFloat2.start();
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z7) {
        super.setSelected(z7);
        if (z7) {
            g(0.9f);
            c(0.8f);
            d(true);
            setContentDesc(true);
            return;
        }
        g(1.0f);
        c(1.0f);
        d(false);
        setContentDesc(false);
    }

    public void setSelectionListener(c cVar) {
        this.f13397a = cVar;
    }

    public SelectableView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        f();
    }

    public SelectableView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        f();
    }
}
