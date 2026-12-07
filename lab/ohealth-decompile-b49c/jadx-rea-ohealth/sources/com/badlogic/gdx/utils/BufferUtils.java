package com.badlogic.gdx.utils;

import com.oplus.aiunit.vision.bn0;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes9.dex */
public final class BufferUtils {
    public static bn0<ByteBuffer> a = new bn0<>();
    public static int b = 0;

    public static void a(float[] fArr, Buffer buffer, int i, int i2) {
        if (buffer instanceof ByteBuffer) {
            buffer.limit(i << 2);
        } else if (buffer instanceof FloatBuffer) {
            buffer.limit(i);
        }
        copyJni(fArr, buffer, i, i2);
        buffer.position(0);
    }

    public static void b(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        synchronized (a) {
            if (!a.j(byteBuffer, true)) {
                throw new IllegalArgumentException("buffer not allocated with newUnsafeByteBuffer or already disposed");
            }
        }
        b -= iCapacity;
        freeMemory(byteBuffer);
    }

    public static long c(Buffer buffer) {
        return getBufferAddress(buffer) + buffer.position();
    }

    private static native void copyJni(float[] fArr, Buffer buffer, int i, int i2);

    public static ByteBuffer d(int i) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        return byteBufferAllocateDirect;
    }

    public static FloatBuffer e(int i) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        return byteBufferAllocateDirect.asFloatBuffer();
    }

    public static IntBuffer f(int i) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        return byteBufferAllocateDirect.asIntBuffer();
    }

    private static native void freeMemory(ByteBuffer byteBuffer);

    public static ByteBuffer g(int i) {
        ByteBuffer byteBufferNewDisposableByteBuffer = newDisposableByteBuffer(i);
        byteBufferNewDisposableByteBuffer.order(ByteOrder.nativeOrder());
        b += i;
        synchronized (a) {
            a.a(byteBufferNewDisposableByteBuffer);
        }
        return byteBufferNewDisposableByteBuffer;
    }

    private static native long getBufferAddress(Buffer buffer);

    private static native ByteBuffer newDisposableByteBuffer(int i);
}
