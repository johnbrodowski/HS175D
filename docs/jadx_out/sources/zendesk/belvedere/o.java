package zendesk.belvedere;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseArray f13492a = new SparseArray();

    o() {
    }

    private int c() {
        for (int i7 = 1600; i7 < 1650; i7++) {
            if (this.f13492a.get(i7) == null) {
                return i7;
            }
        }
        p.a("Belvedere", "No slot free. Clearing registry.");
        this.f13492a.clear();
        return c();
    }

    void a(int i7) {
        synchronized (this) {
            this.f13492a.remove(i7);
        }
    }

    MediaResult b(int i7) {
        MediaResult mediaResult;
        synchronized (this) {
            mediaResult = (MediaResult) this.f13492a.get(i7);
        }
        return mediaResult;
    }

    int d() {
        int iC;
        synchronized (this) {
            iC = c();
            this.f13492a.put(iC, MediaResult.A());
        }
        return iC;
    }

    void e(int i7, MediaResult mediaResult) {
        synchronized (this) {
            this.f13492a.put(i7, mediaResult);
        }
    }
}
