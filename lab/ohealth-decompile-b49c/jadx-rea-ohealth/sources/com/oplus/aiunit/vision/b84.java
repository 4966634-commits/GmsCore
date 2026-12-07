package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.VideoCoverStrokeMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "meta", "Lcom/oplus/aiunit/vision/i9n;", "window", "Lcom/oplus/aiunit/vision/wy0;", "bRing", "Landroid/graphics/RectF;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/wy0;)Landroid/graphics/RectF;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class b84 {
    @Nullable
    public static final RectF a(@NotNull VideoCoverStrokeMeta meta, @NotNull TextureWindowState window, @NotNull BRingLayout bRing) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(bRing, "bRing");
        int coverWidth = meta.getCoverWidth();
        int coverHeight = meta.getCoverHeight();
        if (coverWidth <= 0 || coverHeight <= 0 || meta.getBboxRight() <= meta.getBboxLeft() || meta.getBboxBottom() <= meta.getBboxTop() || window.getVisibleWidth() <= 0.0f || window.getVisibleHeight() <= 0.0f || bRing.getWidthPx() <= 0.0f || bRing.getHeightPx() <= 0.0f) {
            return null;
        }
        float f = coverWidth;
        float bboxRight = meta.getBboxRight() / f;
        float f2 = coverHeight;
        return new RectF(bRing.getLeftPx() + ((((((meta.getBboxLeft() / f) - 0.5f) - window.getPanX()) / window.getVisibleWidth()) + 0.5f) * bRing.getWidthPx()), bRing.getTopPx() + ((((((meta.getBboxTop() / f2) - 0.5f) - window.getPanY()) / window.getVisibleHeight()) + 0.5f) * bRing.getHeightPx()), bRing.getLeftPx() + (((((bboxRight - 0.5f) - window.getPanX()) / window.getVisibleWidth()) + 0.5f) * bRing.getWidthPx()), bRing.getTopPx() + ((((((meta.getBboxBottom() / f2) - 0.5f) - window.getPanY()) / window.getVisibleHeight()) + 0.5f) * bRing.getHeightPx()));
    }
}
