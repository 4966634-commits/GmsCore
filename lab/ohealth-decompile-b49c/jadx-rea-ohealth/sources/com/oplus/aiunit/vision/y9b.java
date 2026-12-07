package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/y9b;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "mask", "Lcom/oplus/aiunit/vision/v9b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/v9b;", "", "targetW", "targetH", "Landroid/graphics/RectF;", "b", "(Landroid/graphics/Bitmap;II)Landroid/graphics/RectF;", "bounds", "c", "(Lcom/oplus/aiunit/vision/v9b;II)Landroid/graphics/RectF;", "src", "e", "(Landroid/graphics/Bitmap;)Landroid/graphics/RectF;", "rect", "srcW", "srcH", "d", "(Landroid/graphics/RectF;IIII)Landroid/graphics/RectF;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class y9b {

    @NotNull
    public static final y9b a = new y9b();

    @Nullable
    public final MaskOpaqueBounds a(@NotNull Bitmap mask) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        boolean z = mask.getConfig() == Bitmap.Config.HARDWARE;
        if (z && (mask = mask.copy(Bitmap.Config.ARGB_8888, false)) == null) {
            return null;
        }
        try {
            int width = mask.getWidth();
            int height = mask.getHeight();
            if (width > 0 && height > 0) {
                RectF rectFE = e(mask);
                if (rectFE == null) {
                    return null;
                }
                MaskOpaqueBounds maskOpaqueBounds = new MaskOpaqueBounds(width, height, rectFE);
                if (z && !mask.isRecycled()) {
                    mask.recycle();
                }
                return maskOpaqueBounds;
            }
            if (z && !mask.isRecycled()) {
                mask.recycle();
            }
            return null;
        } finally {
            if (z && !mask.isRecycled()) {
                mask.recycle();
            }
        }
    }

    @Nullable
    public final RectF b(@NotNull Bitmap mask, int targetW, int targetH) {
        MaskOpaqueBounds maskOpaqueBoundsA;
        Intrinsics.checkNotNullParameter(mask, "mask");
        if (targetW <= 0 || targetH <= 0 || (maskOpaqueBoundsA = a(mask)) == null) {
            return null;
        }
        return c(maskOpaqueBoundsA, targetW, targetH);
    }

    @Nullable
    public final RectF c(@NotNull MaskOpaqueBounds bounds, int targetW, int targetH) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (targetW <= 0 || targetH <= 0 || bounds.getWidth() <= 0 || bounds.getHeight() <= 0) {
            return null;
        }
        return d(bounds.getRect(), bounds.getWidth(), bounds.getHeight(), targetW, targetH);
    }

    public final RectF d(RectF rect, int srcW, int srcH, int targetW, int targetH) {
        float f = targetW / srcW;
        float f2 = targetH / srcH;
        return new RectF(rect.left * f, rect.top * f2, rect.right * f, rect.bottom * f2);
    }

    public final RectF e(Bitmap src) {
        int width = src.getWidth();
        int height = src.getHeight();
        int[] iArr = new int[width * height];
        src.getPixels(iArr, 0, width, 0, 0, width, height);
        int i = -1;
        int i2 = -1;
        int i3 = width;
        int i4 = height;
        for (int i5 = 0; i5 < height; i5++) {
            int i6 = i5 * width;
            for (int i7 = 0; i7 < width; i7++) {
                if ((iArr[i6 + i7] >>> 24) > 128) {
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
        return new RectF(i3, i4, i + 1, i2 + 1);
    }
}
