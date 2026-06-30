package okio;

import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: okio.-GzipSourceExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class GzipSourceExtensions {
    private static final int FCOMMENT = 4;
    private static final int FEXTRA = 2;
    private static final int FHCRC = 1;
    private static final int FNAME = 3;
    private static final byte SECTION_BODY = 1;
    private static final byte SECTION_DONE = 3;
    private static final byte SECTION_HEADER = 0;
    private static final byte SECTION_TRAILER = 2;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getBit(int i7, int i8) {
        return ((i7 >> i8) & 1) == 1;
    }

    public static final GzipSource gzip(Source gzip) {
        j.e(gzip, "$this$gzip");
        return new GzipSource(gzip);
    }
}
