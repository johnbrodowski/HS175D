package v6;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class e implements u6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f12511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q6.o f12514d;

    public static final class a implements Iterator, r6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12515a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private s6.c f12518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f12519e;

        a() {
            int iE = s6.f.e(e.this.f12512b, 0, e.this.f12511a.length());
            this.f12516b = iE;
            this.f12517c = iE;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.f12517c
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.f12515a = r1
                r0 = 0
                r6.f12518d = r0
                goto L9e
            Lc:
                v6.e r0 = v6.e.this
                int r0 = v6.e.d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.f12519e
                int r0 = r0 + r3
                r6.f12519e = r0
                v6.e r4 = v6.e.this
                int r4 = v6.e.d(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.f12517c
                v6.e r4 = v6.e.this
                java.lang.CharSequence r4 = v6.e.c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                s6.c r0 = new s6.c
                int r1 = r6.f12516b
                v6.e r4 = v6.e.this
                java.lang.CharSequence r4 = v6.e.c(r4)
                int r4 = v6.q.G(r4)
                r0.<init>(r1, r4)
                r6.f12518d = r0
                r6.f12517c = r2
                goto L9c
            L47:
                v6.e r0 = v6.e.this
                q6.o r0 = v6.e.b(r0)
                v6.e r4 = v6.e.this
                java.lang.CharSequence r4 = v6.e.c(r4)
                int r5 = r6.f12517c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.a(r4, r5)
                g6.j r0 = (g6.j) r0
                if (r0 != 0) goto L77
                s6.c r0 = new s6.c
                int r1 = r6.f12516b
                v6.e r4 = v6.e.this
                java.lang.CharSequence r4 = v6.e.c(r4)
                int r4 = v6.q.G(r4)
                r0.<init>(r1, r4)
                r6.f12518d = r0
                r6.f12517c = r2
                goto L9c
            L77:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f12516b
                s6.c r4 = s6.d.h(r4, r2)
                r6.f12518d = r4
                int r2 = r2 + r0
                r6.f12516b = r2
                if (r0 != 0) goto L99
                r1 = r3
            L99:
                int r2 = r2 + r1
                r6.f12517c = r2
            L9c:
                r6.f12515a = r3
            L9e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: v6.e.a.a():void");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public s6.c next() {
            if (this.f12515a == -1) {
                a();
            }
            if (this.f12515a == 0) {
                throw new NoSuchElementException();
            }
            s6.c cVar = this.f12518d;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            this.f12518d = null;
            this.f12515a = -1;
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f12515a == -1) {
                a();
            }
            return this.f12515a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(CharSequence input, int i7, int i8, q6.o getNextMatch) {
        kotlin.jvm.internal.j.e(input, "input");
        kotlin.jvm.internal.j.e(getNextMatch, "getNextMatch");
        this.f12511a = input;
        this.f12512b = i7;
        this.f12513c = i8;
        this.f12514d = getNextMatch;
    }

    @Override // u6.c
    public Iterator iterator() {
        return new a();
    }
}
