package q0;

import java.io.File;
import q0.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements a.InterfaceC0103a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10236b;

    public interface a {
        File a();
    }

    public d(a aVar, int i7) {
        this.f10235a = i7;
        this.f10236b = aVar;
    }

    @Override // q0.a.InterfaceC0103a
    public q0.a build() {
        File fileA = this.f10236b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.mkdirs() || (fileA.exists() && fileA.isDirectory())) {
            return e.c(fileA, this.f10235a);
        }
        return null;
    }
}
