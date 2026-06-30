package w6;

import java.io.Serializable;
import java.util.EventListener;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c implements Serializable {
    private static final long serialVersionUID = -8017692739988399978L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f12745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a7.a f12746b = new a7.a();

    public c(Object obj) {
        this.f12745a = obj;
    }

    public void a(String str, String str2) {
        new b(this.f12745a, str, str2);
        Iterator it = this.f12746b.iterator();
        if (it.hasNext()) {
            h.c.a((EventListener) it.next());
            throw null;
        }
    }

    public void b(int i7, String str) {
        new b(this.f12745a, i7, str);
        Iterator it = this.f12746b.iterator();
        if (it.hasNext()) {
            h.c.a((EventListener) it.next());
            throw null;
        }
    }

    public int c() {
        return this.f12746b.b();
    }
}
