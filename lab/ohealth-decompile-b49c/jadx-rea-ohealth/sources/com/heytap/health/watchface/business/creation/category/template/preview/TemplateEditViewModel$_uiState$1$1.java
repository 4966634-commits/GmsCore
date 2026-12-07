package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/oplus/aiunit/vision/x2n;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$_uiState$1$1", f = "TemplateEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$_uiState$1$1 extends SuspendLambda implements Function3<FlowCollector<? super TemplateUiState>, Throwable, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public TemplateEditViewModel$_uiState$1$1(Continuation<? super TemplateEditViewModel$_uiState$1$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = (Throwable) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        hnp.b("floweror", "flow fail " + th.getMessage());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super TemplateUiState> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        TemplateEditViewModel$_uiState$1$1 templateEditViewModel$_uiState$1$1 = new TemplateEditViewModel$_uiState$1$1(continuation);
        templateEditViewModel$_uiState$1$1.L$0 = th;
        return templateEditViewModel$_uiState$1$1.invokeSuspend(Unit.INSTANCE);
    }
}
