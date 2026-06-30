package c1;

import android.content.Context;
import c1.c;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {
    @Override // c1.d
    public c a(Context context, c.a aVar) {
        return context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 ? new e(context, aVar) : new j();
    }
}
