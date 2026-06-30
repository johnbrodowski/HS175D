package com.hy.syma.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.hy.syma.R$drawable;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BandChartView extends View {
    private Rect A;
    private Rect B;
    private int C;
    private a D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f6259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f6260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f6261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f6262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f6263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6270m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6271n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f6272o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f6273p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6275r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6277t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6278u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6279v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6280w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Path f6281x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Bitmap f6282y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Bitmap f6283z;

    public interface a {
        void a(int i7, int i8);
    }

    public BandChartView(Context context) {
        super(context);
        this.f6258a = "BandChartView";
        this.f6264g = 0.0f;
        this.f6265h = 0.1f;
        this.f6279v = 20.0f;
        this.f6280w = 30.0f;
        this.C = 0;
        a();
    }

    private void a() {
        Paint paint = new Paint();
        this.f6259b = paint;
        paint.setColor(SupportMenu.CATEGORY_MASK);
        this.f6259b.setAntiAlias(true);
        this.f6259b.setStrokeWidth(2.0f);
        Paint paint2 = this.f6259b;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f6260c = paint3;
        paint3.setColor(-16711936);
        this.f6260c.setAntiAlias(true);
        this.f6260c.setStrokeWidth(3.0f);
        this.f6260c.setStyle(style);
        Paint paint4 = new Paint();
        this.f6261d = paint4;
        paint4.setColor(-1);
        this.f6261d.setAntiAlias(true);
        this.f6261d.setTextSize(this.f6279v);
        Paint paint5 = this.f6261d;
        Paint.Style style2 = Paint.Style.FILL;
        paint5.setStyle(style2);
        Paint paint6 = new Paint();
        this.f6262e = paint6;
        paint6.setColor(-1);
        this.f6262e.setAntiAlias(true);
        this.f6262e.setTextSize(this.f6280w);
        this.f6262e.setStyle(style2);
        Paint paint7 = new Paint();
        this.f6263f = paint7;
        paint7.setColor(-7829368);
        this.f6263f.setAntiAlias(true);
        this.f6263f.setStrokeWidth(1.0f);
        this.f6263f.setStyle(style);
        this.f6282y = BitmapFactory.decodeResource(getResources(), R$drawable.yes);
        this.f6283z = BitmapFactory.decodeResource(getResources(), R$drawable.no);
        this.A = new Rect(0, 0, this.f6282y.getWidth(), this.f6282y.getHeight());
        this.B = new Rect();
    }

    private void b() {
        Path path = new Path();
        this.f6281x = path;
        path.moveTo(this.f6268k, this.f6270m);
        this.f6281x.lineTo(this.f6269l, this.f6270m);
        this.f6281x.lineTo(this.f6269l, this.f6271n);
        this.f6281x.lineTo(this.f6268k, this.f6271n);
        this.f6281x.lineTo(this.f6268k, this.f6270m);
        int size = this.f6272o.size();
        if (size < 3) {
            size = 3;
        }
        int centerWidth = (int) ((getCenterWidth() * 1.1f) / size);
        this.f6274q = centerWidth;
        this.f6275r = centerWidth / 2;
        this.f6277t = this.f6268k + (centerWidth / 2);
        this.f6276s = (getCenterWidth() - this.f6274q) / (size - 1);
        this.f6273p = new ArrayList();
        for (int i7 = 0; i7 < this.f6272o.size(); i7++) {
            com.hy.syma.model.c cVar = (com.hy.syma.model.c) this.f6272o.get(i7);
            Path path2 = new Path();
            Point point = new Point((this.f6277t + (this.f6276s * i7)) - this.f6275r, this.f6271n);
            StringBuilder sb = new StringBuilder();
            sb.append("onDraw ");
            int i8 = this.f6267j;
            sb.append(i8 - ((int) ((i8 * cVar.b()) / this.f6265h)));
            sb.append(" ");
            sb.append(this.f6267j);
            sb.append(" ");
            sb.append(this.f6267j * cVar.b());
            sb.append(" ");
            sb.append((this.f6267j * cVar.b()) / this.f6265h);
            Log.i("BandChartView", sb.toString());
            Point point2 = new Point(this.f6277t + (this.f6276s * i7), this.f6271n - (((int) ((getCenterHeight() * cVar.b()) / this.f6265h)) * 2));
            Point point3 = new Point(this.f6277t + (this.f6276s * i7) + this.f6275r, this.f6271n);
            path2.moveTo(point.x, point.y);
            path2.quadTo(point2.x, point2.y, point3.x, point3.y);
            this.f6273p.add(path2);
        }
        invalidate();
    }

    private int getCenterHeight() {
        return this.f6271n - this.f6270m;
    }

    private int getCenterWidth() {
        return this.f6269l - this.f6268k;
    }

    public void c(List list, int i7) {
        this.f6272o = list;
        this.C = i7;
        if (this.f6266i == 0 || this.f6267j == 0) {
            return;
        }
        b();
    }

    public List<com.hy.syma.model.c> getChannelList() {
        return this.f6272o;
    }

    public float getMax() {
        return this.f6265h;
    }

    public float getMin() {
        return this.f6264g;
    }

    public a getOnSelectListener() {
        return this.D;
    }

    public int getSelect() {
        return this.C;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f6281x;
        if (path == null) {
            return;
        }
        canvas.drawPath(path, this.f6263f);
        int i7 = this.f6268k;
        while (true) {
            i7 += this.f6278u;
            if (i7 >= this.f6269l) {
                break;
            }
            float f7 = i7;
            canvas.drawLine(f7, this.f6270m, f7, this.f6271n, this.f6263f);
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.000");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        canvas.drawText(decimalFormat.format(this.f6265h) + "", 0.0f, this.f6270m + (this.f6279v / 2.0f), this.f6261d);
        canvas.drawText(decimalFormat.format((double) this.f6264g) + "", 0.0f, this.f6271n + (this.f6279v / 2.0f), this.f6261d);
        int i8 = this.f6270m + this.f6278u;
        int i9 = 0;
        int i10 = 0;
        while (i8 < this.f6271n) {
            float f8 = i8;
            canvas.drawLine(this.f6268k, f8, this.f6269l, f8, this.f6263f);
            i10++;
            if (i10 % 2 == 0) {
                canvas.drawText(decimalFormat.format(this.f6265h - (i10 * 0.01f)) + "", 0.0f, f8 + (this.f6279v / 2.0f), this.f6261d);
            }
            i8 += this.f6278u;
        }
        while (i9 < this.f6273p.size()) {
            canvas.drawPath((Path) this.f6273p.get(i9), this.C == i9 ? this.f6260c : this.f6259b);
            com.hy.syma.model.c cVar = (com.hy.syma.model.c) this.f6272o.get(i9);
            canvas.drawText(cVar.a() + "", (this.f6277t + (this.f6276s * i9)) - (this.f6262e.measureText(cVar.a() + "") / 2.0f), this.f6271n + (this.f6280w * 1.5f), this.f6262e);
            this.B.left = (this.f6277t + (this.f6276s * i9)) - (this.f6282y.getWidth() / 2);
            this.B.right = this.f6277t + (this.f6276s * i9) + (this.f6282y.getWidth() / 2);
            Rect rect = this.B;
            int i11 = this.f6271n;
            float f9 = this.f6280w;
            rect.top = (int) (i11 + (f9 * 2.0f));
            rect.bottom = ((int) (i11 + (f9 * 2.0f))) + this.f6282y.getHeight();
            canvas.drawBitmap(this.C == i9 ? this.f6282y : this.f6283z, this.A, this.B, this.f6262e);
            i9++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        setMeasuredDimension(View.MeasureSpec.getSize(i7), View.MeasureSpec.getSize(i8));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6266i = getWidth();
        this.f6267j = getHeight();
        this.f6268k = (int) (this.f6261d.measureText("0.001") + 10.0f);
        this.f6270m = (int) this.f6279v;
        this.f6269l = this.f6266i;
        this.f6271n = (int) (this.f6267j * 0.8f);
        this.f6278u = getCenterHeight() / 10;
        if (this.f6266i == 0 || this.f6267j == 0 || this.f6272o == null) {
            return;
        }
        b();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && motionEvent.getY() > this.f6271n) {
            float x7 = motionEvent.getX();
            for (int i7 = 0; i7 < this.f6273p.size(); i7++) {
                int i8 = this.f6277t + (this.f6276s * i7);
                if (x7 > i8 - this.f6282y.getWidth() && x7 < i8 + this.f6282y.getWidth()) {
                    this.C = i7;
                    invalidate();
                    a aVar = this.D;
                    if (aVar != null) {
                        int i9 = this.C;
                        aVar.a(i9, ((com.hy.syma.model.c) this.f6272o.get(i9)).a());
                    }
                    return true;
                }
            }
        }
        return true;
    }

    public void setMax(float f7) {
        this.f6265h = f7;
    }

    public void setMin(float f7) {
        this.f6264g = f7;
    }

    public void setOnSelectListener(a aVar) {
        this.D = aVar;
    }

    public void setSelect(int i7) {
        this.C = i7;
    }

    public BandChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6258a = "BandChartView";
        this.f6264g = 0.0f;
        this.f6265h = 0.1f;
        this.f6279v = 20.0f;
        this.f6280w = 30.0f;
        this.C = 0;
        a();
    }

    public BandChartView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6258a = "BandChartView";
        this.f6264g = 0.0f;
        this.f6265h = 0.1f;
        this.f6279v = 20.0f;
        this.f6280w = 30.0f;
        this.C = 0;
        a();
    }
}
