package s1;

import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: classes.dex */
public final class d extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Feature f10487a;

    public d(Feature feature) {
        this.f10487a = feature;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f10487a));
    }
}
