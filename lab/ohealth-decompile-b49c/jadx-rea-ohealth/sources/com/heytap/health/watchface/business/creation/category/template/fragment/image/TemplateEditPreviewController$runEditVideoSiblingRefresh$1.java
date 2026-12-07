package com.heytap.health.watchface.business.creation.category.template.fragment.image;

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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$runEditVideoSiblingRefresh$1", f = "TemplateEditPreviewController.kt", i = {}, l = {1644}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$runEditVideoSiblingRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $selected;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$runEditVideoSiblingRefresh$1(TemplateEditPreviewController templateEditPreviewController, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, Continuation<? super TemplateEditPreviewController$runEditVideoSiblingRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$session = aVar;
        this.$selected = templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$runEditVideoSiblingRefresh$1(this.this$0, this.$session, this.$selected, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateEditPreviewController templateEditPreviewController = this.this$0;
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = this.$session;
            TemplateImageItem templateImageItem = this.$selected;
            this.label = 1;
            if (templateEditPreviewController.w0(aVar, templateImageItem, this) == coroutine_suspended) {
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
        return ((TemplateEditPreviewController$runEditVideoSiblingRefresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
