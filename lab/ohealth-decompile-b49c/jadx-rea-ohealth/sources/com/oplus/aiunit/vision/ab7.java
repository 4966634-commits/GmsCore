package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/ab7;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "heightPx", "b", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "row", "", "c", "([I)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ab7 {

    @NotNull
    public static final ab7 a = new ab7();

    @NotNull
    public final Bitmap a(@NotNull Bitmap bitmap) {
        int i;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            int[] iArr = new int[width];
            int i2 = height - 1;
            while (true) {
                if (-1 >= i2) {
                    i2 = -1;
                    break;
                }
                bitmap.getPixels(iArr, 0, width, 0, i2, width, 1);
                if (c(iArr)) {
                    break;
                }
                i2--;
            }
            if (i2 >= 0 && (i = i2 + 1) < height) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, i);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                return bitmapCreateBitmap;
            }
        }
        return bitmap;
    }

    @NotNull
    public final Bitmap b(@NotNull Bitmap bitmap, int heightPx) {
        int iCoerceAtMost;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0 || heightPx <= 0 || (iCoerceAtMost = RangesKt.coerceAtMost(heightPx, height)) >= height) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, iCoerceAtMost);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final boolean c(int[] row) {
        for (int i : row) {
            if ((i >>> 24) >= 1) {
                return true;
            }
        }
        return false;
    }
}
