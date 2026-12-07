package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/bp5;", "result", "", "screenW", "screenH", "Lcom/oplus/aiunit/vision/v9b;", "bgMaskOpaqueBounds", "Lcom/oplus/aiunit/vision/phj;", "b", "(Lcom/oplus/aiunit/vision/bp5;IILcom/oplus/aiunit/vision/v9b;)Lcom/oplus/aiunit/vision/phj;", "Landroid/graphics/RectF;", "c", "(Lcom/oplus/aiunit/vision/bp5;)Landroid/graphics/RectF;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class zj8 {
    @Nullable
    public static final SmartTransform b(@NotNull DetectResult result, int i, int i2, @Nullable MaskOpaqueBounds maskOpaqueBounds) {
        Intrinsics.checkNotNullParameter(result, "result");
        TemplateImageItem templateItem = result.getTemplateItem();
        String widgetId = templateItem.getWidgetId();
        RectF rectFC = c(result);
        if (rectFC == null) {
            yr6.a.f("GroupClampSmartTransform", "clampOnly abort widgetId=" + widgetId + " reason=contour invalid");
            return null;
        }
        SmartTransform smartTransformA = chj.a(rectFC, chj.d(maskOpaqueBounds, i, i2));
        boolean hasContentTransform = templateItem.getHasContentTransform();
        if (smartTransformA == null || Math.abs(smartTransformA.getScale()) > Float.MAX_VALUE || smartTransformA.getScale() <= 0.0f) {
            yr6.a.f("GroupClampSmartTransform", "clampOnly abort widgetId=" + widgetId + " reason=no baseScale");
            return null;
        }
        float scale = smartTransformA.getScale();
        SmartTransform smartTransform = hasContentTransform ? new SmartTransform(templateItem.getContentScale(), templateItem.getContentTranslateX(), templateItem.getContentTranslateY(), smartTransformA.getTimeSide(), smartTransformA.getDisplayW(), smartTransformA.getDisplayH(), smartTransformA.getDisplayAreaRect(), null, null, Float.valueOf(rectFC.centerX()), Float.valueOf(rectFC.centerY()), Float.valueOf(0.25f * scale), Float.valueOf(2.0f * scale), RendererCapabilities.DECODER_SUPPORT_MASK, null) : SmartTransform.b(smartTransformA, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, null, null, null, Float.valueOf(rectFC.centerX()), Float.valueOf(rectFC.centerY()), Float.valueOf(0.25f * scale), Float.valueOf(2.0f * scale), 511, null);
        yr6.a.d("GroupClampSmartTransform", "clampOnly ok widgetId=" + widgetId + " hasContent=" + hasContentTransform + " subjectCenter=(" + smartTransform.getSubjectCenterX() + Consistents.CONTACT_DOS + smartTransform.getSubjectCenterY() + ") minMax=(" + smartTransform.getMinScale() + Consistents.CONTACT_DOS + smartTransform.getMaxScale() + ") baseScale=" + scale);
        return smartTransform;
    }

    public static final RectF c(DetectResult detectResult) {
        Path contourPath = detectResult.getContourPath();
        if (contourPath != null && !contourPath.isEmpty()) {
            RectF rectF = new RectF();
            contourPath.computeBounds(rectF, true);
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                return rectF;
            }
        }
        return null;
    }
}
