package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import android.app.Application;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.LocalMediaResolver;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.SLReq;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.jf8;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/MoveImgToEditor;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/tmh;", "Lcom/oplus/aiunit/vision/umh;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver;", "localMediaResolver", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class MoveImgToEditor implements xea<SLReq, SLRsp> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LocalMediaResolver localMediaResolver;

    public MoveImgToEditor() {
        Application applicationB = jf8.b();
        Intrinsics.checkNotNullExpressionValue(applicationB, "getApplication(...)");
        this.localMediaResolver = new LocalMediaResolver(applicationB);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull xea.a<SLReq, SLRsp> aVar, @NotNull Continuation<? super SLRsp> continuation) {
        MoveImgToEditor$intercept$1 moveImgToEditor$intercept$1;
        SLReq sLReq;
        nsh nshVar;
        xea.a aVar2;
        if (continuation instanceof MoveImgToEditor$intercept$1) {
            moveImgToEditor$intercept$1 = (MoveImgToEditor$intercept$1) continuation;
            int i = moveImgToEditor$intercept$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                moveImgToEditor$intercept$1.label = i - Integer.MIN_VALUE;
            } else {
                moveImgToEditor$intercept$1 = new MoveImgToEditor$intercept$1(this, continuation);
            }
        }
        Object obj = moveImgToEditor$intercept$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = moveImgToEditor$intercept$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            sLReq = (SLReq) aVar.request();
            nsh nshVarD = osh.d(sLReq.getRootDir(), sLReq.getImageItem().getWidgetId());
            LocalMediaResolver localMediaResolver = this.localMediaResolver;
            TemplateImageItem imageItem = sLReq.getImageItem();
            moveImgToEditor$intercept$1.L$0 = aVar;
            moveImgToEditor$intercept$1.L$1 = sLReq;
            moveImgToEditor$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(nshVarD);
            moveImgToEditor$intercept$1.label = 1;
            Object objM = localMediaResolver.m(null, imageItem, nshVarD, moveImgToEditor$intercept$1);
            if (objM != coroutine_suspended) {
                obj = objM;
                nshVar = nshVarD;
                aVar2 = aVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        nshVar = (nsh) moveImgToEditor$intercept$1.L$2;
        sLReq = (SLReq) moveImgToEditor$intercept$1.L$1;
        aVar2 = (xea.a) moveImgToEditor$intercept$1.L$0;
        ResultKt.throwOnFailure(obj);
        SLReq sLReq2 = sLReq;
        LocalMediaResolver.LocalizeResult localizeResult = (LocalMediaResolver.LocalizeResult) obj;
        if (localizeResult.getImageItem().isVideoSlot()) {
            throw new RuntimeException("no support video");
        }
        SLReq sLReqB = SLReq.b(sLReq2, localizeResult.getImageItem(), null, null, null, localizeResult.getIsNewImage(), null, null, null, null, localizeResult.getMattingKey(), 494, null);
        moveImgToEditor$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
        moveImgToEditor$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(sLReq2);
        moveImgToEditor$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(nshVar);
        moveImgToEditor$intercept$1.L$3 = SpillingKt.nullOutSpilledVariable(localizeResult);
        moveImgToEditor$intercept$1.label = 2;
        Object objA = aVar2.a(sLReqB, moveImgToEditor$intercept$1);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
