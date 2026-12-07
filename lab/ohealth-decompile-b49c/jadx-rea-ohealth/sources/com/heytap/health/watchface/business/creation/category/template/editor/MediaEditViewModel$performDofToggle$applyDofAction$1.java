package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.MediaEditDofTogglePlan;
import com.oplus.aiunit.vision.vnb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$performDofToggle$applyDofAction$1", f = "MediaEditViewModel.kt", i = {}, l = {507}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$performDofToggle$applyDofAction$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ vnb $mediaStrategy;
    final /* synthetic */ MediaEditDofTogglePlan $plan;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$performDofToggle$applyDofAction$1(MediaEditViewModel mediaEditViewModel, TemplateImageItem templateImageItem, MediaEditDofTogglePlan mediaEditDofTogglePlan, vnb vnbVar, Continuation<? super MediaEditViewModel$performDofToggle$applyDofAction$1> continuation) {
        super(1, continuation);
        this.this$0 = mediaEditViewModel;
        this.$item = templateImageItem;
        this.$plan = mediaEditDofTogglePlan;
        this.$mediaStrategy = vnbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MediaEditViewModel$performDofToggle$applyDofAction$1(this.this$0, this.$item, this.$plan, this.$mediaStrategy, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaEditViewModel mediaEditViewModel = this.this$0;
            TemplateImageItem templateImageItem = this.$item;
            MediaEditDofTogglePlan mediaEditDofTogglePlan = this.$plan;
            vnb vnbVar = this.$mediaStrategy;
            this.label = 1;
            if (mediaEditViewModel.V(templateImageItem, mediaEditDofTogglePlan, vnbVar, this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$performDofToggle$applyDofAction$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
