package com.hy.syma.mv;

import com.hy.syma.model.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static h f6141b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f6142a = new ArrayList();

    public static h a() {
        if (f6141b == null) {
            f6141b = new h();
        }
        return f6141b;
    }

    public void b(i iVar) {
        this.f6142a.add(iVar);
    }

    public void c(l lVar) {
        for (int i7 = 0; i7 < this.f6142a.size(); i7++) {
            ((i) this.f6142a.get(i7)).p(lVar);
        }
    }
}
