package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes.dex */
public final class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f8839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8840b;

    public o(Class jClass, String moduleName) {
        j.e(jClass, "jClass");
        j.e(moduleName, "moduleName");
        this.f8839a = jClass;
        this.f8840b = moduleName;
    }

    @Override // kotlin.jvm.internal.d
    public Class a() {
        return this.f8839a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof o) && j.a(a(), ((o) obj).a());
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return j.l(a().toString(), " (Kotlin reflection is not available)");
    }
}
