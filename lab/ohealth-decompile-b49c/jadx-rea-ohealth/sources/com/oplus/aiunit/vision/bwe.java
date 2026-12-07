package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/bwe;", "", "<init>", "()V", "", "widthPx", "heightPx", "", "cornerRadiusPx", "", "oval", "inscribedCircle", "Landroid/graphics/Bitmap;", "b", "(IIFZZ)Landroid/graphics/Bitmap;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIFZZ)J", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class bwe {

    @NotNull
    public static final bwe a = new bwe();

    public final long a(int widthPx, int heightPx, float cornerRadiusPx, boolean oval, boolean inscribedCircle) {
        return (((widthPx << 42) ^ (heightPx << 21)) ^ Float.floatToIntBits(cornerRadiusPx)) ^ (oval ? 1L : inscribedCircle ? 2L : 0L);
    }

    @NotNull
    public final Bitmap b(int widthPx, int heightPx, float cornerRadiusPx, boolean oval, boolean inscribedCircle) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(widthPx, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(heightPx, 1);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        float f = iCoerceAtLeast;
        float f2 = iCoerceAtLeast2;
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        if (inscribedCircle) {
            canvas.drawCircle(f * 0.5f, f2 * 0.5f, Math.min(iCoerceAtLeast, iCoerceAtLeast2) * 0.5f, paint);
            return bitmapCreateBitmap;
        }
        if (oval) {
            canvas.drawOval(rectF, paint);
            return bitmapCreateBitmap;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(cornerRadiusPx, 0.0f);
        if (fCoerceAtLeast <= 0.0f) {
            canvas.drawRect(rectF, paint);
            return bitmapCreateBitmap;
        }
        paint.setPathEffect(new CornerPathEffect(fCoerceAtLeast));
        canvas.drawRect(rectF, paint);
        return bitmapCreateBitmap;
    }
}
