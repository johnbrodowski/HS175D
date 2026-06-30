package t0;

import android.content.res.AssetManager;
import android.net.Uri;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class a implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f10645c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f10646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0134a f10647b;

    /* JADX INFO: renamed from: t0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0134a {
        m0.b a(AssetManager assetManager, String str);
    }

    public static class b implements n, InterfaceC0134a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f10648a;

        public b(AssetManager assetManager) {
            this.f10648a = assetManager;
        }

        @Override // t0.a.InterfaceC0134a
        public m0.b a(AssetManager assetManager, String str) {
            return new m0.f(assetManager, str);
        }

        @Override // t0.n
        public m b(q qVar) {
            return new a(this.f10648a, this);
        }
    }

    public static class c implements n, InterfaceC0134a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f10649a;

        public c(AssetManager assetManager) {
            this.f10649a = assetManager;
        }

        @Override // t0.a.InterfaceC0134a
        public m0.b a(AssetManager assetManager, String str) {
            return new m0.k(assetManager, str);
        }

        @Override // t0.n
        public m b(q qVar) {
            return new a(this.f10649a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0134a interfaceC0134a) {
        this.f10646a = assetManager;
        this.f10647b = interfaceC0134a;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(Uri uri, int i7, int i8, l0.j jVar) {
        return new m.a(new i1.b(uri), this.f10647b.a(this.f10646a, uri.toString().substring(f10645c)));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
