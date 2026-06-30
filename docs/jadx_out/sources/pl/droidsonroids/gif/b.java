package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.widget.MediaController;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Animatable, MediaController.MediaPlayerControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ScheduledThreadPoolExecutor f10139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f10140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f10141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f10142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Paint f10143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Bitmap f10144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final GifInfoHandle f10145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final ConcurrentLinkedQueue f10146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ColorStateList f10147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PorterDuffColorFilter f10148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f10149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f10150l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final g f10151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final j f10152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f10153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ScheduledFuture f10154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10155q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10156r;

    class a extends k {
        a(b bVar) {
            super(bVar);
        }

        @Override // pl.droidsonroids.gif.k
        public void a() {
            if (b.this.f10145g.t()) {
                b.this.start();
            }
        }
    }

    /* JADX INFO: renamed from: pl.droidsonroids.gif.b$b, reason: collision with other inner class name */
    class C0102b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f10158b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0102b(b bVar, int i7) {
            super(bVar);
            this.f10158b = i7;
        }

        @Override // pl.droidsonroids.gif.k
        public void a() {
            b bVar = b.this;
            bVar.f10145g.x(this.f10158b, bVar.f10144f);
            this.f10196a.f10151m.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public b(Resources resources, int i7) {
        this(resources.openRawResourceFd(i7));
        float fB = e.b(resources, i7);
        this.f10156r = (int) (this.f10145g.f() * fB);
        this.f10155q = (int) (this.f10145g.l() * fB);
    }

    private void a() {
        ScheduledFuture scheduledFuture = this.f10154p;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f10151m.removeMessages(-1);
    }

    private void g() {
        if (this.f10150l && this.f10140b) {
            long j7 = this.f10141c;
            if (j7 != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j7 - SystemClock.uptimeMillis());
                this.f10141c = Long.MIN_VALUE;
                this.f10139a.remove(this.f10152n);
                this.f10154p = this.f10139a.schedule(this.f10152n, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    private void i() {
        this.f10140b = false;
        this.f10151m.removeMessages(-1);
        this.f10145g.r();
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public int b() {
        return this.f10145g.b();
    }

    public int c() {
        int iC = this.f10145g.c();
        return (iC == 0 || iC < this.f10145g.g()) ? iC : iC - 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return d() > 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return d() > 1;
    }

    public int d() {
        return this.f10145g.j();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z7;
        if (this.f10148j == null || this.f10143e.getColorFilter() != null) {
            z7 = false;
        } else {
            this.f10143e.setColorFilter(this.f10148j);
            z7 = true;
        }
        canvas.drawBitmap(this.f10144f, this.f10153o, this.f10142d, this.f10143e);
        if (z7) {
            this.f10143e.setColorFilter(null);
        }
    }

    public boolean e() {
        return this.f10145g.n();
    }

    public void f() {
        this.f10139a.execute(new a(this));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10143e.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f10143e.getColorFilter();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.f10145g.d();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.f10145g.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10156r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10155q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.f10145g.m() || this.f10143e.getAlpha() < 255) ? -2 : -1;
    }

    public void h(int i7) {
        this.f10145g.y(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        g();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.f10140b;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f10140b;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        return super.isStateful() || ((colorStateList = this.f10147i) != null && colorStateList.isStateful());
    }

    void j(long j7) {
        if (this.f10150l) {
            this.f10141c = 0L;
            this.f10151m.sendEmptyMessageAtTime(-1, 0L);
        } else {
            a();
            this.f10154p = this.f10139a.schedule(this.f10152n, Math.max(j7, 0L), TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f10142d.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f10147i;
        if (colorStateList == null || (mode = this.f10149k) == null) {
            return false;
        }
        this.f10148j = k(colorStateList, mode);
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.f10139a.execute(new C0102b(this, i7));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f10143e.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10143e.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z7) {
        this.f10143e.setDither(z7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z7) {
        this.f10143e.setFilterBitmap(z7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f10147i = colorStateList;
        this.f10148j = k(colorStateList, this.f10149k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f10149k = mode;
        this.f10148j = k(this.f10147i, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        boolean visible = super.setVisible(z7, z8);
        if (!this.f10150l) {
            if (z7) {
                if (z8) {
                    f();
                }
                if (visible) {
                    start();
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        synchronized (this) {
            try {
                if (this.f10140b) {
                    return;
                }
                this.f10140b = true;
                j(this.f10145g.u());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            try {
                if (this.f10140b) {
                    this.f10140b = false;
                    a();
                    this.f10145g.w();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.f10145g.l()), Integer.valueOf(this.f10145g.f()), Integer.valueOf(this.f10145g.j()), Integer.valueOf(this.f10145g.h()));
    }

    public b(AssetFileDescriptor assetFileDescriptor) {
        this(new GifInfoHandle(assetFileDescriptor), null, null, true);
    }

    public b(ContentResolver contentResolver, Uri uri) {
        this(GifInfoHandle.p(contentResolver, uri), null, null, true);
    }

    b(GifInfoHandle gifInfoHandle, b bVar, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z7) {
        this.f10140b = true;
        this.f10141c = Long.MIN_VALUE;
        this.f10142d = new Rect();
        this.f10143e = new Paint(6);
        this.f10146h = new ConcurrentLinkedQueue();
        j jVar = new j(this);
        this.f10152n = jVar;
        this.f10150l = z7;
        this.f10139a = scheduledThreadPoolExecutor == null ? d.a() : scheduledThreadPoolExecutor;
        this.f10145g = gifInfoHandle;
        Bitmap bitmap = null;
        if (bVar != null) {
            synchronized (bVar.f10145g) {
                try {
                    if (!bVar.f10145g.n() && bVar.f10145g.f() >= gifInfoHandle.f() && bVar.f10145g.l() >= gifInfoHandle.l()) {
                        bVar.i();
                        bitmap = bVar.f10144f;
                        bitmap.eraseColor(0);
                    }
                } finally {
                }
            }
        }
        if (bitmap == null) {
            this.f10144f = Bitmap.createBitmap(gifInfoHandle.l(), gifInfoHandle.f(), Bitmap.Config.ARGB_8888);
        } else {
            this.f10144f = bitmap;
        }
        this.f10144f.setHasAlpha(!gifInfoHandle.m());
        this.f10153o = new Rect(0, 0, gifInfoHandle.l(), gifInfoHandle.f());
        this.f10151m = new g(this);
        jVar.a();
        this.f10155q = gifInfoHandle.l();
        this.f10156r = gifInfoHandle.f();
    }
}
