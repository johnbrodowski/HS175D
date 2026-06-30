package s2;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f10488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0131a f10489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10490c;

    /* JADX INFO: renamed from: s2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0131a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0131a interfaceC0131a, Typeface typeface) {
        this.f10488a = typeface;
        this.f10489b = interfaceC0131a;
    }

    private void d(Typeface typeface) {
        if (this.f10490c) {
            return;
        }
        this.f10489b.a(typeface);
    }

    @Override // s2.f
    public void a(int i7) {
        d(this.f10488a);
    }

    @Override // s2.f
    public void b(Typeface typeface, boolean z7) {
        d(typeface);
    }

    public void c() {
        this.f10490c = true;
    }
}
