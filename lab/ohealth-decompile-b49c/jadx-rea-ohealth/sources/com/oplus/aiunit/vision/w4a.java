package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/w4a;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "source", "", "contentScale", "contentTranslateX", "contentTranslateY", "mask", "b", "(Landroid/graphics/Bitmap;FFFLandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "e", "image1", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "aligned", "c", "Landroid/graphics/RectF;", "f", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/RectF;", "g", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "bitmap", "", "d", "(Landroid/graphics/Bitmap;)V", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "bitmapPaint", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class w4a {

    @NotNull
    public static final w4a a = new w4a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Paint bitmapPaint = new Paint(3);
    public static final int c = 8;

    public final Bitmap a(Bitmap image1, Bitmap mask) {
        if (mask == null || mask.isRecycled() || mask.getWidth() <= 0 || mask.getHeight() <= 0) {
            return image1;
        }
        int width = mask.getWidth();
        int height = mask.getHeight();
        if (image1.getWidth() == width && image1.getHeight() == height) {
            return image1;
        }
        float f = width;
        float f2 = height;
        float fMax = Math.max(f / image1.getWidth(), f2 / image1.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setHasAlpha(true);
        bitmapCreateBitmap.eraseColor(0);
        Matrix matrix = new Matrix();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate((f - (image1.getWidth() * fMax)) / 2.0f, (f2 - (image1.getHeight() * fMax)) / 2.0f);
        new Canvas(bitmapCreateBitmap).drawBitmap(image1, matrix, bitmapPaint);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap b(@NotNull Bitmap source, float contentScale, float contentTranslateX, float contentTranslateY, @Nullable Bitmap mask) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.isRecycled() || source.getWidth() <= 0 || source.getHeight() <= 0) {
            return null;
        }
        Bitmap bitmapE = e(source, contentScale, contentTranslateX, contentTranslateY, mask);
        try {
            Bitmap bitmapA = a(bitmapE, mask);
            try {
                Bitmap bitmapC = c(bitmapA, mask);
                try {
                    Bitmap bitmapG = g(bitmapC);
                    if (bitmapC != bitmapA) {
                        d(bitmapC);
                    }
                    if (bitmapA != bitmapE) {
                        d(bitmapA);
                    }
                    d(bitmapE);
                    return bitmapG;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            d(bitmapE);
            throw th;
        }
    }

    public final Bitmap c(Bitmap aligned, Bitmap mask) {
        RectF rectFF = f(aligned, mask);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, MathKt.roundToInt(rectFF.width())), Math.max(1, MathKt.roundToInt(rectFF.height())), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setHasAlpha(true);
        bitmapCreateBitmap.eraseColor(0);
        Matrix matrix = new Matrix();
        matrix.postTranslate(-rectFF.left, -rectFF.top);
        new Canvas(bitmapCreateBitmap).drawBitmap(aligned, matrix, bitmapPaint);
        return bitmapCreateBitmap;
    }

    public final void d(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public final Bitmap e(Bitmap source, float contentScale, float contentTranslateX, float contentTranslateY, Bitmap mask) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(source.getWidth(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(source.getHeight(), 1);
        boolean z = mask != null && !mask.isRecycled() && mask.getWidth() > 0 && mask.getHeight() > 0;
        if (z) {
            iCoerceAtLeast = mask.getWidth();
        }
        if (z) {
            iCoerceAtLeast2 = mask.getHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setHasAlpha(true);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postScale(contentScale, contentScale);
        matrix.postTranslate(contentTranslateX, contentTranslateY);
        canvas.drawBitmap(source, matrix, bitmapPaint);
        return bitmapCreateBitmap;
    }

    public final RectF f(Bitmap aligned, Bitmap mask) {
        RectF rect;
        if (mask == null || mask.isRecycled()) {
            return new RectF(0.0f, 0.0f, aligned.getWidth(), aligned.getHeight());
        }
        MaskOpaqueBounds maskOpaqueBoundsA = y9b.a.a(mask);
        return (maskOpaqueBoundsA == null || (rect = maskOpaqueBoundsA.getRect()) == null) ? new RectF(0.0f, 0.0f, mask.getWidth(), mask.getHeight()) : rect;
    }

    public final Bitmap g(Bitmap source) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(source.getWidth(), 1);
        int iCoerceAtMost = RangesKt.coerceAtMost(Math.max(1, MathKt.roundToInt((iCoerceAtLeast / 140.0f) * 64.0f)), RangesKt.coerceAtLeast(source.getHeight(), 1));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtMost, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setHasAlpha(true);
        bitmapCreateBitmap.eraseColor(0);
        Rect rect = new Rect(0, 0, iCoerceAtLeast, iCoerceAtMost);
        new Canvas(bitmapCreateBitmap).drawBitmap(source, rect, rect, bitmapPaint);
        return bitmapCreateBitmap;
    }
}
