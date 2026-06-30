package a0;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float[] f65a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f67c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f66b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f68d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f69e = true;

    public j(int i7) {
        this.f65a = new float[i7];
    }

    public void a(float f7) {
        int i7 = this.f66b;
        float[] fArr = this.f65a;
        if (i7 < fArr.length) {
            this.f66b = i7 + 1;
        }
        int i8 = this.f67c;
        int i9 = i8 + 1;
        this.f67c = i9;
        fArr[i8] = f7;
        if (i9 > fArr.length - 1) {
            this.f67c = 0;
        }
        this.f69e = true;
    }

    public void b() {
        int i7 = 0;
        this.f66b = 0;
        this.f67c = 0;
        while (true) {
            float[] fArr = this.f65a;
            if (i7 >= fArr.length) {
                this.f69e = true;
                return;
            } else {
                fArr[i7] = 0.0f;
                i7++;
            }
        }
    }

    public float c() {
        float[] fArr;
        float f7 = 0.0f;
        if (!d()) {
            return 0.0f;
        }
        if (this.f69e) {
            int i7 = 0;
            while (true) {
                fArr = this.f65a;
                if (i7 >= fArr.length) {
                    break;
                }
                f7 += fArr[i7];
                i7++;
            }
            this.f68d = f7 / fArr.length;
            this.f69e = false;
        }
        return this.f68d;
    }

    public boolean d() {
        return this.f66b >= this.f65a.length;
    }
}
