package i0;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import c1.l;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m0.i;
import t0.a;
import t0.b;
import t0.d;
import t0.e;
import t0.f;
import t0.k;
import t0.r;
import t0.s;
import t0.t;
import t0.u;
import t0.v;
import t0.w;
import u0.a;
import u0.b;
import u0.c;
import u0.d;
import u0.e;
import w0.p;
import w0.r;
import x0.a;

/* JADX INFO: loaded from: classes.dex */
public class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile c f8371l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0.i f8372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f8373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q0.h f8374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0.a f8375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f8376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f8377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p0.b f8378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l f8379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c1.d f8380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f8381j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f8382k = f.NORMAL;

    c(Context context, o0.i iVar, q0.h hVar, p0.d dVar, p0.b bVar, l lVar, c1.d dVar2, int i7, f1.d dVar3) {
        this.f8372a = iVar;
        this.f8373b = dVar;
        this.f8378g = bVar;
        this.f8374c = hVar;
        this.f8379h = lVar;
        this.f8380i = dVar2;
        this.f8375d = new s0.a(hVar, dVar, (l0.b) dVar3.r().c(w0.l.f12570e));
        Resources resources = context.getResources();
        h hVar2 = new h();
        this.f8377f = hVar2;
        hVar2.p(new w0.j());
        w0.l lVar2 = new w0.l(hVar2.d(), resources.getDisplayMetrics(), dVar, bVar);
        a1.a aVar = new a1.a(context, hVar2.d(), dVar, bVar);
        h hVarQ = hVar2.n(ByteBuffer.class, new t0.c()).n(InputStream.class, new s(bVar)).a(ByteBuffer.class, Bitmap.class, new w0.g(lVar2)).a(InputStream.class, Bitmap.class, new p(lVar2, bVar)).a(ParcelFileDescriptor.class, Bitmap.class, new r(dVar)).o(Bitmap.class, new w0.d()).a(ByteBuffer.class, BitmapDrawable.class, new w0.a(resources, dVar, new w0.g(lVar2))).a(InputStream.class, BitmapDrawable.class, new w0.a(resources, dVar, new p(lVar2, bVar))).a(ParcelFileDescriptor.class, BitmapDrawable.class, new w0.a(resources, dVar, new r(dVar))).o(BitmapDrawable.class, new w0.b(dVar, new w0.d())).l(InputStream.class, a1.c.class, new a1.i(hVar2.d(), aVar, bVar)).l(ByteBuffer.class, a1.c.class, aVar).o(a1.c.class, new a1.d()).b(k0.a.class, k0.a.class, new u.a()).a(k0.a.class, Bitmap.class, new a1.h(dVar)).q(new a.C0166a()).b(File.class, ByteBuffer.class, new d.b()).b(File.class, InputStream.class, new f.e()).a(File.class, File.class, new z0.a()).b(File.class, ParcelFileDescriptor.class, new f.b()).b(File.class, File.class, new u.a()).q(new i.a(bVar));
        Class cls = Integer.TYPE;
        hVarQ.b(cls, InputStream.class, new r.b(resources)).b(cls, ParcelFileDescriptor.class, new r.a(resources)).b(Integer.class, InputStream.class, new r.b(resources)).b(Integer.class, ParcelFileDescriptor.class, new r.a(resources)).b(String.class, InputStream.class, new e.c()).b(String.class, InputStream.class, new t.b()).b(String.class, ParcelFileDescriptor.class, new t.a()).b(Uri.class, InputStream.class, new b.a()).b(Uri.class, InputStream.class, new a.c(context.getAssets())).b(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets())).b(Uri.class, InputStream.class, new c.a(context)).b(Uri.class, InputStream.class, new d.a(context)).b(Uri.class, InputStream.class, new v.c(context.getContentResolver())).b(Uri.class, ParcelFileDescriptor.class, new v.a(context.getContentResolver())).b(Uri.class, InputStream.class, new w.a()).b(URL.class, InputStream.class, new e.a()).b(Uri.class, File.class, new k.a(context)).b(t0.g.class, InputStream.class, new a.C0154a()).b(byte[].class, ByteBuffer.class, new b.a()).b(byte[].class, InputStream.class, new b.d()).m(Bitmap.class, BitmapDrawable.class, new b1.b(resources, dVar)).m(Bitmap.class, byte[].class, new b1.a()).m(a1.c.class, byte[].class, new b1.c());
        this.f8376e = new e(context, hVar2, new g1.e(), dVar3, iVar, this, i7);
    }

    public static c b(Context context) {
        if (f8371l == null) {
            synchronized (c.class) {
                try {
                    if (f8371l == null) {
                        l(context);
                    }
                } finally {
                }
            }
        }
        return f8371l;
    }

    private static a c() {
        try {
            h.c.a(Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").newInstance());
            return null;
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e8) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e8);
        } catch (InstantiationException e9) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e9);
        }
    }

    private static l k(Context context) {
        j1.h.d("You cannot start a load on a not yet attached View or a  Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).j();
    }

    private static void l(Context context) {
        Context applicationContext = context.getApplicationContext();
        c();
        Collections.emptyList();
        List listA = new d1.d(applicationContext).a();
        if (Log.isLoggable("Glide", 3)) {
            Iterator it = listA.iterator();
            if (it.hasNext()) {
                h.c.a(it.next());
                new StringBuilder().append("Discovered GlideModule from manifest: ");
                throw null;
            }
        }
        d dVarB = new d().b(null);
        Iterator it2 = listA.iterator();
        if (it2.hasNext()) {
            h.c.a(it2.next());
            throw null;
        }
        f8371l = dVarB.a(applicationContext);
        Iterator it3 = listA.iterator();
        if (it3.hasNext()) {
            h.c.a(it3.next());
            h hVar = f8371l.f8377f;
            throw null;
        }
    }

    public static j q(Context context) {
        return k(context).d(context);
    }

    public static j r(FragmentActivity fragmentActivity) {
        return k(fragmentActivity).e(fragmentActivity);
    }

    public void a() {
        j1.i.a();
        this.f8374c.b();
        this.f8373b.b();
        this.f8378g.b();
    }

    public p0.b d() {
        return this.f8378g;
    }

    public p0.d e() {
        return this.f8373b;
    }

    c1.d f() {
        return this.f8380i;
    }

    public Context g() {
        return this.f8376e.getBaseContext();
    }

    e h() {
        return this.f8376e;
    }

    public h i() {
        return this.f8377f;
    }

    public l j() {
        return this.f8379h;
    }

    void m(j jVar) {
        synchronized (this.f8381j) {
            try {
                if (this.f8381j.contains(jVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f8381j.add(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void n(g1.h hVar) {
        synchronized (this.f8381j) {
            try {
                Iterator it = this.f8381j.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).v(hVar)) {
                        return;
                    }
                }
                throw new IllegalStateException("Failed to remove target from managers");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(int i7) {
        j1.i.a();
        this.f8374c.a(i7);
        this.f8373b.a(i7);
        this.f8378g.a(i7);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        a();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        o(i7);
    }

    void p(j jVar) {
        synchronized (this.f8381j) {
            try {
                if (!this.f8381j.contains(jVar)) {
                    throw new IllegalStateException("Cannot register not yet registered manager");
                }
                this.f8381j.remove(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
