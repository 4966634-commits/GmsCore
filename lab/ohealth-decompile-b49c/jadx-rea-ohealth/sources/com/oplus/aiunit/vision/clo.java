package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.graphics.Rect;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b\u001a\u001d\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroid/graphics/Paint;", "paint", "", "str", "Landroid/graphics/Rect;", "rect", "", "b", "(Landroid/graphics/Paint;Ljava/lang/String;Landroid/graphics/Rect;)I", "c", "textPaint", "", "textCenterY", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Paint;F)F", "health_base_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class clo {
    public static final float a(@NotNull Paint textPaint, float f) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return f + ((-(fontMetrics.bottom + fontMetrics.top)) / 2);
    }

    public static final int b(@NotNull Paint paint, @NotNull String str, @NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(rect, "rect");
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    public static final int c(@NotNull Paint paint, @NotNull String str, @NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(rect, "rect");
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }
}
