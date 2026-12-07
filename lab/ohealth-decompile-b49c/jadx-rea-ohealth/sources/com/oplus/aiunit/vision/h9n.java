package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/h9n;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "src", "Lcom/oplus/aiunit/vision/i9n;", "window", "", "targetW", "targetH", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/i9n;II)Landroid/graphics/Bitmap;", "Landroid/graphics/Paint;", "b", "Landroid/graphics/Paint;", "filterPaint", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class h9n {

    @NotNull
    public static final h9n a = new h9n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Paint filterPaint = new Paint(3);

    @NotNull
    public final Bitmap a(@NotNull Bitmap src, @Nullable TextureWindowState window, int targetW, int targetH) {
        float fCoerceAtLeast;
        float panY;
        float panX;
        float fCoerceAtLeast2;
        Intrinsics.checkNotNullParameter(src, "src");
        if (targetW <= 0 || targetH <= 0 || src.getWidth() <= 0 || src.getHeight() <= 0) {
            return src;
        }
        if (window == null || ic4.INSTANCE.b(window)) {
            fCoerceAtLeast = 1.0f;
            panY = 0.0f;
            panX = 0.0f;
            fCoerceAtLeast2 = 1.0f;
        } else {
            fCoerceAtLeast = RangesKt.coerceAtLeast(window.getVisibleWidth(), 1.0E-6f);
            fCoerceAtLeast2 = RangesKt.coerceAtLeast(window.getVisibleHeight(), 1.0E-6f);
            panX = window.getPanX();
            panY = window.getPanY();
        }
        float f = (((-0.5f) - panY) / fCoerceAtLeast2) + 0.5f;
        float f2 = ((0.5f - panY) / fCoerceAtLeast2) + 0.5f;
        float f3 = targetW;
        float f4 = targetH;
        RectF rectF = new RectF(((((-0.5f) - panX) / fCoerceAtLeast) + 0.5f) * f3, f * f4, (((0.5f - panX) / fCoerceAtLeast) + 0.5f) * f3, f2 * f4);
        if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(targetW, targetH, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            return bitmapCreateBitmap;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(targetW, targetH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap2).drawBitmap(src, (Rect) null, rectF, filterPaint);
        return bitmapCreateBitmap2;
    }
}
