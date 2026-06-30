package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements t6.b, Serializable {
    public static final Object NO_RECEIVER = a.f8830a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient t6.b reflected;
    private final String signature;

    private static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f8830a = new a();

        private a() {
        }

        private Object readResolve() throws ObjectStreamException {
            return f8830a;
        }
    }

    protected c(Object obj, Class cls, String str, String str2, boolean z7) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z7;
    }

    @Override // t6.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // t6.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public t6.b compute() {
        t6.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        t6.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    protected abstract t6.b computeReflected();

    @Override // t6.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public t6.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? t.b(cls) : t.a(cls);
    }

    @Override // t6.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    protected t6.b getReflected() {
        t6.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new p6.b();
    }

    @Override // t6.b
    public t6.i getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // t6.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // t6.b
    public t6.j getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // t6.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // t6.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // t6.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // t6.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
