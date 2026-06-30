package okio;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class Okio__OkioKt {
    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    public static final BufferedSource buffer(Source buffer) {
        j.e(buffer, "$this$buffer");
        return new RealBufferedSource(buffer);
    }

    public static final BufferedSink buffer(Sink buffer) {
        j.e(buffer, "$this$buffer");
        return new RealBufferedSink(buffer);
    }
}
