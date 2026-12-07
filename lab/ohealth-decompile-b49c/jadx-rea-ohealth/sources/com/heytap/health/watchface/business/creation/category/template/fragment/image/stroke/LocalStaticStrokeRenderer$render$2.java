package com.heytap.health.watchface.business.creation.category.template.fragment.image.stroke;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.vya;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.stroke.LocalStaticStrokeRenderer$render$2", f = "LocalStaticStrokeRenderer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class LocalStaticStrokeRenderer$render$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateStaticStrokeClient.StrokeRenderResult>, Object> {
    final /* synthetic */ Bitmap $mattedBitmap;
    final /* synthetic */ String $outputDirPath;
    final /* synthetic */ TemplateStrokeParams $strokeParams;
    final /* synthetic */ String $widgetId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalStaticStrokeRenderer$render$2(TemplateStrokeParams templateStrokeParams, Bitmap bitmap, String str, String str2, Continuation<? super LocalStaticStrokeRenderer$render$2> continuation) {
        super(2, continuation);
        this.$strokeParams = templateStrokeParams;
        this.$mattedBitmap = bitmap;
        this.$outputDirPath = str;
        this.$widgetId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LocalStaticStrokeRenderer$render$2 localStaticStrokeRenderer$render$2 = new LocalStaticStrokeRenderer$render$2(this.$strokeParams, this.$mattedBitmap, this.$outputDirPath, this.$widgetId, continuation);
        localStaticStrokeRenderer$render$2.L$0 = obj;
        return localStaticStrokeRenderer$render$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$strokeParams.getEnabled() || this.$mattedBitmap.isRecycled()) {
            return null;
        }
        vya vyaVar = vya.a;
        float fN = vyaVar.n(this.$mattedBitmap.getWidth(), this.$strokeParams.getStrokeWidth());
        float fM = vyaVar.m(fN, this.$strokeParams.getStrokeOffset());
        int i = vyaVar.i(this.$strokeParams.getStyle());
        Bitmap bitmapH = vyaVar.h(this.$mattedBitmap, null, this.$strokeParams.getColor(), fN, i, fM, this.$strokeParams.getCapStyle());
        if (bitmapH == null) {
            return null;
        }
        String strK = vyaVar.k(bitmapH, this.$outputDirPath, this.$widgetId);
        if (strK == null) {
            if (!bitmapH.isRecycled()) {
                bitmapH.recycle();
            }
            return null;
        }
        hnp.d("strokePreview", "LocalStaticStrokeRenderer done widgetId=" + this.$widgetId + " style=" + i + " rawStyle=" + this.$strokeParams.getStyle() + " bmp=" + bitmapH.getWidth() + "x" + bitmapH.getHeight() + " path=" + strK);
        return new TemplateStaticStrokeClient.StrokeRenderResult(bitmapH, strK);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateStaticStrokeClient.StrokeRenderResult> continuation) {
        return ((LocalStaticStrokeRenderer$render$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
