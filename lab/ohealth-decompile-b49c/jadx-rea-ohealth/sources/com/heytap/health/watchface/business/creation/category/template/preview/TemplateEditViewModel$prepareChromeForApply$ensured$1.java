package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.eom;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/x1n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/x1n;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$prepareChromeForApply$ensured$1", f = "TemplateEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$prepareChromeForApply$ensured$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateStickerLayer>, Object> {
    final /* synthetic */ int $screenHeight;
    final /* synthetic */ int $screenWidth;
    int label;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$prepareChromeForApply$ensured$1(TemplateEditViewModel templateEditViewModel, int i, int i2, Continuation<? super TemplateEditViewModel$prepareChromeForApply$ensured$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditViewModel;
        this.$screenWidth = i;
        this.$screenHeight = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$prepareChromeForApply$ensured$1(this.this$0, this.$screenWidth, this.$screenHeight, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return eom.a.c(((TemplateUiState) this.this$0._uiState.getValue()).getSticker(), this.$screenWidth, this.$screenHeight);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateStickerLayer> continuation) {
        return ((TemplateEditViewModel$prepareChromeForApply$ensured$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
