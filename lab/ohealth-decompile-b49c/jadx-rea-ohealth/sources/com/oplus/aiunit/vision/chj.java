package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a)\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0007\u001a!\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/v9b;", "bounds", "", "containerWidth", "containerHeight", "Landroid/graphics/RectF;", "c", "(Lcom/oplus/aiunit/vision/v9b;FF)Landroid/graphics/RectF;", "", "imageWidth", "imageHeight", "limit", "Lcom/oplus/aiunit/vision/phj;", "b", "(IILandroid/graphics/RectF;)Lcom/oplus/aiunit/vision/phj;", "bgMaskOpaqueBounds", "d", "contourBounds", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/RectF;Landroid/graphics/RectF;)Lcom/oplus/aiunit/vision/phj;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class chj {
    @Nullable
    public static final SmartTransform a(@NotNull RectF contourBounds, @NotNull RectF limit) {
        Intrinsics.checkNotNullParameter(contourBounds, "contourBounds");
        Intrinsics.checkNotNullParameter(limit, "limit");
        float fWidth = contourBounds.width();
        float fHeight = contourBounds.height();
        if (Math.abs(fWidth) <= Float.MAX_VALUE && Math.abs(fHeight) <= Float.MAX_VALUE && fWidth > 0.0f && fHeight > 0.0f) {
            float fWidth2 = limit.width();
            float fHeight2 = limit.height();
            if (Math.abs(fWidth2) <= Float.MAX_VALUE && Math.abs(fHeight2) <= Float.MAX_VALUE && fWidth2 > 0.0f && fHeight2 > 0.0f) {
                float fMin = Math.min(fWidth2 / fWidth, fHeight2 / fHeight);
                if (Math.abs(fMin) <= Float.MAX_VALUE && fMin > 0.0f) {
                    return new SmartTransform(fMin, (limit.left + ((fWidth2 - (fWidth * fMin)) / 2.0f)) - (contourBounds.left * fMin), (limit.top + ((fHeight2 - (fHeight * fMin)) / 2.0f)) - (contourBounds.top * fMin), TimeSide.TOP, fWidth2, fHeight2, new RectF(limit), null, null, null, null, null, null, 8064, null);
                }
            }
        }
        return null;
    }

    @Nullable
    public static final SmartTransform b(int i, int i2, @NotNull RectF limit) {
        Intrinsics.checkNotNullParameter(limit, "limit");
        if (i > 0 && i2 > 0) {
            float fWidth = limit.width();
            float fHeight = limit.height();
            if (Math.abs(fWidth) <= Float.MAX_VALUE && Math.abs(fHeight) <= Float.MAX_VALUE && fWidth > 0.0f && fHeight > 0.0f) {
                float f = i;
                float f2 = i2;
                float fMax = Math.max(fWidth / f, fHeight / f2);
                if (Math.abs(fMax) <= Float.MAX_VALUE && fMax > 0.0f) {
                    return new SmartTransform(fMax, limit.left + ((fWidth - (f * fMax)) / 2.0f), limit.top + ((fHeight - (f2 * fMax)) / 2.0f), TimeSide.TOP, fWidth, fHeight, new RectF(limit), null, null, null, null, null, null, 8064, null);
                }
            }
        }
        return null;
    }

    @Nullable
    public static final RectF c(@NotNull MaskOpaqueBounds bounds, float f, float f2) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (f <= 0.0f || f2 <= 0.0f || bounds.getWidth() <= 0 || bounds.getHeight() <= 0) {
            return null;
        }
        float width = f / bounds.getWidth();
        float height = f2 / bounds.getHeight();
        return new RectF(bounds.getRect().left * width, bounds.getRect().top * height, bounds.getRect().right * width, bounds.getRect().bottom * height);
    }

    @NotNull
    public static final RectF d(@Nullable MaskOpaqueBounds maskOpaqueBounds, float f, float f2) {
        RectF rectFC;
        RectF rectF = null;
        if (maskOpaqueBounds != null && (rectFC = c(maskOpaqueBounds, f, f2)) != null && Math.abs(rectFC.width()) <= Float.MAX_VALUE && Math.abs(rectFC.height()) <= Float.MAX_VALUE && rectFC.width() > 0.0f && rectFC.height() > 0.0f) {
            rectF = rectFC;
        }
        return rectF == null ? new RectF(0.0f, 0.0f, f, f2) : rectF;
    }
}
