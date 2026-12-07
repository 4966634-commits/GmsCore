package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/yj8;", "Lcom/oplus/aiunit/vision/fhj;", "<init>", "()V", "Landroid/graphics/Bitmap;", "dofBitmap", "Lcom/oplus/aiunit/vision/bp5;", "result", "", "screenW", "screenH", "Lcom/oplus/aiunit/vision/v9b;", "bgMaskOpaqueBounds", "Landroid/graphics/RectF;", "timeRect", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/phj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/bp5;IILcom/oplus/aiunit/vision/v9b;Landroid/graphics/RectF;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class yj8 implements fhj {
    @Override // com.oplus.aiunit.vision.fhj
    @Nullable
    public Object a(@NotNull Bitmap bitmap, @NotNull DetectResult detectResult, int i, int i2, @Nullable MaskOpaqueBounds maskOpaqueBounds, @Nullable RectF rectF, @NotNull Continuation<? super Pair<DetectResult, SmartTransform>> continuation) {
        String widgetId = detectResult.getTemplateItem().getWidgetId();
        RectF rectFC = zj8.c(detectResult);
        if (rectFC == null) {
            yr6.a.f("GroupSmartLayoutStrategy", "group abort widgetId=" + widgetId + " reason=contour invalid");
            return TuplesKt.to(detectResult, null);
        }
        RectF rectFD = chj.d(maskOpaqueBounds, i, i2);
        SmartTransform smartTransformA = chj.a(rectFC, rectFD);
        if (smartTransformA == null) {
            yr6.a.f("GroupSmartLayoutStrategy", "group abort widgetId=" + widgetId + " reason=fitCenter null contour=" + rectFC + " limit=" + rectFD);
            return TuplesKt.to(detectResult, null);
        }
        SmartTransform smartTransformB = SmartTransform.b(smartTransformA, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, null, null, null, Boxing.boxFloat(rectFC.centerX()), Boxing.boxFloat(rectFC.centerY()), Boxing.boxFloat(smartTransformA.getScale() * 0.25f), Boxing.boxFloat(smartTransformA.getScale() * 2.0f), 511, null);
        yr6.a.d("GroupSmartLayoutStrategy", "group ok widgetId=" + widgetId + " contour=" + rectFC + " limit=(" + rectFD.left + Consistents.CONTACT_DOS + rectFD.top + Consistents.CONTACT_DOS + rectFD.right + Consistents.CONTACT_DOS + rectFD.bottom + ") scale=" + smartTransformB.getScale() + " txTy=(" + smartTransformB.getOffsetX() + Consistents.CONTACT_DOS + smartTransformB.getOffsetY() + ") subjectCenter=(" + smartTransformB.getSubjectCenterX() + Consistents.CONTACT_DOS + smartTransformB.getSubjectCenterY() + ") minMax=(" + smartTransformB.getMinScale() + Consistents.CONTACT_DOS + smartTransformB.getMaxScale() + ") cutoutForced=true");
        return TuplesKt.to(ghj.a(detectResult, smartTransformB, i, i2, Boxing.boxBoolean(true), TemplateImageItem.COOP_VIDEO_TRANSPARENT_BG), smartTransformB);
    }
}
