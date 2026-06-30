package k;

import android.opengl.GLES30;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public class i extends h implements n.f {
    @Override // n.f
    public void u(int i7, IntBuffer intBuffer) {
        GLES30.glDeleteVertexArrays(i7, intBuffer);
    }

    @Override // n.f
    public void z(int i7, IntBuffer intBuffer) {
        GLES30.glGenVertexArrays(i7, intBuffer);
    }
}
