package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.q83;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$commitStrokeChange$4", f = "MediaEditViewModel.kt", i = {}, l = {949}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$commitStrokeChange$4 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ StrokeParams $nextParams;
    final /* synthetic */ q83 $prep;
    final /* synthetic */ StrokeParams $previousParams;
    final /* synthetic */ vnb $strategy;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$commitStrokeChange$4(MediaEditViewModel mediaEditViewModel, q83 q83Var, TemplateImageItem templateImageItem, StrokeParams strokeParams, StrokeParams strokeParams2, vnb vnbVar, Continuation<? super MediaEditViewModel$commitStrokeChange$4> continuation) {
        super(1, continuation);
        this.this$0 = mediaEditViewModel;
        this.$prep = q83Var;
        this.$item = templateImageItem;
        this.$previousParams = strokeParams;
        this.$nextParams = strokeParams2;
        this.$strategy = vnbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MediaEditViewModel$commitStrokeChange$4(this.this$0, this.$prep, this.$item, this.$previousParams, this.$nextParams, this.$strategy, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaEditViewModel mediaEditViewModel = this.this$0;
            TemplateImageItem templateItem = ((q83.Cached) this.$prep).getTemplateItem();
            if (templateItem == null) {
                templateItem = this.$item;
            }
            StrokeParams strokeParams = this.$previousParams;
            StrokeParams strokeParams2 = this.$nextParams;
            vnb vnbVar = this.$strategy;
            this.label = 1;
            if (mediaEditViewModel.W(templateItem, strokeParams, strokeParams2, vnbVar, this) == coroutine_suspended) {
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
        return ((MediaEditViewModel$commitStrokeChange$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
