package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/zj1;", "", "<init>", "()V", "", "pixel", "", "b", "(I)Z", "Landroid/graphics/Bitmap;", "mask", "Landroid/graphics/RectF;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)Landroid/graphics/RectF;", "src", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class zj1 {

    @NotNull
    public static final zj1 a = new zj1();

    @Nullable
    public final RectF a(@NotNull Bitmap mask) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        boolean z = mask.getConfig() == Bitmap.Config.HARDWARE;
        if (z && (mask = mask.copy(Bitmap.Config.ARGB_8888, false)) == null) {
            return null;
        }
        try {
            return c(mask);
        } finally {
            if (z && !mask.isRecycled()) {
                mask.recycle();
            }
        }
    }

    public final boolean b(int pixel) {
        int i = (pixel >>> 24) & 255;
        return i > 128 && Math.max((pixel >> 16) & 255, Math.max((pixel >> 8) & 255, pixel & 255)) * i > 32640;
    }

    public final RectF c(Bitmap src) {
        int width = src.getWidth();
        int height = src.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        int[] iArr = new int[width * height];
        src.getPixels(iArr, 0, width, 0, 0, width, height);
        int i = -1;
        int i2 = -1;
        int i3 = width;
        int i4 = height;
        for (int i5 = 0; i5 < height; i5++) {
            int i6 = i5 * width;
            for (int i7 = 0; i7 < width; i7++) {
                if (b(iArr[i6 + i7])) {
                    if (i7 < i3) {
                        i3 = i7;
                    }
                    if (i5 < i4) {
                        i4 = i5;
                    }
                    if (i7 > i) {
                        i = i7;
                    }
                    if (i5 > i2) {
                        i2 = i5;
                    }
                }
            }
        }
        if (i < 0) {
            return null;
        }
        float f = width;
        float f2 = i3 / f;
        float f3 = height;
        return new RectF(f2, i4 / f3, (i + 1) / f, (i2 + 1) / f3);
    }
}
