package u1;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Intent f12259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Activity f12260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f12261c;

    j(Intent intent, Activity activity, int i7) {
        this.f12259a = intent;
        this.f12260b = activity;
        this.f12261c = i7;
    }

    @Override // u1.c
    public final void b() {
        Intent intent = this.f12259a;
        if (intent != null) {
            this.f12260b.startActivityForResult(intent, this.f12261c);
        }
    }
}
