package d7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class m extends f {
    public m(i iVar, d dVar, int i7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.f7681a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f7694a = iVar.i(byteBufferAllocate, dVar.f7684d + ((long) (i7 * dVar.f7687g)) + 44);
    }
}
