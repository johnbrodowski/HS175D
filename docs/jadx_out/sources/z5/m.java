package z5;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f13293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f13294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f13295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile int f13296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f13297e;

    public m(int i7) {
        this.f13293a = i7;
    }

    public void a(Object obj) {
        if (this.f13296d == 0) {
            Object[] objArr = new Object[this.f13293a + 1];
            this.f13294b = objArr;
            this.f13295c = objArr;
            objArr[0] = obj;
            this.f13297e = 1;
            this.f13296d = 1;
            return;
        }
        int i7 = this.f13297e;
        int i8 = this.f13293a;
        if (i7 != i8) {
            this.f13295c[i7] = obj;
            this.f13297e = i7 + 1;
            this.f13296d++;
        } else {
            Object[] objArr2 = new Object[i8 + 1];
            objArr2[0] = obj;
            this.f13295c[i8] = objArr2;
            this.f13295c = objArr2;
            this.f13297e = 1;
            this.f13296d++;
        }
    }

    public Object[] b() {
        return this.f13294b;
    }

    public int c() {
        return this.f13296d;
    }

    public String toString() {
        int i7 = this.f13293a;
        int i8 = this.f13296d;
        ArrayList arrayList = new ArrayList(i8 + 1);
        Object[] objArrB = b();
        int i9 = 0;
        int i10 = 0;
        while (i9 < i8) {
            arrayList.add(objArrB[i10]);
            i9++;
            i10++;
            if (i10 == i7) {
                objArrB = (Object[]) objArrB[i7];
                i10 = 0;
            }
        }
        return arrayList.toString();
    }
}
