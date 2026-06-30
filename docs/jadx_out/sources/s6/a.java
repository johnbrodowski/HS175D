package s6;

import h6.y;
import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterable, r6.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0133a f10601d = new C0133a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10604c;

    /* JADX INFO: renamed from: s6.a$a, reason: collision with other inner class name */
    public static final class C0133a {
        private C0133a() {
        }

        public final a a(int i7, int i8, int i9) {
            return new a(i7, i8, i9);
        }

        public /* synthetic */ C0133a(g gVar) {
            this();
        }
    }

    public a(int i7, int i8, int i9) {
        if (i9 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i9 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f10602a = i7;
        this.f10603b = l6.c.b(i7, i8, i9);
        this.f10604c = i9;
    }

    public final int a() {
        return this.f10602a;
    }

    public final int b() {
        return this.f10603b;
    }

    public final int c() {
        return this.f10604c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public y iterator() {
        return new b(this.f10602a, this.f10603b, this.f10604c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f10602a != aVar.f10602a || this.f10603b != aVar.f10603b || this.f10604c != aVar.f10604c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f10602a * 31) + this.f10603b) * 31) + this.f10604c;
    }

    public boolean isEmpty() {
        if (this.f10604c > 0) {
            if (this.f10602a <= this.f10603b) {
                return false;
            }
        } else if (this.f10602a >= this.f10603b) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        int i7;
        if (this.f10604c > 0) {
            sb = new StringBuilder();
            sb.append(this.f10602a);
            sb.append("..");
            sb.append(this.f10603b);
            sb.append(" step ");
            i7 = this.f10604c;
        } else {
            sb = new StringBuilder();
            sb.append(this.f10602a);
            sb.append(" downTo ");
            sb.append(this.f10603b);
            sb.append(" step ");
            i7 = -this.f10604c;
        }
        sb.append(i7);
        return sb.toString();
    }
}
