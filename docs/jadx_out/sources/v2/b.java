package v2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f12342b;

    public b(float f7, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f12341a;
            f7 += ((b) cVar).f12342b;
        }
        this.f12341a = cVar;
        this.f12342b = f7;
    }

    @Override // v2.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f12341a.a(rectF) + this.f12342b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f12341a.equals(bVar.f12341a) && this.f12342b == bVar.f12342b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12341a, Float.valueOf(this.f12342b)});
    }
}
