package okio;

import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: okio.-GzipSinkExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class GzipSinkExtensions {
    public static final GzipSink gzip(Sink gzip) {
        j.e(gzip, "$this$gzip");
        return new GzipSink(gzip);
    }
}
