package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.ImageDetectPipelineUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.ImageDetectPipelineResult;
import com.oplus.aiunit.vision.SLReq;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.SmartTransform;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.xea;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutCalculate;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/tmh;", "Lcom/oplus/aiunit/vision/umh;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ImageDetectPipelineUseCase;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ImageDetectPipelineUseCase;", "imageDetectPipelineUseCase", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SmartLayoutCalculate implements xea<SLReq, SLRsp> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ImageDetectPipelineUseCase imageDetectPipelineUseCase = new ImageDetectPipelineUseCase();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull xea.a<SLReq, SLRsp> aVar, @NotNull Continuation<? super SLRsp> continuation) {
        SmartLayoutCalculate$intercept$1 smartLayoutCalculate$intercept$1;
        xea.a aVar2;
        SLReq sLReq;
        nsh nshVar;
        if (continuation instanceof SmartLayoutCalculate$intercept$1) {
            smartLayoutCalculate$intercept$1 = (SmartLayoutCalculate$intercept$1) continuation;
            int i = smartLayoutCalculate$intercept$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                smartLayoutCalculate$intercept$1.label = i - Integer.MIN_VALUE;
            } else {
                smartLayoutCalculate$intercept$1 = new SmartLayoutCalculate$intercept$1(this, continuation);
            }
        }
        Object obj = smartLayoutCalculate$intercept$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = smartLayoutCalculate$intercept$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            SLReq sLReq2 = (SLReq) aVar.request();
            nsh nshVarD = osh.d(sLReq2.getRootDir(), sLReq2.getImageItem().getWidgetId());
            ImageDetectPipelineUseCase imageDetectPipelineUseCase = this.imageDetectPipelineUseCase;
            TemplateImageItem imageItem = sLReq2.getImageItem();
            boolean isNewImage = sLReq2.getIsNewImage();
            Proto.DeviceInfo deviceInfo = sLReq2.getDeviceInfo();
            String absolutePath = nshVarD.getRoot().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            DetectRequest detectRequest = new DetectRequest(imageItem, isNewImage, nshVarD, deviceInfo, absolutePath, sLReq2.getMatchedTimeRect(), sLReq2.getMattingKey());
            aVar2 = aVar;
            smartLayoutCalculate$intercept$1.L$0 = aVar2;
            smartLayoutCalculate$intercept$1.L$1 = sLReq2;
            smartLayoutCalculate$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(nshVarD);
            smartLayoutCalculate$intercept$1.label = 1;
            Object objL = imageDetectPipelineUseCase.l(detectRequest, smartLayoutCalculate$intercept$1);
            if (objL != coroutine_suspended) {
                sLReq = sLReq2;
                obj = objL;
                nshVar = nshVarD;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        nshVar = (nsh) smartLayoutCalculate$intercept$1.L$2;
        SLReq sLReq3 = (SLReq) smartLayoutCalculate$intercept$1.L$1;
        aVar2 = (xea.a) smartLayoutCalculate$intercept$1.L$0;
        ResultKt.throwOnFailure(obj);
        sLReq = sLReq3;
        ImageDetectPipelineResult imageDetectPipelineResult = (ImageDetectPipelineResult) obj;
        this.imageDetectPipelineUseCase.q();
        TemplateImageItem templateItem = imageDetectPipelineResult.getDetectResult().getTemplateItem();
        DetectResult detectResult = imageDetectPipelineResult.getDetectResult();
        SmartTransform smartLayoutDebug = imageDetectPipelineResult.getSmartLayoutDebug();
        SLReq sLReqB = SLReq.b(sLReq, templateItem, null, null, null, false, detectResult, smartLayoutDebug != null ? smartLayoutDebug.getTimeSide() : null, null, null, null, 926, null);
        smartLayoutCalculate$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
        smartLayoutCalculate$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(sLReq);
        smartLayoutCalculate$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(nshVar);
        smartLayoutCalculate$intercept$1.L$3 = SpillingKt.nullOutSpilledVariable(imageDetectPipelineResult);
        smartLayoutCalculate$intercept$1.label = 2;
        Object objA = aVar2.a(sLReqB, smartLayoutCalculate$intercept$1);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
