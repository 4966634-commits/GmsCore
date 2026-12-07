package com.heytap.health.watchface.business.creation.category.template.preview.frame;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController$runFrameSelectionCycle$4", f = "TemplateFrameSelectionController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateFrameSelectionController$runFrameSelectionCycle$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ TemplateImageItem $rebaked;
    int label;
    final /* synthetic */ TemplateFrameSelectionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateFrameSelectionController$runFrameSelectionCycle$4(TemplateFrameSelectionController templateFrameSelectionController, int i, TemplateImageItem templateImageItem, Continuation<? super TemplateFrameSelectionController$runFrameSelectionCycle$4> continuation) {
        super(2, continuation);
        this.this$0 = templateFrameSelectionController;
        this.$index = i;
        this.$rebaked = templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateFrameSelectionController$runFrameSelectionCycle$4(this.this$0, this.$index, this.$rebaked, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.callbacks.b(this.$index, this.$rebaked);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateFrameSelectionController$runFrameSelectionCycle$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
