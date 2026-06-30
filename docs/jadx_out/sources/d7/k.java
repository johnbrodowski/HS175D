package d7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class k extends e {
    public k(i iVar, d dVar, long j7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.f7681a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j8 = dVar.f7683c + (j7 * ((long) dVar.f7685e));
        this.f7690a = iVar.i(byteBufferAllocate, j8);
        this.f7691b = iVar.g(byteBufferAllocate, 8 + j8);
        this.f7692c = iVar.g(byteBufferAllocate, 16 + j8);
        this.f7693d = iVar.g(byteBufferAllocate, j8 + 40);
    }
}
