package y1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f13134a;

    public a(Context context) {
        this.f13134a = context;
    }

    public ApplicationInfo a(String str, int i7) {
        return this.f13134a.getPackageManager().getApplicationInfo(str, i7);
    }

    public CharSequence b(String str) {
        Context context = this.f13134a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    public PackageInfo c(String str, int i7) {
        return this.f13134a.getPackageManager().getPackageInfo(str, i7);
    }
}
