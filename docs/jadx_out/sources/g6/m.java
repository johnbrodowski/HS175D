package g6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class m implements f, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q6.a f8273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f8274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f8275c;

    public m(q6.a initializer, Object obj) {
        kotlin.jvm.internal.j.e(initializer, "initializer");
        this.f8273a = initializer;
        this.f8274b = o.f8276a;
        this.f8275c = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new c(getValue());
    }

    public boolean a() {
        return this.f8274b != o.f8276a;
    }

    @Override // g6.f
    public Object getValue() {
        Object objInvoke;
        Object obj = this.f8274b;
        o oVar = o.f8276a;
        if (obj != oVar) {
            return obj;
        }
        synchronized (this.f8275c) {
            objInvoke = this.f8274b;
            if (objInvoke == oVar) {
                q6.a aVar = this.f8273a;
                kotlin.jvm.internal.j.c(aVar);
                objInvoke = aVar.invoke();
                this.f8274b = objInvoke;
                this.f8273a = null;
            }
        }
        return objInvoke;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ m(q6.a aVar, Object obj, int i7, kotlin.jvm.internal.g gVar) {
        this(aVar, (i7 & 2) != 0 ? null : obj);
    }
}
