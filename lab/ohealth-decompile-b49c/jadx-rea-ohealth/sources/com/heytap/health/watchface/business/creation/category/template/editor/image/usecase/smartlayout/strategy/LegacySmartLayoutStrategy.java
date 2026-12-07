package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.strategy;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.SmartLayoutEngine;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import com.oplus.aiunit.vision.SmartTransform;
import com.oplus.aiunit.vision.fhj;
import com.oplus.aiunit.vision.ghj;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JR\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/strategy/LegacySmartLayoutStrategy;", "Lcom/oplus/aiunit/vision/fhj;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutEngine;", "smartLayoutEngine", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutEngine;)V", "Landroid/graphics/Bitmap;", "dofBitmap", "Lcom/oplus/aiunit/vision/bp5;", "result", "", "screenW", "screenH", "Lcom/oplus/aiunit/vision/v9b;", "bgMaskOpaqueBounds", "Landroid/graphics/RectF;", "timeRect", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/phj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/bp5;IILcom/oplus/aiunit/vision/v9b;Landroid/graphics/RectF;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutEngine;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class LegacySmartLayoutStrategy implements fhj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SmartLayoutEngine smartLayoutEngine;

    public LegacySmartLayoutStrategy(@NotNull SmartLayoutEngine smartLayoutEngine) {
        Intrinsics.checkNotNullParameter(smartLayoutEngine, "smartLayoutEngine");
        this.smartLayoutEngine = smartLayoutEngine;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // com.oplus.aiunit.vision.fhj
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Bitmap bitmap, @NotNull DetectResult detectResult, int i, int i2, @Nullable MaskOpaqueBounds maskOpaqueBounds, @Nullable RectF rectF, @NotNull Continuation<? super Pair<DetectResult, SmartTransform>> continuation) {
        LegacySmartLayoutStrategy$apply$1 legacySmartLayoutStrategy$apply$1;
        String widgetId;
        DetectResult detectResult2;
        Object objB;
        int i3 = i;
        int i4 = i2;
        if (continuation instanceof LegacySmartLayoutStrategy$apply$1) {
            legacySmartLayoutStrategy$apply$1 = (LegacySmartLayoutStrategy$apply$1) continuation;
            int i5 = legacySmartLayoutStrategy$apply$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                legacySmartLayoutStrategy$apply$1.label = i5 - Integer.MIN_VALUE;
            } else {
                legacySmartLayoutStrategy$apply$1 = new LegacySmartLayoutStrategy$apply$1(this, continuation);
            }
        }
        LegacySmartLayoutStrategy$apply$1 legacySmartLayoutStrategy$apply$12 = legacySmartLayoutStrategy$apply$1;
        Object obj = legacySmartLayoutStrategy$apply$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = legacySmartLayoutStrategy$apply$12.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            widgetId = detectResult.getTemplateItem().getWidgetId();
            legacySmartLayoutStrategy$apply$12.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
            detectResult2 = detectResult;
            legacySmartLayoutStrategy$apply$12.L$1 = detectResult2;
            legacySmartLayoutStrategy$apply$12.L$2 = SpillingKt.nullOutSpilledVariable(maskOpaqueBounds);
            legacySmartLayoutStrategy$apply$12.L$3 = SpillingKt.nullOutSpilledVariable(rectF);
            legacySmartLayoutStrategy$apply$12.L$4 = widgetId;
            legacySmartLayoutStrategy$apply$12.I$0 = i3;
            legacySmartLayoutStrategy$apply$12.I$1 = i4;
            legacySmartLayoutStrategy$apply$12.label = 1;
            objB = SmartLayoutEngine.b(this.smartLayoutEngine, bitmap, i3, i4, null, maskOpaqueBounds, rectF, legacySmartLayoutStrategy$apply$12, 8, null);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i7 = legacySmartLayoutStrategy$apply$12.I$1;
            i3 = legacySmartLayoutStrategy$apply$12.I$0;
            String str = (String) legacySmartLayoutStrategy$apply$12.L$4;
            DetectResult detectResult3 = (DetectResult) legacySmartLayoutStrategy$apply$12.L$1;
            ResultKt.throwOnFailure(obj);
            objB = obj;
            widgetId = str;
            i4 = i7;
            detectResult2 = detectResult3;
        }
        SmartTransform smartTransform = (SmartTransform) objB;
        if (smartTransform == null) {
            yr6.a.f("LegacySmartLayoutStrategy", "legacy compute null widgetId=" + widgetId);
            return TuplesKt.to(detectResult2, null);
        }
        yr6.a.d("LegacySmartLayoutStrategy", "legacy ok widgetId=" + widgetId + " scale=" + smartTransform.getScale() + " txTy=(" + smartTransform.getOffsetX() + Consistents.CONTACT_DOS + smartTransform.getOffsetY() + ") timeSide=" + smartTransform.getTimeSide());
        return TuplesKt.to(ghj.b(detectResult2, smartTransform, i3, i4, null, null, 48, null), smartTransform);
    }

    public /* synthetic */ LegacySmartLayoutStrategy(SmartLayoutEngine smartLayoutEngine, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new SmartLayoutEngine(null, 1, null) : smartLayoutEngine);
    }
}
