package dagger.android;

import android.content.ContentProvider;
import g5.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        a.d(this);
        return true;
    }
}
