package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
abstract class l extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final LinkedHashSet f2002a = new LinkedHashSet();

    l() {
    }

    boolean b(k kVar) {
        return this.f2002a.add(kVar);
    }

    void c() {
        this.f2002a.clear();
    }
}
