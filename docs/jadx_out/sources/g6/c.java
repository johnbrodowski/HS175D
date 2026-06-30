package g6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8268a;

    public c(Object obj) {
        this.f8268a = obj;
    }

    @Override // g6.f
    public Object getValue() {
        return this.f8268a;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
