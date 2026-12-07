package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$onPreviewHostResized$1", f = "TemplateEditPreviewController.kt", i = {0, 0}, l = {1776}, m = "invokeSuspend", n = {"mediaKey", "windowRestoreKey"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$onPreviewHostResized$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $cropH;
    final /* synthetic */ int $cropW;
    final /* synthetic */ int $height;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ TemplateImageItem $template;
    final /* synthetic */ int $width;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$onPreviewHostResized$1(TemplateImageItem templateImageItem, TemplateEditPreviewController templateEditPreviewController, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i, int i2, int i3, int i4, Continuation<? super TemplateEditPreviewController$onPreviewHostResized$1> continuation) {
        super(2, continuation);
        this.$template = templateImageItem;
        this.this$0 = templateEditPreviewController;
        this.$session = aVar;
        this.$cropW = i;
        this.$cropH = i2;
        this.$width = i3;
        this.$height = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$onPreviewHostResized$1(this.$template, this.this$0, this.$session, this.$cropW, this.$cropH, this.$width, this.$height, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TemplateEditPreviewController$onPreviewHostResized$1 templateEditPreviewController$onPreviewHostResized$1;
        TemplateEditPreviewController templateEditPreviewController;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String sourceUri = this.$template.getSourceUri();
            if (sourceUri == null) {
                return Unit.INSTANCE;
            }
            String strK = erm.a.K(this.$template, sourceUri);
            TemplateEditPreviewController templateEditPreviewController2 = this.this$0;
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = this.$session;
            TemplateImageItem templateImageItem = this.$template;
            int i2 = this.$cropW;
            int i3 = this.$cropH;
            this.L$0 = SpillingKt.nullOutSpilledVariable(sourceUri);
            this.L$1 = SpillingKt.nullOutSpilledVariable(strK);
            this.L$2 = templateEditPreviewController2;
            this.label = 1;
            templateEditPreviewController$onPreviewHostResized$1 = this;
            obj = aVar.t0(templateImageItem, i2, i3, strK, null, templateEditPreviewController$onPreviewHostResized$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            templateEditPreviewController = templateEditPreviewController2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templateEditPreviewController = (TemplateEditPreviewController) this.L$2;
            ResultKt.throwOnFailure(obj);
            templateEditPreviewController$onPreviewHostResized$1 = this;
        }
        templateEditPreviewController.windowRestoredForKey = (String) obj;
        templateEditPreviewController$onPreviewHostResized$1.this$0.R0(templateEditPreviewController$onPreviewHostResized$1.$width, templateEditPreviewController$onPreviewHostResized$1.$height);
        hnp.a("TemplateEditPreviewCtrl", "onPreviewAspectResized restoreCrop host=" + templateEditPreviewController$onPreviewHostResized$1.$width + "x" + templateEditPreviewController$onPreviewHostResized$1.$height + " crop=" + templateEditPreviewController$onPreviewHostResized$1.$cropW + "x" + templateEditPreviewController$onPreviewHostResized$1.$cropH + " video");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$onPreviewHostResized$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
