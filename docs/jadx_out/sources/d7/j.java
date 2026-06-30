package d7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class j extends e {
    public j(i iVar, d dVar, long j7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f7681a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j8 = dVar.f7683c + (j7 * ((long) dVar.f7685e));
        this.f7690a = iVar.i(byteBufferAllocate, j8);
        this.f7691b = iVar.i(byteBufferAllocate, 4 + j8);
        this.f7692c = iVar.i(byteBufferAllocate, 8 + j8);
        this.f7693d = iVar.i(byteBufferAllocate, j8 + 20);
    }
}
