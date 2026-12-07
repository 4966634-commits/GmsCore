package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.vnb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$commitStrokeChange$7", f = "MediaEditViewModel.kt", i = {}, l = {1002}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$commitStrokeChange$7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ StrokeParams $nextParams;
    final /* synthetic */ StrokeParams $previousParams;
    final /* synthetic */ vnb $strategy;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$commitStrokeChange$7(MediaEditViewModel mediaEditViewModel, TemplateImageItem templateImageItem, StrokeParams strokeParams, StrokeParams strokeParams2, vnb vnbVar, Continuation<? super MediaEditViewModel$commitStrokeChange$7> continuation) {
        super(2, continuation);
        this.this$0 = mediaEditViewModel;
        this.$item = templateImageItem;
        this.$previousParams = strokeParams;
        this.$nextParams = strokeParams2;
        this.$strategy = vnbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$commitStrokeChange$7(this.this$0, this.$item, this.$previousParams, this.$nextParams, this.$strategy, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaEditViewModel mediaEditViewModel = this.this$0;
            TemplateImageItem templateImageItem = this.$item;
            StrokeParams strokeParams = this.$previousParams;
            StrokeParams strokeParams2 = this.$nextParams;
            vnb vnbVar = this.$strategy;
            this.label = 1;
            if (mediaEditViewModel.W(templateImageItem, strokeParams, strokeParams2, vnbVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$commitStrokeChange$7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
