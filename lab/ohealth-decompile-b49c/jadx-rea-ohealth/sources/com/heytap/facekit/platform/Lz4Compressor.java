package com.heytap.facekit.platform;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/heytap/facekit/platform/Lz4Compressor;", "", "<init>", "()V", "", "src", "", "acceleration", "nativeCompressFast", "([BI)[B", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Lz4Compressor {

    @NotNull
    public static final Lz4Compressor a = new Lz4Compressor();

    static {
        System.loadLibrary("facekit_lz4");
    }

    public static /* synthetic */ byte[] b(Lz4Compressor lz4Compressor, byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 10;
        }
        return lz4Compressor.a(bArr, i);
    }

    private final native byte[] nativeCompressFast(byte[] src, int acceleration);

    @NotNull
    public final byte[] a(@NotNull byte[] src, int acceleration) {
        Intrinsics.checkNotNullParameter(src, "src");
        if (acceleration < 1) {
            throw new IllegalArgumentException("lz4 acceleration must be >= 1, got " + acceleration);
        }
        if (src.length == 0) {
            return new byte[0];
        }
        byte[] bArrNativeCompressFast = nativeCompressFast(src, acceleration);
        if (bArrNativeCompressFast != null) {
            return bArrNativeCompressFast;
        }
        throw new IllegalStateException("lz4 compress failed (jni returned null)");
    }
}
