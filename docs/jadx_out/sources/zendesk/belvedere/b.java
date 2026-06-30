package zendesk.belvedere;

import android.graphics.BitmapFactory;
import android.util.Pair;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static Pair a(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        return Pair.create(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }
}
