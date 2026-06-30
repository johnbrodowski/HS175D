package okhttp3.internal.cache;

import g6.q;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import okhttp3.internal.cache.DiskLruCache;

/* JADX INFO: loaded from: classes.dex */
final class DiskLruCache$Editor$newSink$$inlined$synchronized$lambda$1 extends k implements Function1 {
    final /* synthetic */ int $index$inlined;
    final /* synthetic */ DiskLruCache.Editor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DiskLruCache$Editor$newSink$$inlined$synchronized$lambda$1(DiskLruCache.Editor editor, int i7) {
        super(1);
        this.this$0 = editor;
        this.$index$inlined = i7;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((IOException) obj);
        return q.f8277a;
    }

    public final void invoke(IOException it) {
        j.e(it, "it");
        synchronized (this.this$0.this$0) {
            this.this$0.detach$okhttp();
            q qVar = q.f8277a;
        }
    }
}
