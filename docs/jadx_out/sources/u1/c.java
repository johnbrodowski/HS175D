package u1;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements DialogInterface.OnClickListener {
    public static c a(Activity activity, Intent intent, int i7) {
        return new j(intent, activity, i7);
    }

    protected abstract void b();

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i7) {
        try {
            b();
        } catch (ActivityNotFoundException e8) {
            Log.e("DialogRedirect", "Failed to start resolution intent", e8);
        } finally {
            dialogInterface.dismiss();
        }
    }
}
