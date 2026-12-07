package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.FaceQuadrant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/xd7;", "", "<init>", "()V", "Landroid/graphics/Rect;", "rect", "", "imageWidth", "imageHeight", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/FaceQuadrant;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Rect;II)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/FaceQuadrant;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class xd7 {

    @NotNull
    public static final xd7 a = new xd7();

    @NotNull
    public final FaceQuadrant a(@NotNull Rect rect, int imageWidth, int imageHeight) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        float fExactCenterX = rect.exactCenterX() / imageWidth;
        float fExactCenterY = rect.exactCenterY() / imageHeight;
        return fExactCenterX < 0.5f ? fExactCenterY < 0.5f ? FaceQuadrant.ZS : FaceQuadrant.ZX : fExactCenterY < 0.5f ? FaceQuadrant.YS : FaceQuadrant.YX;
    }
}
