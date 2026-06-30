package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
final class e implements DynamiteModule.b {
    e() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0016b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0016b c0016b = new DynamiteModule.b.C0016b();
        int iA = aVar.a(context, str);
        c0016b.f1231a = iA;
        if (iA != 0) {
            c0016b.f1233c = -1;
        } else {
            int iB = aVar.b(context, str, true);
            c0016b.f1232b = iB;
            if (iB != 0) {
                c0016b.f1233c = 1;
            }
        }
        return c0016b;
    }
}
