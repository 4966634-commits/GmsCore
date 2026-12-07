package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/ea7;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "alphaThreshold", "sampleGrid", "", "b", "(Landroid/graphics/Bitmap;II)F", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ea7 {

    @NotNull
    public static final ea7 a = new ea7();

    public static /* synthetic */ float c(ea7 ea7Var, Bitmap bitmap, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 16;
        }
        if ((i3 & 4) != 0) {
            i2 = 32;
        }
        return ea7Var.b(bitmap, i, i2);
    }

    public final boolean a(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return c(this, bitmap, 0, 0, 6, null) < iho.a.c();
    }

    public final float b(@NotNull Bitmap bitmap, int alphaThreshold, int sampleGrid) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return 0.0f;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return 0.0f;
        }
        int iMax = Math.max(1, width / sampleGrid);
        int iMax2 = Math.max(1, height / sampleGrid);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3 += iMax2) {
            for (int i4 = 0; i4 < width; i4 += iMax) {
                i++;
                if (Color.alpha(bitmap.getPixel(i4, i3)) > alphaThreshold) {
                    i2++;
                }
            }
        }
        if (i == 0) {
            return 0.0f;
        }
        return i2 / i;
    }
}
