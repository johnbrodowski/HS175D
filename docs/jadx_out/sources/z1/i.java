package z1;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
final class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Context f13257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Intent f13258b;

    i(Context context, Intent intent) {
        this.f13257a = context;
        this.f13258b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f13257a.startActivity(this.f13258b);
        } catch (ActivityNotFoundException e8) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e8);
        }
    }
}
