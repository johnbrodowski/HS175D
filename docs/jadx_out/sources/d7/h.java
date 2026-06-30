package d7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class h extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f7696j;

    public h(boolean z7, i iVar) {
        this.f7681a = z7;
        this.f7696j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z7 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f7682b = iVar.f(byteBufferAllocate, 16L);
        this.f7683c = iVar.g(byteBufferAllocate, 32L);
        this.f7684d = iVar.g(byteBufferAllocate, 40L);
        this.f7685e = iVar.f(byteBufferAllocate, 54L);
        this.f7686f = iVar.f(byteBufferAllocate, 56L);
        this.f7687g = iVar.f(byteBufferAllocate, 58L);
        this.f7688h = iVar.f(byteBufferAllocate, 60L);
        this.f7689i = iVar.f(byteBufferAllocate, 62L);
    }

    @Override // d7.d
    public c a(long j7, int i7) {
        return new b(this.f7696j, this, j7, i7);
    }

    @Override // d7.d
    public e b(long j7) {
        return new k(this.f7696j, this, j7);
    }

    @Override // d7.d
    public f c(int i7) {
        return new m(this.f7696j, this, i7);
    }
}
