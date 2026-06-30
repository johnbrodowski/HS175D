package s6;

import h6.y;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10608d;

    public b(int i7, int i8, int i9) {
        this.f10605a = i9;
        this.f10606b = i8;
        boolean z7 = false;
        if (i9 <= 0 ? i7 >= i8 : i7 <= i8) {
            z7 = true;
        }
        this.f10607c = z7;
        this.f10608d = z7 ? i7 : i8;
    }

    @Override // h6.y
    public int a() {
        int i7 = this.f10608d;
        if (i7 != this.f10606b) {
            this.f10608d = this.f10605a + i7;
        } else {
            if (!this.f10607c) {
                throw new NoSuchElementException();
            }
            this.f10607c = false;
        }
        return i7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f10607c;
    }
}
