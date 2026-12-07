package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.material.color.DynamicColorsOptions;
import com.google.android.material.color.utilities.DynamicColor;
import com.google.android.material.color.utilities.Hct;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.android.material.color.utilities.SchemeContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/eso;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "isDark", "useIconColorBackground", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;ZZ)Ljava/lang/Integer;", "seed", "b", "(IZZ)I", "c", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"RestrictedApi"})
/* loaded from: classes2.dex */
public final class eso {

    @NotNull
    public static final eso a = new eso();

    @Nullable
    public final Integer a(@NotNull Bitmap bitmap, boolean isDark, boolean useIconColorBackground) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        Bitmap bitmapC = c(bitmap);
        try {
            Integer contentBasedSeedColor = new DynamicColorsOptions.Builder().setContentBasedSource(bitmapC).build().getContentBasedSeedColor();
            if (contentBasedSeedColor != null) {
                return Integer.valueOf(b(contentBasedSeedColor.intValue(), isDark, useIconColorBackground));
            }
            if (bitmapC != bitmap && !bitmapC.isRecycled()) {
                bitmapC.recycle();
            }
            return null;
        } finally {
            if (bitmapC != bitmap && !bitmapC.isRecycled()) {
                bitmapC.recycle();
            }
        }
    }

    public final int b(int seed, boolean isDark, boolean useIconColorBackground) {
        SchemeContent schemeContent = new SchemeContent(Hct.fromInt(seed), isDark, AudioStats.AUDIO_AMPLITUDE_NONE);
        MaterialDynamicColors materialDynamicColors = new MaterialDynamicColors();
        DynamicColor dynamicColorSecondaryContainer = useIconColorBackground ? materialDynamicColors.secondaryContainer() : materialDynamicColors.primary();
        Intrinsics.checkNotNull(dynamicColorSecondaryContainer);
        return dynamicColorSecondaryContainer.getArgb(schemeContent);
    }

    public final Bitmap c(Bitmap bitmap) {
        long width = bitmap.getWidth() * bitmap.getHeight();
        if (width <= 12544) {
            return bitmap;
        }
        double dSqrt = Math.sqrt(12544.0d / width);
        int width2 = (int) (bitmap.getWidth() * dSqrt);
        int height = (int) (bitmap.getHeight() * dSqrt);
        if (width2 == 0) {
            width2 = 1;
        }
        if (height == 0) {
            height = 1;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width2, height, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }
}
