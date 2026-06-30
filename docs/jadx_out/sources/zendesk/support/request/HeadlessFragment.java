package zendesk.support.request;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class HeadlessFragment<E> extends Fragment {
    private static final String TAG = "ZendeskHeadlessFragment";
    private E data;

    private E getData() {
        return this.data;
    }

    static <E> void install(FragmentManager fragmentManager, E e8) {
        HeadlessFragment headlessFragment = new HeadlessFragment();
        headlessFragment.setData(e8);
        fragmentManager.beginTransaction().add(headlessFragment, TAG).commit();
    }

    private void setData(E e8) {
        this.data = e8;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
        setRetainInstance(true);
        return null;
    }

    static <E> E getData(FragmentManager fragmentManager) {
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(TAG);
        if (fragmentFindFragmentByTag instanceof HeadlessFragment) {
            return (E) ((HeadlessFragment) fragmentFindFragmentByTag).getData();
        }
        return null;
    }
}
