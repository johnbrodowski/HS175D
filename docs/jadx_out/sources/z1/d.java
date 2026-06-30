package z1;

import android.os.IBinder;
import java.lang.reflect.Field;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f13251a;

    private d(Object obj) {
        this.f13251a = obj;
    }

    public static Object v0(b bVar) {
        if (bVar instanceof d) {
            return ((d) bVar).f13251a;
        }
        IBinder iBinderAsBinder = bVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i7 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i7++;
                field = field2;
            }
        }
        if (i7 != 1) {
            throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + declaredFields.length);
        }
        u1.g.j(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e8) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e8);
        } catch (NullPointerException e9) {
            throw new IllegalArgumentException("Binder object is null.", e9);
        }
    }

    public static b w0(Object obj) {
        return new d(obj);
    }
}
