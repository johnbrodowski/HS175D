package a1;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import l0.f;
import l0.j;
import l0.k;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class i implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0.i f116d = l0.i.f("com.bumptech.glide.load.resource.gif.ByteBufferGifDecoder.DisableAnimation", Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.b f119c;

    public i(List list, k kVar, p0.b bVar) {
        this.f117a = list;
        this.f118b = kVar;
        this.f119c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i7 = inputStream.read(bArr);
                if (i7 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i7);
            }
        } catch (IOException e8) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e8);
            return null;
        }
    }

    @Override // l0.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s a(InputStream inputStream, int i7, int i8, j jVar) {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f118b.a(ByteBuffer.wrap(bArrE), i7, i8, jVar);
    }

    @Override // l0.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, j jVar) {
        return !((Boolean) jVar.c(f116d)).booleanValue() && l0.g.b(this.f117a, inputStream, this.f119c) == f.a.GIF;
    }
}
