package d7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {
    public a(i iVar, d dVar, long j7, int i7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f7681a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j8 = j7 + ((long) (i7 * 8));
        this.f7679a = iVar.i(byteBufferAllocate, j8);
        this.f7680b = iVar.i(byteBufferAllocate, j8 + 4);
    }
}
