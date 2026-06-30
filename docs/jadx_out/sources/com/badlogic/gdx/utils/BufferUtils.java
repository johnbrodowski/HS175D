package com.badlogic.gdx.utils;

import f0.a;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class BufferUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static a f713a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static int f714b = 0;

    public static void a(float[] fArr, Buffer buffer, int i7, int i8) {
        if (buffer instanceof ByteBuffer) {
            buffer.limit(i7 << 2);
        } else if (buffer instanceof FloatBuffer) {
            buffer.limit(i7);
        }
        copyJni(fArr, buffer, i7, i8);
        buffer.position(0);
    }

    public static void b(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        synchronized (f713a) {
            if (!f713a.h(byteBuffer, true)) {
                throw new IllegalArgumentException("buffer not allocated with newUnsafeByteBuffer or already disposed");
            }
        }
        f714b -= iCapacity;
        freeMemory(byteBuffer);
    }

    public static FloatBuffer c(int i7) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i7 * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        return byteBufferAllocateDirect.asFloatBuffer();
    }

    private static native void copyJni(float[] fArr, Buffer buffer, int i7, int i8);

    public static IntBuffer d(int i7) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i7 * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        return byteBufferAllocateDirect.asIntBuffer();
    }

    public static ByteBuffer e(int i7) {
        ByteBuffer byteBufferNewDisposableByteBuffer = newDisposableByteBuffer(i7);
        byteBufferNewDisposableByteBuffer.order(ByteOrder.nativeOrder());
        f714b += i7;
        synchronized (f713a) {
            f713a.a(byteBufferNewDisposableByteBuffer);
        }
        return byteBufferNewDisposableByteBuffer;
    }

    private static native void freeMemory(ByteBuffer byteBuffer);

    private static native ByteBuffer newDisposableByteBuffer(int i7);
}
