package okio;

import java.util.zip.Inflater;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: okio.-InflaterSourceExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class InflaterSourceExtensions {
    public static final InflaterSource inflate(Source inflate, Inflater inflater) {
        j.e(inflate, "$this$inflate");
        j.e(inflater, "inflater");
        return new InflaterSource(inflate, inflater);
    }

    public static /* synthetic */ InflaterSource inflate$default(Source inflate, Inflater inflater, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            inflater = new Inflater();
        }
        j.e(inflate, "$this$inflate");
        j.e(inflater, "inflater");
        return new InflaterSource(inflate, inflater);
    }
}
