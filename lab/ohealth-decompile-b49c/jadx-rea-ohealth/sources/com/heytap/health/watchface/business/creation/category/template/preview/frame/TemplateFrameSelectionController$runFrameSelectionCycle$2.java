package com.heytap.health.watchface.business.creation.category.template.preview.frame;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateFrameState;
import com.oplus.aiunit.vision.TemplateMultiCompositeState;
import com.oplus.aiunit.vision.TemplateUiState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController$runFrameSelectionCycle$2", f = "TemplateFrameSelectionController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateFrameSelectionController$runFrameSelectionCycle$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateFrameItem $frameItem;
    final /* synthetic */ List<TemplateImageItem> $previewItems;
    int label;
    final /* synthetic */ TemplateFrameSelectionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateFrameSelectionController$runFrameSelectionCycle$2(TemplateFrameSelectionController templateFrameSelectionController, List<TemplateImageItem> list, TemplateFrameItem templateFrameItem, Continuation<? super TemplateFrameSelectionController$runFrameSelectionCycle$2> continuation) {
        super(2, continuation);
        this.this$0 = templateFrameSelectionController;
        this.$previewItems = list;
        this.$frameItem = templateFrameItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TemplateUiState invokeSuspend$lambda$0(TemplateFrameItem templateFrameItem, TemplateUiState templateUiState) {
        return TemplateUiState.b(templateUiState, null, null, null, null, null, null, null, null, 0, null, 0, null, null, TemplateFrameState.b(templateUiState.getFrame(), null, templateFrameItem, 1, null), null, null, new TemplateMultiCompositeState(null, null, null, 0L, null, 31, null), "begin frame change", null, null, 843775, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateFrameSelectionController$runFrameSelectionCycle$2(this.this$0, this.$previewItems, this.$frameItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TemplateFrameSelectionController.a aVar = this.this$0.callbacks;
        final TemplateFrameItem templateFrameItem = this.$frameItem;
        aVar.d(new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.frame.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TemplateFrameSelectionController$runFrameSelectionCycle$2.invokeSuspend$lambda$0(templateFrameItem, (TemplateUiState) obj2);
            }
        });
        this.this$0.callbacks.e(this.$previewItems);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateFrameSelectionController$runFrameSelectionCycle$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
