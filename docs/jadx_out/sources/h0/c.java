package h0;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Constructor f8313a;

    c(Constructor constructor) {
        this.f8313a = constructor;
    }

    public Class a() {
        return this.f8313a.getDeclaringClass();
    }

    public Object b(Object... objArr) throws e {
        try {
            return this.f8313a.newInstance(objArr);
        } catch (IllegalAccessException e8) {
            throw new e("Could not instantiate instance of class: " + a().getName(), e8);
        } catch (IllegalArgumentException e9) {
            throw new e("Illegal argument(s) supplied to constructor for class: " + a().getName(), e9);
        } catch (InstantiationException e10) {
            throw new e("Could not instantiate instance of class: " + a().getName(), e10);
        } catch (InvocationTargetException e11) {
            throw new e("Exception occurred in constructor for class: " + a().getName(), e11);
        }
    }

    public void c(boolean z7) {
        this.f8313a.setAccessible(z7);
    }
}
