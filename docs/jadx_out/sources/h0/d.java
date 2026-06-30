package h0;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f8314a;

    d(Field field) {
        this.f8314a = field;
    }

    public Object a(Object obj) throws e {
        try {
            return this.f8314a.get(obj);
        } catch (IllegalAccessException e8) {
            throw new e("Illegal access to field: " + d(), e8);
        } catch (IllegalArgumentException e9) {
            throw new e("Object is not an instance of " + b(), e9);
        }
    }

    public Class b() {
        return this.f8314a.getDeclaringClass();
    }

    public Class c(int i7) {
        Type genericType = this.f8314a.getGenericType();
        if (!(genericType instanceof ParameterizedType)) {
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
        if (actualTypeArguments.length - 1 < i7) {
            return null;
        }
        Type type = actualTypeArguments[i7];
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (!(type instanceof GenericArrayType)) {
            return null;
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        if (genericComponentType instanceof Class) {
            return a.a((Class) genericComponentType, 0).getClass();
        }
        return null;
    }

    public String d() {
        return this.f8314a.getName();
    }

    public Class e() {
        return this.f8314a.getType();
    }

    public boolean f() {
        return this.f8314a.isAccessible();
    }

    public boolean g(Class cls) {
        return this.f8314a.isAnnotationPresent(cls);
    }

    public boolean h() {
        return Modifier.isStatic(this.f8314a.getModifiers());
    }

    public boolean i() {
        return this.f8314a.isSynthetic();
    }

    public boolean j() {
        return Modifier.isTransient(this.f8314a.getModifiers());
    }

    public void k(Object obj, Object obj2) throws e {
        try {
            this.f8314a.set(obj, obj2);
        } catch (IllegalAccessException e8) {
            throw new e("Illegal access to field: " + d(), e8);
        } catch (IllegalArgumentException e9) {
            throw new e("Argument not valid for field: " + d(), e9);
        }
    }

    public void l(boolean z7) {
        this.f8314a.setAccessible(z7);
    }
}
