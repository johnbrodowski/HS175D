package zendesk.commonui;

import a5.e;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    private static class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13541c;

        a(int i7, int i8, int i9) {
            this.f13539a = i7;
            this.f13541c = i8;
            this.f13540b = i9;
        }

        private RectF a(int i7, int i8, int i9) {
            float f7 = i9;
            return new RectF(f7, f7, i7 - i9, i8 - i9);
        }

        private Paint b(Bitmap bitmap) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            return paint;
        }

        private Paint c() {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f13541c);
            return paint;
        }

        @Override // a5.e
        public String key() {
            return String.format(Locale.US, "rounded-%s-%s-%s", Integer.valueOf(this.f13539a), Integer.valueOf(this.f13541c), Integer.valueOf(this.f13540b));
        }

        @Override // a5.e
        public Bitmap transform(Bitmap bitmap) {
            if (this.f13540b > 0) {
                Canvas canvas = new Canvas(bitmap);
                Paint paintC = c();
                Path path = new Path();
                path.setFillType(Path.FillType.INVERSE_EVEN_ODD);
                RectF rectFA = a(bitmap.getWidth(), bitmap.getHeight(), this.f13540b);
                int i7 = this.f13539a;
                path.addRoundRect(rectFA, i7, i7, Path.Direction.CW);
                canvas.drawPath(path, paintC);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            Paint paintB = b(bitmap);
            RectF rectFA2 = a(bitmap.getWidth(), bitmap.getHeight(), 0);
            int i8 = this.f13539a;
            canvas2.drawRoundRect(rectFA2, i8, i8, paintB);
            if (bitmap != bitmapCreateBitmap) {
                bitmap.recycle();
            }
            return bitmapCreateBitmap;
        }
    }

    public static e a(int i7, int i8, int i9) {
        return new a(i7, i8, i9);
    }
}
