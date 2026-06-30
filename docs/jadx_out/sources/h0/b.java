package h0;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static Class a(String str) throws e {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e8) {
            throw new e("Class not found: " + str, e8);
        }
    }

    public static c b(Class cls, Class... clsArr) throws e {
        try {
            return new c(cls.getDeclaredConstructor(clsArr));
        } catch (NoSuchMethodException e8) {
            throw new e("Constructor not found for class: " + cls.getName(), e8);
        } catch (SecurityException e9) {
            throw new e("Security violation while getting constructor for class: " + cls.getName(), e9);
        }
    }

    public static d[] c(Class cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        d[] dVarArr = new d[declaredFields.length];
        int length = declaredFields.length;
        for (int i7 = 0; i7 < length; i7++) {
            dVarArr[i7] = new d(declaredFields[i7]);
        }
        return dVarArr;
    }

    public static String d(Class cls) {
        return cls.getSimpleName();
    }

    public static boolean e(Class cls, Class cls2) {
        return cls.isAssignableFrom(cls2);
    }

    public static boolean f(Class cls) {
        return cls.isMemberClass();
    }

    public static boolean g(Class cls) {
        return Modifier.isStatic(cls.getModifiers());
    }

    public static Object h(Class cls) throws e {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e8) {
            throw new e("Could not instantiate instance of class: " + cls.getName(), e8);
        } catch (InstantiationException e9) {
            throw new e("Could not instantiate instance of class: " + cls.getName(), e9);
        }
    }
}
