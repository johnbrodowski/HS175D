package u4;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import d4.b0;
import u4.a;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f12316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FragmentManager f12317b;

    public b(FragmentManager fragmentManager, Bundle bundle) {
        c cVar = new c();
        this.f12316a = cVar;
        this.f12317b = fragmentManager;
        cVar.b(bundle);
    }

    public void a(Object obj) {
        this.f12316a.d(obj);
    }

    public void b(Bundle bundle, a aVar, a.InterfaceC0156a interfaceC0156a) {
        FragmentTransaction fragmentTransactionBeginTransaction = this.f12317b.beginTransaction();
        Fragment fragmentFindFragmentByTag = this.f12317b.findFragmentByTag("confirm");
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
        }
        this.f12316a.f(interfaceC0156a);
        aVar.setArguments(bundle);
        aVar.show(this.f12317b, "confirm");
        this.f12317b.executePendingTransactions();
    }

    public void c(Bundle bundle, b0.a aVar) {
        FragmentTransaction fragmentTransactionBeginTransaction = this.f12317b.beginTransaction();
        Fragment fragmentFindFragmentByTag = this.f12317b.findFragmentByTag("confirm");
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
        }
        this.f12316a.f(aVar);
        b0 b0VarK = b0.k();
        b0VarK.setArguments(bundle);
        b0VarK.show(this.f12317b, "confirm");
        this.f12317b.executePendingTransactions();
    }
}
