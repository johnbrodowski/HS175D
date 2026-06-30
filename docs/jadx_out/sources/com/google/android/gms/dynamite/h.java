package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
final class h implements DynamiteModule.b {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0016b a(Context context, String str, DynamiteModule.b.a aVar) {
        int iB;
        DynamiteModule.b.C0016b c0016b = new DynamiteModule.b.C0016b();
        int iA = aVar.a(context, str);
        c0016b.f1231a = iA;
        int i7 = 1;
        int i8 = 0;
        if (iA != 0) {
            iB = aVar.b(context, str, false);
            c0016b.f1232b = iB;
        } else {
            iB = aVar.b(context, str, true);
            c0016b.f1232b = iB;
        }
        int i9 = c0016b.f1231a;
        if (i9 == 0) {
            if (iB == 0) {
                i7 = 0;
            }
            c0016b.f1233c = i7;
            return c0016b;
        }
        i8 = i9;
        if (i8 >= iB) {
            i7 = -1;
        }
        c0016b.f1233c = i7;
        return c0016b;
    }
}
