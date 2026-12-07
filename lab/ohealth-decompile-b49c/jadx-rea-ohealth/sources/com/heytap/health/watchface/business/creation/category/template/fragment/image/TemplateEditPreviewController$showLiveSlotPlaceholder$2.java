package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer;
import com.oplus.aiunit.vision.dm5;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.k1n;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$showLiveSlotPlaceholder$2", f = "TemplateEditPreviewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$showLiveSlotPlaceholder$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateEditPlaceholderComposer.Request $request;
    final /* synthetic */ TemplateImageItem $template;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$showLiveSlotPlaceholder$2(TemplateImageItem templateImageItem, TemplateEditPlaceholderComposer.Request request, TemplateEditPreviewController templateEditPreviewController, Continuation<? super TemplateEditPreviewController$showLiveSlotPlaceholder$2> continuation) {
        super(2, continuation);
        this.$template = templateImageItem;
        this.$request = request;
        this.this$0 = templateEditPreviewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$showLiveSlotPlaceholder$2(this.$template, this.$request, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        dzd.MaskedSlotVideo maskedSlotVideoA = k1n.a.a(this.$template, this.$request.getHostWidth(), this.$request.getHostHeight(), this.this$0.context, this.this$0.S0());
        if (maskedSlotVideoA == null) {
            return Unit.INSTANCE;
        }
        dm5.a.d(this.this$0.context, maskedSlotVideoA);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$showLiveSlotPlaceholder$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
