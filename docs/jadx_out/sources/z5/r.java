package z5;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static boolean a(boolean z7, boolean z8, i5.r rVar, boolean z9, q5.f fVar, l5.b bVar, o oVar) {
        if (oVar.b()) {
            fVar.clear();
            bVar.dispose();
            return true;
        }
        if (!z7) {
            return false;
        }
        if (z9) {
            if (!z8) {
                return false;
            }
            bVar.dispose();
            Throwable thD = oVar.d();
            if (thD != null) {
                rVar.onError(thD);
            } else {
                rVar.onComplete();
            }
            return true;
        }
        Throwable thD2 = oVar.d();
        if (thD2 != null) {
            fVar.clear();
            bVar.dispose();
            rVar.onError(thD2);
            return true;
        }
        if (!z8) {
            return false;
        }
        bVar.dispose();
        rVar.onComplete();
        return true;
    }

    public static q5.f b(int i7) {
        return i7 < 0 ? new v5.c(-i7) : new v5.b(i7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        r1 = r15.a(-r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r1 != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(q5.e r11, i5.r r12, boolean r13, l5.b r14, z5.o r15) {
        /*
            r0 = 1
            r1 = r0
        L2:
            boolean r2 = r15.done()
            boolean r3 = r11.isEmpty()
            r4 = r12
            r5 = r13
            r6 = r11
            r7 = r14
            r8 = r15
            boolean r2 = a(r2, r3, r4, r5, r6, r7, r8)
            if (r2 == 0) goto L16
            return
        L16:
            boolean r3 = r15.done()
            java.lang.Object r2 = r11.poll()
            if (r2 != 0) goto L22
            r10 = r0
            goto L24
        L22:
            r4 = 0
            r10 = r4
        L24:
            r4 = r10
            r5 = r12
            r6 = r13
            r7 = r11
            r8 = r14
            r9 = r15
            boolean r3 = a(r3, r4, r5, r6, r7, r8, r9)
            if (r3 == 0) goto L31
            return
        L31:
            if (r10 == 0) goto L3b
            int r1 = -r1
            int r1 = r15.a(r1)
            if (r1 != 0) goto L2
            return
        L3b:
            r15.c(r12, r2)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: z5.r.c(q5.e, i5.r, boolean, l5.b, z5.o):void");
    }
}
