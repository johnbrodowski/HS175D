package d7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class g extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f7695j;

    public g(boolean z7, i iVar) {
        this.f7681a = z7;
        this.f7695j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z7 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f7682b = iVar.f(byteBufferAllocate, 16L);
        this.f7683c = iVar.i(byteBufferAllocate, 28L);
        this.f7684d = iVar.i(byteBufferAllocate, 32L);
        this.f7685e = iVar.f(byteBufferAllocate, 42L);
        this.f7686f = iVar.f(byteBufferAllocate, 44L);
        this.f7687g = iVar.f(byteBufferAllocate, 46L);
        this.f7688h = iVar.f(byteBufferAllocate, 48L);
        this.f7689i = iVar.f(byteBufferAllocate, 50L);
    }

    @Override // d7.d
    public c a(long j7, int i7) {
        return new a(this.f7695j, this, j7, i7);
    }

    @Override // d7.d
    public e b(long j7) {
        return new j(this.f7695j, this, j7);
    }

    @Override // d7.d
    public f c(int i7) {
        return new l(this.f7695j, this, i7);
    }
}
