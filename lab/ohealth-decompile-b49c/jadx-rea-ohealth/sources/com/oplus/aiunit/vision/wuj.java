package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/wyh;", "request", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/wyh;)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class wuj {
    @NotNull
    public static final Bitmap a(@NotNull Bitmap bitmap, @NotNull SegmentRequest request) {
        Bitmap bitmapA;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(request, "request");
        Integer cropHeightPx = request.getCropHeightPx();
        if (cropHeightPx != null && cropHeightPx.intValue() > 0) {
            bitmapA = ab7.a.b(bitmap, cropHeightPx.intValue());
        } else {
            if (!request.getTrimBottomTransparentRows()) {
                return bitmap;
            }
            bitmapA = ab7.a.a(bitmap);
        }
        if (bitmapA != bitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapA;
    }
}
