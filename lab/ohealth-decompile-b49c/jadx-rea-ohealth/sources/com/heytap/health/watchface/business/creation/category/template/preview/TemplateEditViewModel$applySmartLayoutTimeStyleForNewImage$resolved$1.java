package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.qnm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1", f = "TemplateEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateTimeState>, Object> {
    final /* synthetic */ qnm $template;
    final /* synthetic */ TemplateTimeState $updatedBase;
    int label;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1(TemplateEditViewModel templateEditViewModel, qnm qnmVar, TemplateTimeState templateTimeState, Continuation<? super TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditViewModel;
        this.$template = qnmVar;
        this.$updatedBase = templateTimeState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1(this.this$0, this.$template, this.$updatedBase, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return m2n.b(this.this$0.primaryTimeStyleResolver, this.$template, this.$updatedBase, null, null, 12, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateTimeState> continuation) {
        return ((TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
