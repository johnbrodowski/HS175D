package f2;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g2.g f8133a;

    i(g2.g gVar) {
        this.f8133a = gVar;
    }

    public final void a(boolean z7) {
        try {
            this.f8133a.s(z7);
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void b(boolean z7) {
        try {
            this.f8133a.p0(z7);
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void c(boolean z7) {
        try {
            this.f8133a.E(z7);
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void d(boolean z7) {
        try {
            this.f8133a.c0(z7);
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }
}
