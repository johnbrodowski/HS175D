package u4;

import android.os.Bundle;
import java.lang.reflect.Field;
import u4.a;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.InterfaceC0156a f12318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12319b;

    private boolean c() {
        return this.f12319b != null && this.f12318a == null;
    }

    public a.InterfaceC0156a a() {
        return this.f12318a;
    }

    public void b(Bundle bundle) {
        if (bundle != null) {
            this.f12319b = bundle.getString("key");
        }
    }

    public void d(Object obj) {
        if (obj != null && c()) {
            if ((obj instanceof a.InterfaceC0156a) && obj.getClass().getName().equals(this.f12319b)) {
                f((a.InterfaceC0156a) obj);
                return;
            }
            for (Field field : obj.getClass().getDeclaredFields()) {
                try {
                    Object obj2 = field.get(obj);
                    if ((obj2 instanceof a.InterfaceC0156a) && obj2.getClass().getName().equals(this.f12319b)) {
                        f((a.InterfaceC0156a) field.get(obj));
                    }
                } catch (IllegalAccessException e8) {
                    e8.printStackTrace();
                }
            }
        }
    }

    public void e(Bundle bundle) {
        if (bundle != null) {
            bundle.putString("key", this.f12319b);
        }
    }

    public void f(a.InterfaceC0156a interfaceC0156a) {
        this.f12318a = interfaceC0156a;
        this.f12319b = interfaceC0156a == null ? null : interfaceC0156a.getClass().getName();
    }
}
