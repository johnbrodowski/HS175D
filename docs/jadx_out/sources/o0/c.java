package o0;

import java.io.File;
import q0.a;

/* JADX INFO: loaded from: classes.dex */
class c implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0.d f9602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0.j f9604c;

    c(l0.d dVar, Object obj, l0.j jVar) {
        this.f9602a = dVar;
        this.f9603b = obj;
        this.f9604c = jVar;
    }

    @Override // q0.a.b
    public boolean a(File file) {
        return this.f9602a.a(this.f9603b, file, this.f9604c);
    }
}
