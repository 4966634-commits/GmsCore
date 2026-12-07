package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import com.oplus.aiunit.vision.f31;
import com.oplus.aiunit.vision.g31;
import com.oplus.aiunit.vision.i8r;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class BarhopperV3 implements Closeable, AutoCloseable {
    public static final String j = "BarhopperV3";
    public long i;

    public BarhopperV3() {
        System.loadLibrary("barhopper_v3");
    }

    public static f31 S(byte[] bArr) {
        bArr.getClass();
        try {
            return f31.D(bArr, i8r.a());
        } catch (zzer e) {
            throw new IllegalStateException("Received unexpected BarhopperResponse buffer: {0}", e);
        }
    }

    private native void closeNative(long j2);

    private native long createNativeWithClientOptions(byte[] bArr);

    private native byte[] recognizeBitmapNative(long j2, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native byte[] recognizeBufferNative(long j2, int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeNative(long j2, int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions);

    @NonNull
    public f31 B(int i, int i2, @NonNull byte[] bArr, @NonNull RecognitionOptions recognitionOptions) {
        long j2 = this.i;
        if (j2 != 0) {
            return S(recognizeNative(j2, i, i2, bArr, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    @NonNull
    public f31 C(@NonNull Bitmap bitmap, @NonNull RecognitionOptions recognitionOptions) {
        if (this.i == 0) {
            throw new IllegalStateException("Native pointer does not exist.");
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            Log.d(j, "Input bitmap config is not ARGB_8888. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig())));
            bitmap = bitmap.copy(config2, bitmap.isMutable());
        }
        return S(recognizeBitmapNative(this.i, bitmap, recognitionOptions));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j2 = this.i;
        if (j2 != 0) {
            closeNative(j2);
            this.i = 0L;
        }
    }

    public void h(@NonNull g31 g31Var) {
        if (this.i != 0) {
            Log.w(j, "Native pointer already exists.");
            return;
        }
        long jCreateNativeWithClientOptions = createNativeWithClientOptions(g31Var.e());
        this.i = jCreateNativeWithClientOptions;
        if (jCreateNativeWithClientOptions == 0) {
            throw new IllegalArgumentException("Failed to create native pointer with client options.");
        }
    }

    @NonNull
    public f31 v(int i, int i2, @NonNull ByteBuffer byteBuffer, @NonNull RecognitionOptions recognitionOptions) {
        long j2 = this.i;
        if (j2 != 0) {
            return S(recognizeBufferNative(j2, i, i2, byteBuffer, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }
}
