package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
final class f implements DynamiteModule.b {
    f() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0016b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0016b c0016b = new DynamiteModule.b.C0016b();
        int iB = aVar.b(context, str, false);
        c0016b.f1232b = iB;
        c0016b.f1233c = iB != 0 ? 1 : 0;
        return c0016b;
    }
}
