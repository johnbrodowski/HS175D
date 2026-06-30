package cn.droidlover.xrichtext;

import android.content.Context;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class XRichText extends TextView implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Pattern f533d = Pattern.compile("\\<img(.*?)\\>");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Pattern f534e = Pattern.compile("width=\"(.*?)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Pattern f535f = Pattern.compile("height=\"(.*?)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Pattern f536g = Pattern.compile("src=\"(.*?)\"");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f539c;

    public static class LinkSpan extends URLSpan {
        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) {
            super.onClick(view);
        }
    }

    public XRichText(Context context) {
        super(context);
        this.f537a = new HashMap();
        this.f539c = true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.f539c) {
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            this.f538b = width;
            if (width > 0) {
                this.f539c = false;
            }
        }
    }

    public XRichText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f537a = new HashMap();
        this.f539c = true;
    }

    public XRichText(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f537a = new HashMap();
        this.f539c = true;
    }
}
