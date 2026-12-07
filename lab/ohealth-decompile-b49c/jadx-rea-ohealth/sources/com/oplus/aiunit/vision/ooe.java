package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/ooe;", "", "<init>", "()V", "", "rgba8888", "", "tintArgb", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([BI)[B", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ooe {

    @NotNull
    public static final ooe a = new ooe();

    @NotNull
    public final byte[] a(@NotNull byte[] rgba8888, int tintArgb) {
        Intrinsics.checkNotNullParameter(rgba8888, "rgba8888");
        if (tintArgb == 0) {
            byte[] bArrCopyOf = Arrays.copyOf(rgba8888, rgba8888.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
            return bArrCopyOf;
        }
        if (rgba8888.length % 4 != 0) {
            throw new IllegalArgumentException("PixelTint: RGBA8888 缓冲长度须为 4 的倍数，实际=" + rgba8888.length);
        }
        int i = (tintArgb >>> 16) & 255;
        int i2 = (tintArgb >>> 8) & 255;
        int i3 = tintArgb & 255;
        byte[] bArrCopyOf2 = Arrays.copyOf(rgba8888, rgba8888.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(this, size)");
        for (int i4 = 0; i4 < bArrCopyOf2.length; i4 += 4) {
            int i5 = bArrCopyOf2[i4] & 255;
            int i6 = i4 + 1;
            int i7 = bArrCopyOf2[i6] & 255;
            int i8 = i4 + 2;
            int i9 = bArrCopyOf2[i8] & 255;
            if (i5 == i7 && i7 == i9 && i5 > 0) {
                bArrCopyOf2[i4] = (byte) ((i5 * i) / 255);
                bArrCopyOf2[i6] = (byte) ((i7 * i2) / 255);
                bArrCopyOf2[i8] = (byte) ((i9 * i3) / 255);
            }
        }
        return bArrCopyOf2;
    }
}
