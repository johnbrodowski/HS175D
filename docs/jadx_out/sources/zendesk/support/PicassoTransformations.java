package zendesk.support;

import a5.e;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class PicassoTransformations {

    private static class BlurTransformation implements e {
        private final RenderScript rs;

        BlurTransformation(Context context) {
            this.rs = RenderScript.create(context);
        }

        @Override // a5.e
        public String key() {
            return "blur";
        }

        @Override // a5.e
        public Bitmap transform(Bitmap bitmap) throws Throwable {
            Allocation allocation;
            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            RenderScript renderScript = this.rs;
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
            Allocation allocationCreateTyped = null;
            try {
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.rs, bitmapCopy, Allocation.MipmapControl.MIPMAP_FULL, 128);
                try {
                    allocationCreateTyped = Allocation.createTyped(this.rs, allocationCreateFromBitmap.getType());
                    scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                    scriptIntrinsicBlurCreate.setRadius(25.0f);
                    scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                    allocationCreateTyped.copyTo(bitmapCopy);
                    bitmap.recycle();
                    this.rs.destroy();
                    scriptIntrinsicBlurCreate.destroy();
                    allocationCreateFromBitmap.destroy();
                    allocationCreateTyped.destroy();
                    return bitmapCopy;
                } catch (Throwable th) {
                    th = th;
                    allocation = allocationCreateTyped;
                    allocationCreateTyped = allocationCreateFromBitmap;
                    bitmap.recycle();
                    this.rs.destroy();
                    scriptIntrinsicBlurCreate.destroy();
                    if (allocationCreateTyped != null) {
                        allocationCreateTyped.destroy();
                    }
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                allocation = null;
            }
        }
    }

    private static class RoundedTransformation implements e {
        private final int radius;
        private final int strokeColor;
        private final int strokeWidth;

        RoundedTransformation(int i7) {
            this(i7, 0, -1);
        }

        private RectF getMask(int i7, int i8, int i9) {
            float f7 = i9;
            return new RectF(f7, f7, i7 - i9, i8 - i9);
        }

        private Paint shapePaint(Bitmap bitmap) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            return paint;
        }

        private Paint strokePaint() {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.strokeColor);
            return paint;
        }

        @Override // a5.e
        public String key() {
            return String.format(Locale.US, "rounded-%s-%s-%s", Integer.valueOf(this.radius), Integer.valueOf(this.strokeColor), Integer.valueOf(this.strokeWidth));
        }

        @Override // a5.e
        public Bitmap transform(Bitmap bitmap) {
            if (this.strokeWidth > 0) {
                if (!bitmap.isMutable()) {
                    Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                    if (bitmapCopy != bitmap) {
                        bitmap.recycle();
                    }
                    bitmap = bitmapCopy;
                }
                Canvas canvas = new Canvas(bitmap);
                Paint paintStrokePaint = strokePaint();
                Path path = new Path();
                path.setFillType(Path.FillType.INVERSE_EVEN_ODD);
                RectF mask = getMask(bitmap.getWidth(), bitmap.getHeight(), this.strokeWidth);
                int i7 = this.radius;
                path.addRoundRect(mask, i7, i7, Path.Direction.CW);
                canvas.drawPath(path, paintStrokePaint);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            Paint paintShapePaint = shapePaint(bitmap);
            RectF mask2 = getMask(bitmap.getWidth(), bitmap.getHeight(), 0);
            int i8 = this.radius;
            canvas2.drawRoundRect(mask2, i8, i8, paintShapePaint);
            if (bitmap != bitmapCreateBitmap) {
                bitmap.recycle();
            }
            return bitmapCreateBitmap;
        }

        RoundedTransformation(int i7, int i8, int i9) {
            this.radius = i7;
            this.strokeColor = i8;
            this.strokeWidth = i9;
        }
    }

    private PicassoTransformations() {
    }

    public static e getBlurTransformation(Context context) {
        return new BlurTransformation(context);
    }

    public static e getRoundWithBorderTransformation(int i7, int i8, int i9) {
        return new RoundedTransformation(i7, i8, i9);
    }

    public static e getRoundedTransformation(int i7) {
        return new RoundedTransformation(i7);
    }
}
