package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.LocalMediaResolver;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.vnb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/bp5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/bp5;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$processMedia$processBlock$1$1$detectDeferred$1", f = "MediaEditViewModel.kt", i = {}, l = {723}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$processMedia$processBlock$1$1$detectDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetectResult>, Object> {
    final /* synthetic */ LocalMediaResolver.LocalizeResult $result;
    final /* synthetic */ vnb $strategy;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$processMedia$processBlock$1$1$detectDeferred$1(vnb vnbVar, LocalMediaResolver.LocalizeResult localizeResult, MediaEditViewModel mediaEditViewModel, Continuation<? super MediaEditViewModel$processMedia$processBlock$1$1$detectDeferred$1> continuation) {
        super(2, continuation);
        this.$strategy = vnbVar;
        this.$result = localizeResult;
        this.this$0 = mediaEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$processMedia$processBlock$1$1$detectDeferred$1(this.$strategy, this.$result, this.this$0, continuation);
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
        vnb vnbVar = this.$strategy;
        TemplateImageItem imageItem = this.$result.getImageItem();
        boolean isNewImage = this.$result.getIsNewImage();
        nsh nshVarR0 = this.this$0.r0();
        Proto.DeviceInfo deviceInfo = this.this$0.getDeviceInfo();
        String absolutePath = this.this$0.r0().getRoot().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        MediaEditViewModel mediaEditViewModel = this.this$0;
        DetectRequest detectRequest = new DetectRequest(imageItem, isNewImage, nshVarR0, deviceInfo, absolutePath, mediaEditViewModel.d1(mediaEditViewModel.getTimeState()), this.$result.getMattingKey());
        this.label = 1;
        Object objI = vnbVar.i(detectRequest, this);
        return objI == coroutine_suspended ? coroutine_suspended : objI;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetectResult> continuation) {
        return ((MediaEditViewModel$processMedia$processBlock$1$1$detectDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
