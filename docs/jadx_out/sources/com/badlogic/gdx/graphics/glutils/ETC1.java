package com.badlogic.gdx.graphics.glutils;

import a0.d;
import com.badlogic.gdx.utils.BufferUtils;
import f0.e0;
import f0.f;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.util.zip.GZIPInputStream;
import n.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class ETC1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f674a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f675b = 36196;

    public static j a(a aVar, j.c cVar) {
        int widthPKM;
        int i7;
        int heightPKM;
        if (aVar.f()) {
            widthPKM = getWidthPKM(aVar.f678c, 0);
            heightPKM = getHeightPKM(aVar.f678c, 0);
            i7 = 16;
        } else {
            widthPKM = aVar.f676a;
            i7 = 0;
            heightPKM = aVar.f677b;
        }
        int iB = b(cVar);
        j jVar = new j(widthPKM, heightPKM, cVar);
        decodeImage(aVar.f678c, i7, jVar.m(), 0, widthPKM, heightPKM, iB);
        return jVar;
    }

    private static int b(j.c cVar) {
        if (cVar == j.c.RGB565) {
            return 2;
        }
        if (cVar == j.c.RGB888) {
            return 3;
        }
        throw new f0.j("Can only handle RGB565 or RGB888 images");
    }

    private static native void decodeImage(ByteBuffer byteBuffer, int i7, ByteBuffer byteBuffer2, int i8, int i9, int i10, int i11);

    static native int getHeightPKM(ByteBuffer byteBuffer, int i7);

    static native int getWidthPKM(ByteBuffer byteBuffer, int i7);

    static native boolean isValidPKM(ByteBuffer byteBuffer, int i7);

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ByteBuffer f678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f679d;

        public a(int i7, int i8, ByteBuffer byteBuffer, int i9) {
            this.f676a = i7;
            this.f677b = i8;
            this.f678c = byteBuffer;
            this.f679d = i9;
            e();
        }

        private void e() {
            if (d.c(this.f676a) && d.c(this.f677b)) {
                return;
            }
            System.out.println("ETC1Data warning: non-power-of-two ETC1 textures may crash the driver of PowerVR GPUs");
        }

        @Override // f0.f
        public void dispose() {
            BufferUtils.b(this.f678c);
        }

        public boolean f() {
            return this.f679d == 16;
        }

        public String toString() {
            if (!f()) {
                return "raw [" + this.f676a + "x" + this.f677b + "], compressed: " + (this.f678c.capacity() - ETC1.f674a);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(ETC1.isValidPKM(this.f678c, 0) ? "valid" : "invalid");
            sb.append(" pkm [");
            sb.append(ETC1.getWidthPKM(this.f678c, 0));
            sb.append("x");
            sb.append(ETC1.getHeightPKM(this.f678c, 0));
            sb.append("], compressed: ");
            sb.append(this.f678c.capacity() - ETC1.f674a);
            return sb.toString();
        }

        public a(m.a aVar) throws Throwable {
            DataInputStream dataInputStream;
            byte[] bArr = new byte[10240];
            DataInputStream dataInputStream2 = null;
            try {
                try {
                    dataInputStream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(aVar.m())));
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f678c = BufferUtils.e(dataInputStream.readInt());
                while (true) {
                    int i7 = dataInputStream.read(bArr);
                    if (i7 != -1) {
                        this.f678c.put(bArr, 0, i7);
                    } else {
                        this.f678c.position(0);
                        ByteBuffer byteBuffer = this.f678c;
                        byteBuffer.limit(byteBuffer.capacity());
                        e0.a(dataInputStream);
                        this.f676a = ETC1.getWidthPKM(this.f678c, 0);
                        this.f677b = ETC1.getHeightPKM(this.f678c, 0);
                        int i8 = ETC1.f674a;
                        this.f679d = i8;
                        this.f678c.position(i8);
                        e();
                        return;
                    }
                }
            } catch (Exception e9) {
                e = e9;
                dataInputStream2 = dataInputStream;
                throw new f0.j("Couldn't load pkm file '" + aVar + "'", e);
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                e0.a(dataInputStream2);
                throw th;
            }
        }
    }
}
