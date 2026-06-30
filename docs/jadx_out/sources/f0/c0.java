package f0;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object[] f7868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object[] f7869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7870g;

    public c0(Class cls) {
        super(cls);
    }

    private void p() {
        Object[] objArr;
        Object[] objArr2 = this.f7868e;
        if (objArr2 == null || objArr2 != (objArr = this.f7833a)) {
            return;
        }
        Object[] objArr3 = this.f7869f;
        if (objArr3 != null) {
            int length = objArr3.length;
            int i7 = this.f7834b;
            if (length >= i7) {
                System.arraycopy(objArr, 0, objArr3, 0, i7);
                this.f7833a = this.f7869f;
                this.f7869f = null;
                return;
            }
        }
        i(objArr.length);
    }

    @Override // f0.a
    public void clear() {
        p();
        super.clear();
    }

    @Override // f0.a
    public void f(int i7, Object obj) {
        p();
        super.f(i7, obj);
    }

    @Override // f0.a
    public Object g(int i7) {
        p();
        return super.g(i7);
    }

    @Override // f0.a
    public boolean h(Object obj, boolean z7) {
        p();
        return super.h(obj, z7);
    }

    @Override // f0.a
    public void j(int i7, Object obj) {
        p();
        super.j(i7, obj);
    }

    @Override // f0.a
    public void k() {
        p();
        super.k();
    }

    public Object[] n() {
        p();
        Object[] objArr = this.f7833a;
        this.f7868e = objArr;
        this.f7870g++;
        return objArr;
    }

    public void o() {
        int iMax = Math.max(0, this.f7870g - 1);
        this.f7870g = iMax;
        Object[] objArr = this.f7868e;
        if (objArr == null) {
            return;
        }
        if (objArr != this.f7833a && iMax == 0) {
            this.f7869f = objArr;
            int length = objArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                this.f7869f[i7] = null;
            }
        }
        this.f7868e = null;
    }

    @Override // f0.a
    public Object pop() {
        p();
        return super.pop();
    }

    @Override // f0.a
    public void sort(Comparator comparator) {
        p();
        super.sort(comparator);
    }
}
