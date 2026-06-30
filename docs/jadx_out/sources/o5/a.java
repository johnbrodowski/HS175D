package o5;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AtomicReferenceArray implements l5.b {
    private static final long serialVersionUID = 2746389416410565408L;

    public a(int i7) {
        super(i7);
    }

    public boolean a(int i7, l5.b bVar) {
        l5.b bVar2;
        do {
            bVar2 = (l5.b) get(i7);
            if (bVar2 == d.DISPOSED) {
                bVar.dispose();
                return false;
            }
        } while (!compareAndSet(i7, bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }

    @Override // l5.b
    public void dispose() {
        l5.b bVar;
        if (get(0) != d.DISPOSED) {
            int length = length();
            for (int i7 = 0; i7 < length; i7++) {
                l5.b bVar2 = (l5.b) get(i7);
                d dVar = d.DISPOSED;
                if (bVar2 != dVar && (bVar = (l5.b) getAndSet(i7, dVar)) != dVar && bVar != null) {
                    bVar.dispose();
                }
            }
        }
    }
}
