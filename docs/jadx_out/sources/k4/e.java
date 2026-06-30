package k4;

import java.util.ArrayList;
import t4.w;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f8806b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f8807a = new ArrayList();

    public static synchronized e c() {
        try {
            if (f8806b == null) {
                f8806b = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8806b;
    }

    public void a(double d8, double d9) {
        this.f8807a.add(new w(d8, d9));
    }

    public void b() {
        this.f8807a.clear();
    }

    public ArrayList d() {
        return this.f8807a;
    }
}
