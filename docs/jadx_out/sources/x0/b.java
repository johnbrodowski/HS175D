package x0;

import j1.h;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class b implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f12788a;

    public b(byte[] bArr) {
        this.f12788a = (byte[]) h.d(bArr);
    }

    @Override // o0.s
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f12788a;
    }

    @Override // o0.s
    public int b() {
        return this.f12788a.length;
    }

    @Override // o0.s
    public Class c() {
        return byte[].class;
    }

    @Override // o0.s
    public void recycle() {
    }
}
