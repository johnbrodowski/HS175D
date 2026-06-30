package d3;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f7227a = c.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected InputStream f7228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected OutputStream f7229c;

    public abstract boolean a();

    public abstract e3.c b();

    public boolean c() {
        return false;
    }

    public abstract int d(e3.c cVar);

    public abstract boolean e();

    public abstract boolean f(Vector vector);

    public abstract boolean g(File file, int i7, int i8, boolean z7, boolean z8, boolean z9, int i9);
}
