package w6;

import java.util.EventObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends EventObject {
    private static final long serialVersionUID = 403743538418947240L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12744d;

    public b(Object obj, String str, String str2) {
        super(obj);
        this.f12741a = 0;
        this.f12743c = str2;
        this.f12742b = true;
        this.f12744d = str;
    }

    public b(Object obj, int i7, String str) {
        super(obj);
        this.f12741a = i7;
        this.f12743c = str;
        this.f12742b = false;
        this.f12744d = null;
    }
}
