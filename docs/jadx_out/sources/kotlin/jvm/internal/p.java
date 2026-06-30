package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends c implements t6.g {
    public p(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, (i7 & 1) == 1);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return getOwner().equals(pVar.getOwner()) && getName().equals(pVar.getName()) && getSignature().equals(pVar.getSignature()) && j.a(getBoundReceiver(), pVar.getBoundReceiver());
        }
        if (obj instanceof t6.g) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // t6.g
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // t6.g
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        t6.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.c
    public t6.g getReflected() {
        return (t6.g) super.getReflected();
    }
}
