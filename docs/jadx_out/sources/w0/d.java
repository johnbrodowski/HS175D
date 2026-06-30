package w0;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class d implements l0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0.i f12548a = l0.i.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0.i f12549b = l0.i.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    private Bitmap.CompressFormat d(Bitmap bitmap, l0.j jVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) jVar.c(f12549b);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // l0.l
    public l0.c b(l0.j jVar) {
        return l0.c.TRANSFORMED;
    }

    @Override // l0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(s sVar, File file, l0.j jVar) throws Throwable {
        boolean z7;
        FileOutputStream fileOutputStream;
        Bitmap bitmap = (Bitmap) sVar.get();
        long jB = j1.d.b();
        Bitmap.CompressFormat compressFormatD = d(bitmap, jVar);
        int iIntValue = ((Integer) jVar.c(f12548a)).intValue();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e8) {
            e = e8;
        }
        try {
            bitmap.compress(compressFormatD, iIntValue, fileOutputStream);
            fileOutputStream.close();
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
            z7 = true;
        } catch (IOException e9) {
            e = e9;
            fileOutputStream2 = fileOutputStream;
            if (Log.isLoggable("BitmapEncoder", 3)) {
                Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
            }
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            z7 = false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
        if (Log.isLoggable("BitmapEncoder", 2)) {
            Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + j1.i.f(bitmap) + " in " + j1.d.a(jB));
        }
        return z7;
    }
}
