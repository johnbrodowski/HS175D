package com.hy.syma.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.model.GalleryInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PreviewSeekBar extends View {
    private b A;
    private int B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f6388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f6389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f6390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bitmap f6391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f6393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f6394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Rect f6395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RectF f6396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList f6405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList f6406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList f6407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList f6408u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6409v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6410w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6411x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6412y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Handler f6413z;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                PreviewSeekBar.this.invalidate();
                PreviewSeekBar.this.f6413z.sendEmptyMessageDelayed(0, 100L);
                return;
            }
            if (i7 != 1) {
                return;
            }
            PreviewSeekBar.this.f6412y += 5.0f;
            if (PreviewSeekBar.this.f6412y >= ((Float) PreviewSeekBar.this.f6407t.get(PreviewSeekBar.this.B)).floatValue()) {
                PreviewSeekBar.this.f6412y = 0.0f;
                PreviewSeekBar.this.B++;
                if (PreviewSeekBar.this.B == PreviewSeekBar.this.f6407t.size()) {
                    PreviewSeekBar.this.B = 0;
                }
            }
            PreviewSeekBar previewSeekBar = PreviewSeekBar.this;
            previewSeekBar.l(previewSeekBar.B, PreviewSeekBar.this.f6412y);
            PreviewSeekBar.this.invalidate();
            PreviewSeekBar.this.f6413z.sendEmptyMessageDelayed(1, 500L);
        }
    }

    public interface b {
        void a(int i7, float f7);

        void b(int i7, float f7);
    }

    public PreviewSeekBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6392e = false;
        this.f6411x = 0.0f;
        this.f6412y = 0.0f;
        this.f6413z = new a();
        this.B = 0;
        i();
    }

    private void i() {
        Paint paint = new Paint(1);
        this.f6388a = paint;
        paint.setColor(getResources().getColor(R.color.preview_touch));
        Paint paint2 = this.f6388a;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f6388a.setAntiAlias(true);
        Paint paint3 = new Paint(1);
        this.f6389b = paint3;
        paint3.setColor(getResources().getColor(R.color.preview_no_pass));
        this.f6389b.setStyle(style);
        this.f6389b.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f6390c = paint4;
        paint4.setColor(getResources().getColor(R.color.preview_normal));
        this.f6390c.setAntiAlias(true);
        this.f6390c.setStyle(style);
        this.f6393f = BitmapFactory.decodeResource(getResources(), R$drawable.jindutiao_normal);
        this.f6394g = new Rect(0, 0, this.f6393f.getWidth(), this.f6393f.getHeight());
        this.f6391d = BitmapFactory.decodeResource(getResources(), R$drawable.jindutiao_touch);
        this.f6395h = new Rect(0, 0, this.f6391d.getWidth(), this.f6391d.getHeight());
        this.f6396i = new RectF();
    }

    private void setIndexByTouch(float f7) {
        for (int i7 = 0; i7 < this.f6406s.size(); i7++) {
            if (f7 > ((Float) this.f6405r.get(i7)).floatValue() && f7 < ((Float) this.f6406s.get(i7)).floatValue()) {
                this.B = i7;
                this.f6404q = f7;
                return;
            }
        }
    }

    public void g(int i7) {
        synchronized (this.f6407t) {
            this.f6407t.remove(i7);
            k();
        }
        invalidate();
    }

    public int getIndexCurrent() {
        return this.B;
    }

    public float h(float f7) {
        return ((f7 - ((Float) this.f6405r.get(this.B)).floatValue()) * ((Float) this.f6407t.get(this.B)).floatValue()) / ((Float) this.f6408u.get(this.B)).floatValue();
    }

    public boolean j() {
        return this.f6392e;
    }

    public void k() {
        float fFloatValue = 0.0f;
        for (int i7 = 0; i7 < this.f6407t.size(); i7++) {
            fFloatValue += ((Float) this.f6407t.get(i7)).floatValue();
        }
        this.f6411x = (this.f6397j - (this.f6401n * 2)) - ((this.f6407t.size() - 1) * this.f6403p);
        this.f6408u = (ArrayList) this.f6407t.clone();
        this.f6405r.clear();
        this.f6406s.clear();
        this.f6408u.clear();
        for (int i8 = 0; i8 < this.f6407t.size(); i8++) {
            if (i8 == 0) {
                int i9 = this.f6401n;
                this.f6404q = i9;
                this.f6405r.add(Float.valueOf(i9));
                this.f6406s.add(Float.valueOf(((((Float) this.f6407t.get(i8)).floatValue() * this.f6411x) / fFloatValue) + this.f6401n));
                this.f6408u.add(Float.valueOf((((Float) this.f6407t.get(i8)).floatValue() * this.f6411x) / fFloatValue));
            } else {
                this.f6405r.add(Float.valueOf(((Float) this.f6406s.get(i8 - 1)).floatValue() + this.f6403p));
                this.f6406s.add(Float.valueOf(((((Float) this.f6407t.get(i8)).floatValue() * this.f6411x) / fFloatValue) + ((Float) this.f6405r.get(i8)).floatValue()));
                this.f6408u.add(Float.valueOf(((Float) this.f6406s.get(i8)).floatValue() - ((Float) this.f6405r.get(i8)).floatValue()));
            }
            Log.i("onSizeChanged", "width:" + this.f6397j + " " + this.f6398k + " start:" + this.f6405r.get(i8) + " end:" + this.f6406s.get(i8));
        }
    }

    public void l(int i7, float f7) {
        this.B = i7;
        this.f6404q = ((Float) this.f6405r.get(i7)).floatValue() + ((f7 / ((Float) this.f6407t.get(i7)).floatValue()) * ((Float) this.f6408u.get(i7)).floatValue());
        Log.i("onSizeChanged", "setProgress:" + f7 + " progress:" + this.f6404q + " " + this.f6408u.get(i7));
        invalidate();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f6391d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f6391d.recycle();
            this.f6391d = null;
        }
        Bitmap bitmap2 = this.f6393f;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f6393f.recycle();
            this.f6393f = null;
        }
        this.f6413z.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        synchronized (this.f6407t) {
            for (int i7 = 0; i7 < this.f6405r.size(); i7++) {
                try {
                    RectF rectF = this.f6396i;
                    rectF.top = this.f6399l;
                    rectF.bottom = this.f6400m;
                    if (this.B == i7) {
                        rectF.left = ((Float) this.f6405r.get(i7)).floatValue();
                        RectF rectF2 = this.f6396i;
                        rectF2.right = this.f6404q;
                        canvas.drawRect(rectF2, this.f6388a);
                        RectF rectF3 = this.f6396i;
                        rectF3.left = this.f6404q;
                        rectF3.right = ((Float) this.f6406s.get(i7)).floatValue();
                        canvas.drawRect(this.f6396i, this.f6389b);
                        if (this.f6392e) {
                            RectF rectF4 = this.f6396i;
                            float f7 = this.f6404q;
                            int i8 = this.f6398k;
                            rectF4.left = f7 - (i8 / 2);
                            rectF4.right = f7 + (i8 / 2);
                            rectF4.top = 0.0f;
                            rectF4.bottom = i8;
                            canvas.drawBitmap(this.f6391d, this.f6395h, rectF4, this.f6388a);
                        } else {
                            RectF rectF5 = this.f6396i;
                            float f8 = this.f6404q;
                            int i9 = this.f6398k;
                            rectF5.left = f8 - (i9 / 6);
                            rectF5.right = f8 + (i9 / 6);
                            rectF5.top = i9 / 3;
                            rectF5.bottom = (i9 * 2) / 3;
                            canvas.drawBitmap(this.f6393f, this.f6394g, rectF5, this.f6388a);
                        }
                    } else {
                        rectF.left = ((Float) this.f6405r.get(i7)).floatValue();
                        this.f6396i.right = ((Float) this.f6406s.get(i7)).floatValue();
                        canvas.drawRect(this.f6396i, this.f6390c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6397j = getWidth();
        int height = getHeight();
        this.f6398k = height;
        this.f6399l = (height * 3) / 7;
        this.f6400m = (height * 4) / 7;
        int i11 = this.f6397j;
        this.f6401n = i11 / 20;
        this.f6402o = i11 - this.f6402o;
        this.f6403p = (int) getResources().getDimension(R.dimen.f3356x4);
        Log.i("onSizeChanged", "width:" + this.f6397j + " " + this.f6398k);
        k();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Log.i("onSizeChanged", "onTouchEvent :" + motionEvent.getAction() + " end:" + motionEvent.getX() + " " + motionEvent.getY());
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!this.f6413z.hasMessages(0)) {
                this.f6413z.sendEmptyMessage(0);
            }
            float x7 = motionEvent.getX();
            this.f6409v = x7;
            this.f6392e = true;
            setIndexByTouch(x7);
            b bVar = this.A;
            if (bVar != null) {
                bVar.a(this.B, h(this.f6404q));
            }
        } else if (action == 1) {
            this.f6392e = false;
            b bVar2 = this.A;
            if (bVar2 != null) {
                bVar2.b(this.B, h(this.f6404q));
            }
            this.f6413z.removeMessages(0);
        } else if (action == 2) {
            float x8 = motionEvent.getX();
            this.f6410w = x8;
            this.f6392e = true;
            setIndexByTouch(x8);
        }
        return true;
    }

    public void setDurationPlayer(List<GalleryInfo> list) {
        this.f6407t = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f6407t.add(Float.valueOf(list.get(i7).d()));
            Log.w("onSizeChanged", "setDurationPlayer:" + this.f6407t.get(i7));
        }
        this.f6405r = new ArrayList();
        this.f6406s = new ArrayList();
    }

    public void setPreviewSeekBarListener(b bVar) {
        this.A = bVar;
    }

    public PreviewSeekBar(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6392e = false;
        this.f6411x = 0.0f;
        this.f6412y = 0.0f;
        this.f6413z = new a();
        this.B = 0;
        i();
    }
}
