package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.otm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$onCutoutPanelToggle$1", f = "MediaEditViewModel.kt", i = {0}, l = {831}, m = "invokeSuspend", n = {"bgColorInt"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$onCutoutPanelToggle$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ TemplateImageItem $item;
    Object L$0;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$onCutoutPanelToggle$1(TemplateImageItem templateImageItem, MediaEditViewModel mediaEditViewModel, boolean z, Continuation<? super MediaEditViewModel$onCutoutPanelToggle$1> continuation) {
        super(1, continuation);
        this.$item = templateImageItem;
        this.this$0 = mediaEditViewModel;
        this.$enabled = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MediaEditViewModel$onCutoutPanelToggle$1(this.$item, this.this$0, this.$enabled, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Integer numC = otm.a.c(this.$item.getBgColor());
            CoroutineDispatcher io2 = Dispatchers.getIO();
            MediaEditViewModel$onCutoutPanelToggle$1$updated$1 mediaEditViewModel$onCutoutPanelToggle$1$updated$1 = new MediaEditViewModel$onCutoutPanelToggle$1$updated$1(this.this$0, this.$item, this.$enabled, numC, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(numC);
            this.label = 1;
            objWithContext = BuildersKt.withContext(io2, mediaEditViewModel$onCutoutPanelToggle$1$updated$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objWithContext = obj;
        }
        this.this$0._templateItem.setValue(TemplateImageItem.copy$default((TemplateImageItem) objWithContext, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, this.$enabled, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -5, 3, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$onCutoutPanelToggle$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
