package okio;

import java.util.zip.Deflater;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: okio.-DeflaterSinkExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class DeflaterSinkExtensions {
    public static final DeflaterSink deflate(Sink deflate, Deflater deflater) {
        j.e(deflate, "$this$deflate");
        j.e(deflater, "deflater");
        return new DeflaterSink(deflate, deflater);
    }

    public static /* synthetic */ DeflaterSink deflate$default(Sink deflate, Deflater deflater, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            deflater = new Deflater();
        }
        j.e(deflate, "$this$deflate");
        j.e(deflater, "deflater");
        return new DeflaterSink(deflate, deflater);
    }
}
