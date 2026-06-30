package l0;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface f {

    public enum a {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f8880a;

        a(boolean z7) {
            this.f8880a = z7;
        }

        public boolean a() {
            return this.f8880a;
        }
    }

    a a(ByteBuffer byteBuffer);

    int b(InputStream inputStream, p0.b bVar);

    a c(InputStream inputStream);
}
