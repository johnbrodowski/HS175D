package i6;

import java.util.Comparator;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
final class f implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f8536a = new f();

    private f() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable a8, Comparable b8) {
        j.e(a8, "a");
        j.e(b8, "b");
        return b8.compareTo(a8);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return e.f8535a;
    }
}
