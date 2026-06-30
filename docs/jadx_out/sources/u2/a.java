package u2;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f12266i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f12267j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f12268k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f12269l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f12270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f12271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f12272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f12276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint f12277h;

    public a() {
        this(ViewCompat.MEASURED_STATE_MASK);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i7, float f7, float f8) {
        boolean z7 = f8 < 0.0f;
        Path path = this.f12276g;
        if (z7) {
            int[] iArr = f12268k;
            iArr[0] = 0;
            iArr[1] = this.f12275f;
            iArr[2] = this.f12274e;
            iArr[3] = this.f12273d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f7, f8);
            path.close();
            float f9 = -i7;
            rectF.inset(f9, f9);
            int[] iArr2 = f12268k;
            iArr2[0] = 0;
            iArr2[1] = this.f12273d;
            iArr2[2] = this.f12274e;
            iArr2[3] = this.f12275f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f10 = 1.0f - (i7 / fWidth);
        float[] fArr = f12269l;
        fArr[1] = f10;
        fArr[2] = ((1.0f - f10) / 2.0f) + f10;
        this.f12271b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f12268k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z7) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f12277h);
        }
        canvas.drawArc(rectF, f7, f8, true, this.f12271b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i7) {
        rectF.bottom += i7;
        rectF.offset(0.0f, -i7);
        int[] iArr = f12266i;
        iArr[0] = this.f12275f;
        iArr[1] = this.f12274e;
        iArr[2] = this.f12273d;
        Paint paint = this.f12272c;
        float f7 = rectF.left;
        paint.setShader(new LinearGradient(f7, rectF.top, f7, rectF.bottom, iArr, f12267j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f12272c);
        canvas.restore();
    }

    public Paint c() {
        return this.f12270a;
    }

    public void d(int i7) {
        this.f12273d = ColorUtils.setAlphaComponent(i7, 68);
        this.f12274e = ColorUtils.setAlphaComponent(i7, 20);
        this.f12275f = ColorUtils.setAlphaComponent(i7, 0);
        this.f12270a.setColor(this.f12273d);
    }

    public a(int i7) {
        this.f12276g = new Path();
        this.f12277h = new Paint();
        this.f12270a = new Paint();
        d(i7);
        this.f12277h.setColor(0);
        Paint paint = new Paint(4);
        this.f12271b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f12272c = new Paint(paint);
    }
}
