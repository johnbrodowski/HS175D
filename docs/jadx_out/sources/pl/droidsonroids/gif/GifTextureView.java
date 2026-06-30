package pl.droidsonroids.gif;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import pl.droidsonroids.gif.e;
import pl.droidsonroids.gif.f;

/* JADX INFO: loaded from: classes.dex */
public class GifTextureView extends TextureView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ImageView.ScaleType[] f10122g = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView.ScaleType f10123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f10124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f10125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f10126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f10127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.b f10128f;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10129a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f10129a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10129a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10129a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10129a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10129a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10129a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10129a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10129a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public interface b {
    }

    private static class c extends Thread implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final pl.droidsonroids.gif.a f10130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private GifInfoHandle f10131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private IOException f10132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long[] f10133d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WeakReference f10134e;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ GifTextureView f10135a;

            a(GifTextureView gifTextureView) {
                this.f10135a = gifTextureView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f10135a.i(c.this.f10131b);
            }
        }

        c(GifTextureView gifTextureView) {
            super("GifRenderThread");
            this.f10130a = new pl.droidsonroids.gif.a();
            this.f10131b = new GifInfoHandle();
            this.f10134e = new WeakReference(gifTextureView);
        }

        void c(GifTextureView gifTextureView, b bVar) {
            this.f10130a.b();
            gifTextureView.setSuperSurfaceTextureListener(bVar != null ? new i(bVar) : null);
            this.f10131b.q();
            interrupt();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i8) {
            GifTextureView gifTextureView = (GifTextureView) this.f10134e.get();
            if (gifTextureView != null) {
                gifTextureView.i(this.f10131b);
            }
            this.f10130a.c();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.f10130a.b();
            this.f10131b.q();
            interrupt();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i8) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                GifTextureView gifTextureView = (GifTextureView) this.f10134e.get();
                if (gifTextureView == null) {
                    return;
                }
                GifInfoHandle gifInfoHandleA = gifTextureView.f10125c.a();
                this.f10131b = gifInfoHandleA;
                gifInfoHandleA.z((char) 1, gifTextureView.isOpaque());
                if (gifTextureView.f10128f.f10189b >= 0) {
                    this.f10131b.y(gifTextureView.f10128f.f10189b);
                }
                GifTextureView gifTextureView2 = (GifTextureView) this.f10134e.get();
                if (gifTextureView2 == null) {
                    this.f10131b.r();
                    return;
                }
                gifTextureView2.setSuperSurfaceTextureListener(this);
                boolean zIsAvailable = gifTextureView2.isAvailable();
                this.f10130a.d(zIsAvailable);
                if (zIsAvailable) {
                    gifTextureView2.post(new a(gifTextureView2));
                }
                this.f10131b.A(gifTextureView2.f10127e);
                while (!isInterrupted()) {
                    try {
                        this.f10130a.a();
                        GifTextureView gifTextureView3 = (GifTextureView) this.f10134e.get();
                        if (gifTextureView3 == null) {
                            break;
                        }
                        SurfaceTexture surfaceTexture = gifTextureView3.getSurfaceTexture();
                        if (surfaceTexture != null) {
                            Surface surface = new Surface(surfaceTexture);
                            try {
                                this.f10131b.a(surface, this.f10133d);
                            } finally {
                                surface.release();
                            }
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                this.f10131b.r();
                this.f10131b = new GifInfoHandle();
            } catch (IOException e8) {
                this.f10132c = e8;
            }
        }
    }

    public GifTextureView(Context context) {
        super(context);
        this.f10123a = ImageView.ScaleType.FIT_CENTER;
        this.f10124b = new Matrix();
        this.f10127e = 1.0f;
        g(null, 0, 0);
    }

    private static f f(TypedArray typedArray) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(R$styleable.GifTextureView_gifSource, typedValue)) {
            return null;
        }
        if (typedValue.resourceId != 0) {
            String resourceTypeName = typedArray.getResources().getResourceTypeName(typedValue.resourceId);
            if (e.f10185a.contains(resourceTypeName)) {
                return new f.c(typedArray.getResources(), typedValue.resourceId);
            }
            if (!"string".equals(resourceTypeName)) {
                throw new IllegalArgumentException("Expected string, drawable, mipmap or raw resource type. '" + resourceTypeName + "' is not supported");
            }
        }
        return new f.b(typedArray.getResources().getAssets(), typedValue.string.toString());
    }

    private void g(AttributeSet attributeSet, int i7, int i8) {
        if (attributeSet != null) {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "scaleType", -1);
            if (attributeIntValue >= 0) {
                ImageView.ScaleType[] scaleTypeArr = f10122g;
                if (attributeIntValue < scaleTypeArr.length) {
                    this.f10123a = scaleTypeArr[attributeIntValue];
                }
            }
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.GifTextureView, i7, i8);
            this.f10125c = f(typedArrayObtainStyledAttributes);
            super.setOpaque(typedArrayObtainStyledAttributes.getBoolean(R$styleable.GifTextureView_isOpaque, false));
            typedArrayObtainStyledAttributes.recycle();
            this.f10128f = new e.b(this, attributeSet, i7, i8);
        } else {
            super.setOpaque(false);
            this.f10128f = new e.b();
        }
        if (isInEditMode()) {
            return;
        }
        c cVar = new c(this);
        this.f10126d = cVar;
        if (this.f10125c != null) {
            cVar.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(GifInfoHandle gifInfoHandle) {
        Matrix matrix = new Matrix();
        float width = getWidth();
        float height = getHeight();
        float fL = gifInfoHandle.l() / width;
        float f7 = gifInfoHandle.f() / height;
        RectF rectF = new RectF(0.0f, 0.0f, gifInfoHandle.l(), gifInfoHandle.f());
        RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
        switch (a.f10129a[this.f10123a.ordinal()]) {
            case 1:
                matrix.setScale(fL, f7, width / 2.0f, height / 2.0f);
                break;
            case 2:
                float fMin = 1.0f / Math.min(fL, f7);
                matrix.setScale(fL * fMin, fMin * f7, width / 2.0f, height / 2.0f);
                break;
            case 3:
                float fMin2 = (((float) gifInfoHandle.l()) > width || ((float) gifInfoHandle.f()) > height) ? Math.min(1.0f / fL, 1.0f / f7) : 1.0f;
                matrix.setScale(fL * fMin2, fMin2 * f7, width / 2.0f, height / 2.0f);
                break;
            case 4:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                matrix.preScale(fL, f7);
                break;
            case 5:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                matrix.preScale(fL, f7);
                break;
            case 6:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                matrix.preScale(fL, f7);
                break;
            case 7:
                return;
            case 8:
                matrix.set(this.f10124b);
                matrix.preScale(fL, f7);
                break;
        }
        super.setTransform(matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSuperSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        super.setSurfaceTextureListener(surfaceTextureListener);
    }

    @Nullable
    public IOException getIOException() {
        return this.f10126d.f10132c != null ? this.f10126d.f10132c : GifIOException.a(this.f10126d.f10131b.h());
    }

    public ImageView.ScaleType getScaleType() {
        return this.f10123a;
    }

    @Override // android.view.TextureView
    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return null;
    }

    @Override // android.view.TextureView
    public Matrix getTransform(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        }
        matrix.set(this.f10124b);
        return matrix;
    }

    public synchronized void h(f fVar, b bVar) {
        this.f10126d.c(this, bVar);
        try {
            this.f10126d.join();
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
        this.f10125c = fVar;
        c cVar = new c(this);
        this.f10126d = cVar;
        if (fVar != null) {
            cVar.start();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.f10126d.c(this, null);
        super.onDetachedFromWindow();
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        this.f10126d.f10133d = gifViewSavedState.f10137a[0];
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = this.f10126d;
        cVar.f10133d = cVar.f10131b.k();
        return new GifViewSavedState(super.onSaveInstanceState(), this.f10128f.f10188a ? this.f10126d.f10133d : null);
    }

    public void setFreezesAnimation(boolean z7) {
        this.f10128f.f10188a = z7;
    }

    public void setImageMatrix(Matrix matrix) {
        setTransform(matrix);
    }

    public synchronized void setInputSource(@Nullable f fVar) {
        h(fVar, null);
    }

    @Override // android.view.TextureView
    public void setOpaque(boolean z7) {
        if (z7 != isOpaque()) {
            super.setOpaque(z7);
            setInputSource(this.f10125c);
        }
    }

    public void setScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f10123a = scaleType;
        i(this.f10126d.f10131b);
    }

    public void setSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f7) {
        this.f10127e = f7;
        this.f10126d.f10131b.A(f7);
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        throw new UnsupportedOperationException("Changing SurfaceTexture is not supported");
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        throw new UnsupportedOperationException("Changing SurfaceTextureListener is not supported");
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        this.f10124b.set(matrix);
        i(this.f10126d.f10131b);
    }

    public GifTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10123a = ImageView.ScaleType.FIT_CENTER;
        this.f10124b = new Matrix();
        this.f10127e = 1.0f;
        g(attributeSet, 0, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f10123a = ImageView.ScaleType.FIT_CENTER;
        this.f10124b = new Matrix();
        this.f10127e = 1.0f;
        g(attributeSet, i7, 0);
    }
}
