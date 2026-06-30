package m1;

import android.graphics.Bitmap;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f8958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f8960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RectF f8961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8963h;

    public a(int i7, int i8, Bitmap bitmap, float f7, float f8, RectF rectF, boolean z7, int i9) {
        this.f8956a = i7;
        this.f8957b = i8;
        this.f8958c = bitmap;
        this.f8961f = rectF;
        this.f8962g = z7;
        this.f8963h = i9;
    }

    public int a() {
        return this.f8963h;
    }

    public float b() {
        return this.f8960e;
    }

    public int c() {
        return this.f8957b;
    }

    public RectF d() {
        return this.f8961f;
    }

    public Bitmap e() {
        return this.f8958c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar.c() == this.f8957b && aVar.f() == this.f8956a && aVar.g() == this.f8959d && aVar.b() == this.f8960e && aVar.d().left == this.f8961f.left && aVar.d().right == this.f8961f.right && aVar.d().top == this.f8961f.top && aVar.d().bottom == this.f8961f.bottom;
    }

    public int f() {
        return this.f8956a;
    }

    public float g() {
        return this.f8959d;
    }

    public boolean h() {
        return this.f8962g;
    }

    public void i(int i7) {
        this.f8963h = i7;
    }
}
