package q0;

import android.content.Context;
import java.io.File;
import q0.d;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10244b;

        a(Context context, String str) {
            this.f10243a = context;
            this.f10244b = str;
        }

        @Override // q0.d.a
        public File a() {
            File cacheDir = this.f10243a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f10244b != null ? new File(cacheDir, this.f10244b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000);
    }

    public f(Context context, String str, int i7) {
        super(new a(context, str), i7);
    }
}
