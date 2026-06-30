package zendesk.belvedere;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pair;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class FloatingActionMenu extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FloatingActionButton f13354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutInflater f13355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f13356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f13357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f13361h;

    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Pair f13362a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Pair pair) {
            super(null);
            this.f13362a = pair;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            FloatingActionMenu.this.d((View) this.f13362a.first, 4);
        }
    }

    class b extends c {
        b() {
            super(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Iterator it = FloatingActionMenu.this.f13356c.iterator();
            while (it.hasNext()) {
                FloatingActionMenu.this.d((View) ((Pair) it.next()).first, 8);
            }
        }
    }

    private static abstract class c implements Animation.AnimationListener {
        private c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public FloatingActionMenu(@NonNull Context context) {
        super(context);
        this.f13356c = new ArrayList();
        this.f13359f = true;
        this.f13361h = new b();
        h(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view, int i7) {
        if (view != null) {
            view.setVisibility(i7);
        }
    }

    private Drawable e(int i7, int i8) {
        Context context = getContext();
        Drawable drawableWrap = DrawableCompat.wrap(ContextCompat.getDrawable(context, i7));
        DrawableCompat.setTint(drawableWrap, ContextCompat.getColor(context, i8));
        return drawableWrap;
    }

    private void f() {
        i(false);
        k(false);
        this.f13354a.setContentDescription(getResources().getString(zendesk.belvedere.ui.R$string.belvedere_fam_desc_collapse_fam));
    }

    private void h(Context context) {
        View.inflate(context, zendesk.belvedere.ui.R$layout.belvedere_floating_action_menu, this);
        if (isInEditMode()) {
            return;
        }
        setOrientation(1);
        setOnClickListener(this);
        FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(zendesk.belvedere.ui.R$id.floating_action_menu_fab);
        this.f13354a = floatingActionButton;
        floatingActionButton.setOnClickListener(this);
        this.f13355b = LayoutInflater.from(context);
        this.f13360g = getResources().getInteger(zendesk.belvedere.ui.R$integer.belvedere_fam_animation_delay_subsequent_item);
        l();
    }

    private void i(boolean z7) {
        if (z7) {
            this.f13354a.setImageResource(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_close);
        } else {
            this.f13354a.setImageResource(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_add_file);
        }
    }

    private void j() {
        i(true);
        k(true);
        this.f13354a.setContentDescription(getResources().getString(zendesk.belvedere.ui.R$string.belvedere_fam_desc_expand_fam));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k(boolean z7) {
        if (this.f13356c.isEmpty()) {
            l();
            return;
        }
        long j7 = 0;
        if (z7) {
            for (Pair pair : this.f13356c) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), zendesk.belvedere.ui.R$anim.belvedere_show_menu_item);
                animationLoadAnimation.setRepeatMode(2);
                animationLoadAnimation.setStartOffset(j7);
                F f7 = pair.first;
                if (f7 != 0) {
                    d((View) f7, 0);
                    ((FloatingActionButton) pair.first).startAnimation(animationLoadAnimation);
                }
                j7 += (long) this.f13360g;
            }
            return;
        }
        int size = this.f13356c.size() - 1;
        Animation animation = null;
        while (size >= 0) {
            Pair pair2 = (Pair) this.f13356c.get(size);
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), zendesk.belvedere.ui.R$anim.belvedere_hide_menu_item);
            animationLoadAnimation2.setRepeatMode(2);
            animationLoadAnimation2.setStartOffset(j7);
            animationLoadAnimation2.setAnimationListener(new a(pair2));
            F f8 = pair2.first;
            if (f8 != 0) {
                ((FloatingActionButton) f8).startAnimation(animationLoadAnimation2);
            }
            j7 += (long) this.f13360g;
            size--;
            animation = animationLoadAnimation2;
        }
        if (animation != null) {
            animation.setAnimationListener(this.f13361h);
        }
    }

    private void m() {
        boolean z7 = !this.f13358e;
        this.f13358e = z7;
        if (z7) {
            j();
        } else {
            f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(int i7, int i8, int i9, View.OnClickListener onClickListener) {
        FloatingActionButton floatingActionButton = (FloatingActionButton) this.f13355b.inflate(zendesk.belvedere.ui.R$layout.belvedere_floating_action_menu_item, (ViewGroup) this, false);
        floatingActionButton.setOnClickListener(onClickListener);
        floatingActionButton.setImageDrawable(e(i7, zendesk.belvedere.ui.R$color.belvedere_floating_action_menu_item_icon_color));
        floatingActionButton.setId(i8);
        floatingActionButton.setContentDescription(getResources().getString(i9));
        this.f13356c.add(Pair.create(floatingActionButton, onClickListener));
        if (this.f13356c.size() == 1) {
            this.f13354a.setImageDrawable(e(i7, zendesk.belvedere.ui.R$color.belvedere_floating_action_menu_icon_color));
            this.f13354a.setContentDescription(getResources().getString(i9));
        } else if (this.f13356c.size() == 2) {
            addView((View) ((Pair) this.f13356c.get(0)).first, 0);
            addView(floatingActionButton, 0);
            this.f13354a.setImageDrawable(e(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_add_file, zendesk.belvedere.ui.R$color.belvedere_floating_action_menu_icon_color));
            this.f13354a.setContentDescription(getResources().getString(zendesk.belvedere.ui.R$string.belvedere_fam_desc_expand_fam));
        } else {
            addView(floatingActionButton, 0);
        }
        if (this.f13356c.isEmpty()) {
            return;
        }
        g();
    }

    public void g() {
        if (this.f13356c.isEmpty()) {
            return;
        }
        if (this.f13359f) {
            this.f13354a.setImageResource(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_add_file);
        }
        this.f13359f = false;
    }

    public void l() {
        this.f13359f = true;
        if (this.f13358e) {
            f();
        }
        this.f13354a.setImageResource(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_send);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        if (this.f13359f && (onClickListener = this.f13357d) != null) {
            onClickListener.onClick(this);
            return;
        }
        if (this.f13356c.isEmpty()) {
            return;
        }
        if (this.f13356c.size() != 1) {
            m();
        } else {
            Pair pair = (Pair) this.f13356c.get(0);
            ((View.OnClickListener) pair.second).onClick((View) pair.first);
        }
    }

    public void setOnSendClickListener(View.OnClickListener onClickListener) {
        this.f13357d = onClickListener;
    }

    public FloatingActionMenu(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13356c = new ArrayList();
        this.f13359f = true;
        this.f13361h = new b();
        h(context);
    }

    public FloatingActionMenu(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.f13356c = new ArrayList();
        this.f13359f = true;
        this.f13361h = new b();
        h(context);
    }
}
