package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$rebindEditVideoChromeOverlays$1", f = "TemplateEditPreviewController.kt", i = {0, 1}, l = {447, 449}, m = "invokeSuspend", n = {"session", "session"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
final class TemplateEditPreviewController$rebindEditVideoChromeOverlays$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $hostH;
    final /* synthetic */ int $hostW;
    final /* synthetic */ TemplateImageItem $template;
    Object L$0;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$rebindEditVideoChromeOverlays$1(TemplateEditPreviewController templateEditPreviewController, TemplateImageItem templateImageItem, int i, int i2, Continuation<? super TemplateEditPreviewController$rebindEditVideoChromeOverlays$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$template = templateImageItem;
        this.$hostW = i;
        this.$hostH = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$rebindEditVideoChromeOverlays$1(this.this$0, this.$template, this.$hostW, this.$hostH, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        if (r10.w0(r1, r11, r9) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateEditPreviewController$rebindEditVideoChromeOverlays$1 templateEditPreviewController$rebindEditVideoChromeOverlays$1;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) this.this$0.sessionFactory.invoke();
            TemplateEditPreviewController templateEditPreviewController = this.this$0;
            TemplateImageItem templateImageItem = this.$template;
            int i2 = this.$hostW;
            int i3 = this.$hostH;
            this.L$0 = aVar2;
            this.label = 1;
            templateEditPreviewController$rebindEditVideoChromeOverlays$1 = this;
            if (templateEditPreviewController.o0(templateImageItem, aVar2, i2, i3, templateEditPreviewController$rebindEditVideoChromeOverlays$1) != coroutine_suspended) {
                aVar = aVar2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) this.L$0;
        ResultKt.throwOnFailure(obj);
        templateEditPreviewController$rebindEditVideoChromeOverlays$1 = this;
        templateEditPreviewController$rebindEditVideoChromeOverlays$1.this$0.p0(aVar, templateEditPreviewController$rebindEditVideoChromeOverlays$1.$hostW, templateEditPreviewController$rebindEditVideoChromeOverlays$1.$hostH);
        TemplateEditPreviewController templateEditPreviewController2 = templateEditPreviewController$rebindEditVideoChromeOverlays$1.this$0;
        TemplateImageItem templateImageItem2 = templateEditPreviewController$rebindEditVideoChromeOverlays$1.$template;
        templateEditPreviewController$rebindEditVideoChromeOverlays$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        templateEditPreviewController$rebindEditVideoChromeOverlays$1.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$rebindEditVideoChromeOverlays$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
