package pl.droidsonroids.gif;

import android.content.res.AssetManager;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f10190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f10191b;

        public b(AssetManager assetManager, String str) {
            super();
            this.f10190a = assetManager;
            this.f10191b = str;
        }

        @Override // pl.droidsonroids.gif.f
        GifInfoHandle a() {
            return new GifInfoHandle(this.f10190a.openFd(this.f10191b));
        }
    }

    public static class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f10192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10193b;

        public c(Resources resources, int i7) {
            super();
            this.f10192a = resources;
            this.f10193b = i7;
        }

        @Override // pl.droidsonroids.gif.f
        GifInfoHandle a() {
            return new GifInfoHandle(this.f10192a.openRawResourceFd(this.f10193b));
        }
    }

    abstract GifInfoHandle a();

    private f() {
    }
}
