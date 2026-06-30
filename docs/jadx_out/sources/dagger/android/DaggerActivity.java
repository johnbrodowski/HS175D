package dagger.android;

import android.app.Activity;
import android.os.Bundle;
import g5.a;
import g5.b;
import g5.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerActivity extends Activity implements c {
    @Override // g5.c
    public b a() {
        return null;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        a.a(this);
        super.onCreate(bundle);
    }
}
