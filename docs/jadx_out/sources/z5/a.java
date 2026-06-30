package z5;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f13277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f13278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f13279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f13280d;

    /* JADX INFO: renamed from: z5.a$a, reason: collision with other inner class name */
    public interface InterfaceC0171a extends n5.p {
        @Override // n5.p
        boolean test(Object obj);
    }

    public a(int i7) {
        this.f13277a = i7;
        Object[] objArr = new Object[i7 + 1];
        this.f13278b = objArr;
        this.f13279c = objArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(i5.r r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f13278b
            int r1 = r4.f13277a
        L4:
            r2 = 0
            if (r0 == 0) goto L1e
        L7:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L19
        Le:
            boolean r3 = z5.n.b(r3, r5)
            if (r3 == 0) goto L16
            r5 = 1
            return r5
        L16:
            int r2 = r2 + 1
            goto L7
        L19:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: z5.a.a(i5.r):boolean");
    }

    public void b(Object obj) {
        int i7 = this.f13277a;
        int i8 = this.f13280d;
        if (i8 == i7) {
            Object[] objArr = new Object[i7 + 1];
            this.f13279c[i7] = objArr;
            this.f13279c = objArr;
            i8 = 0;
        }
        this.f13279c[i8] = obj;
        this.f13280d = i8 + 1;
    }

    public void c(InterfaceC0171a interfaceC0171a) {
        int i7;
        int i8 = this.f13277a;
        for (Object[] objArr = this.f13278b; objArr != null; objArr = objArr[i8]) {
            while (i7 < i8) {
                Object obj = objArr[i7];
                i7 = (obj == null || interfaceC0171a.test(obj)) ? 0 : i7 + 1;
            }
        }
    }

    public void d(Object obj) {
        this.f13278b[0] = obj;
    }
}
