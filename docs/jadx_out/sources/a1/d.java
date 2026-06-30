package a1;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import l0.j;
import l0.l;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class d implements l {
    @Override // l0.l
    public l0.c b(j jVar) {
        return l0.c.SOURCE;
    }

    @Override // l0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(s sVar, File file, j jVar) throws Throwable {
        try {
            j1.a.d(((c) sVar.get()).b(), file);
            return true;
        } catch (IOException e8) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e8);
            }
            return false;
        }
    }
}
