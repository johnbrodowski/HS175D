package h2;

import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2.r f8321a;

    public e(d2.r rVar) {
        this.f8321a = (d2.r) u1.g.j(rVar);
    }

    public final void a() {
        try {
            this.f8321a.remove();
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final void b(List list) {
        try {
            this.f8321a.m0(list);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        try {
            return this.f8321a.o(((e) obj).f8321a);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final int hashCode() {
        try {
            return this.f8321a.b();
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }
}
