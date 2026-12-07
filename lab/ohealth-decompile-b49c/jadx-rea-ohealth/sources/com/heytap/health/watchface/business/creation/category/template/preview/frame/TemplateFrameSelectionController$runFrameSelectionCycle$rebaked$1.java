package com.heytap.health.watchface.business.creation.category.template.preview.frame;

import android.content.Context;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateImageSaveRebaker;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1", f = "TemplateFrameSelectionController.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ boolean $isMultiImage;
    final /* synthetic */ TemplateImageItem $maskedItem;
    final /* synthetic */ TemplateFrameSelectionController.FrameSelectionRequest $request;
    final /* synthetic */ String $templateRoot;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1(TemplateFrameSelectionController.FrameSelectionRequest cVar, TemplateImageItem templateImageItem, int i, boolean z, String str, Continuation<? super TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1> continuation) {
        super(2, continuation);
        this.$request = cVar;
        this.$maskedItem = templateImageItem;
        this.$index = i;
        this.$isMultiImage = z;
        this.$templateRoot = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1(this.$request, this.$maskedItem, this.$index, this.$isMultiImage, this.$templateRoot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        TemplateImageSaveRebaker templateImageSaveRebaker = TemplateImageSaveRebaker.a;
        Context contextA = this.$request.getContext();
        TemplateImageItem templateImageItem = this.$maskedItem;
        int i2 = this.$index;
        int iE = this.$request.getScreenW();
        int iD = this.$request.getScreenH();
        String strC = this.$request.getOutputDirPath();
        boolean z = this.$isMultiImage;
        String str = this.$templateRoot;
        this.label = 1;
        Object objL = templateImageSaveRebaker.l(contextA, templateImageItem, i2, iE, iD, strC, z, str, this);
        return objL == coroutine_suspended ? coroutine_suspended : objL;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
