package i0;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f8395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f8396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g1.e f8397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f1.d f8398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o0.i f8399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ComponentCallbacks2 f8400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f8401g;

    public e(Context context, h hVar, g1.e eVar, f1.d dVar, o0.i iVar, ComponentCallbacks2 componentCallbacks2, int i7) {
        super(context.getApplicationContext());
        this.f8396b = hVar;
        this.f8397c = eVar;
        this.f8398d = dVar;
        this.f8399e = iVar;
        this.f8400f = componentCallbacks2;
        this.f8401g = i7;
        this.f8395a = new Handler(Looper.getMainLooper());
    }

    public g1.h a(ImageView imageView, Class cls) {
        return this.f8397c.a(imageView, cls);
    }

    public f1.d b() {
        return this.f8398d;
    }

    public o0.i c() {
        return this.f8399e;
    }

    public int d() {
        return this.f8401g;
    }

    public h e() {
        return this.f8396b;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f8400f.onConfigurationChanged(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f8400f.onLowMemory();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        this.f8400f.onTrimMemory(i7);
    }
}
