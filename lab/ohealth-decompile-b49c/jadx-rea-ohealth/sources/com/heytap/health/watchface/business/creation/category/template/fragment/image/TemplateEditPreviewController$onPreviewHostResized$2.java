package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.hnp;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$onPreviewHostResized$2", f = "TemplateEditPreviewController.kt", i = {}, l = {1798}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$onPreviewHostResized$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $cropH;
    final /* synthetic */ int $cropW;
    final /* synthetic */ int $height;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ TemplateImageItem $template;
    final /* synthetic */ int $width;
    final /* synthetic */ String $windowRestoreKey;
    Object L$0;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$onPreviewHostResized$2(TemplateEditPreviewController templateEditPreviewController, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, int i, int i2, String str, int i3, int i4, Continuation<? super TemplateEditPreviewController$onPreviewHostResized$2> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$session = aVar;
        this.$template = templateImageItem;
        this.$cropW = i;
        this.$cropH = i2;
        this.$windowRestoreKey = str;
        this.$width = i3;
        this.$height = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$onPreviewHostResized$2(this.this$0, this.$session, this.$template, this.$cropW, this.$cropH, this.$windowRestoreKey, this.$width, this.$height, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TemplateEditPreviewController$onPreviewHostResized$2 templateEditPreviewController$onPreviewHostResized$2;
        TemplateEditPreviewController templateEditPreviewController;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateEditPreviewController templateEditPreviewController2 = this.this$0;
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = this.$session;
            TemplateImageItem templateImageItem = this.$template;
            int i2 = this.$cropW;
            int i3 = this.$cropH;
            String str = this.$windowRestoreKey;
            this.L$0 = templateEditPreviewController2;
            this.label = 1;
            templateEditPreviewController$onPreviewHostResized$2 = this;
            Object objT0 = aVar.t0(templateImageItem, i2, i3, str, null, templateEditPreviewController$onPreviewHostResized$2);
            if (objT0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            templateEditPreviewController = templateEditPreviewController2;
            obj = objT0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templateEditPreviewController = (TemplateEditPreviewController) this.L$0;
            ResultKt.throwOnFailure(obj);
            templateEditPreviewController$onPreviewHostResized$2 = this;
        }
        templateEditPreviewController.windowRestoredForKey = (String) obj;
        templateEditPreviewController$onPreviewHostResized$2.this$0.R0(templateEditPreviewController$onPreviewHostResized$2.$width, templateEditPreviewController$onPreviewHostResized$2.$height);
        hnp.a("TemplateEditPreviewCtrl", "onPreviewAspectResized restoreCrop host=" + templateEditPreviewController$onPreviewHostResized$2.$width + "x" + templateEditPreviewController$onPreviewHostResized$2.$height + " crop=" + templateEditPreviewController$onPreviewHostResized$2.$cropW + "x" + templateEditPreviewController$onPreviewHostResized$2.$cropH + " key=" + templateEditPreviewController$onPreviewHostResized$2.$windowRestoreKey);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$onPreviewHostResized$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
