package a1;

import android.graphics.Bitmap;
import k0.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a.InterfaceC0079a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0.d f80a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.b f81b;

    public b(p0.d dVar, p0.b bVar) {
        this.f80a = dVar;
        this.f81b = bVar;
    }

    @Override // k0.a.InterfaceC0079a
    public Bitmap a(int i7, int i8, Bitmap.Config config) {
        return this.f80a.e(i7, i8, config);
    }

    @Override // k0.a.InterfaceC0079a
    public void b(byte[] bArr) {
        p0.b bVar = this.f81b;
        if (bVar == null) {
            return;
        }
        bVar.c(bArr, byte[].class);
    }

    @Override // k0.a.InterfaceC0079a
    public byte[] c(int i7) {
        p0.b bVar = this.f81b;
        return bVar == null ? new byte[i7] : (byte[]) bVar.d(i7, byte[].class);
    }

    @Override // k0.a.InterfaceC0079a
    public void d(int[] iArr) {
        p0.b bVar = this.f81b;
        if (bVar == null) {
            return;
        }
        bVar.c(iArr, int[].class);
    }

    @Override // k0.a.InterfaceC0079a
    public int[] e(int i7) {
        p0.b bVar = this.f81b;
        return bVar == null ? new int[i7] : (int[]) bVar.d(i7, int[].class);
    }

    @Override // k0.a.InterfaceC0079a
    public void f(Bitmap bitmap) {
        this.f80a.d(bitmap);
    }
}
