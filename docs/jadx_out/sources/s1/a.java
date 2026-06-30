package s1;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Status f10486a;

    public a(Status status) {
        super(status.B() + ": " + (status.C() != null ? status.C() : ""));
        this.f10486a = status;
    }
}
