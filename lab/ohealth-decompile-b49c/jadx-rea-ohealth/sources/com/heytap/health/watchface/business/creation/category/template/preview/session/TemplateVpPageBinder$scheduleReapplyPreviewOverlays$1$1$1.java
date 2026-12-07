package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.heytap.health.watch.watchface.business.view.a;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1", f = "TemplateVpPageBinder.kt", i = {0, 0, 1, 1}, l = {2004, 2021}, m = "invokeSuspend", n = {"cb", "metrics", "cb", "metrics"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    final /* synthetic */ TemplatePreviewFrame $overlayFrame;
    final /* synthetic */ boolean $preserveMultiSlotOverlays;
    final /* synthetic */ String $reason;
    final /* synthetic */ VpOverlayRefreshPlan $refreshPlan;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1(int i, TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, String str, boolean z, VpOverlayRefreshPlan vpOverlayRefreshPlan, Continuation<? super TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1> continuation) {
        super(2, continuation);
        this.$generation = i;
        this.this$0 = templateVpPageBinder;
        this.$overlayFrame = templatePreviewFrame;
        this.$reason = str;
        this.$preserveMultiSlotOverlays = z;
        this.$refreshPlan = vpOverlayRefreshPlan;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(int i, TemplateVpPageBinder templateVpPageBinder) {
        return i == templateVpPageBinder.getBindGeneration();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1(this.$generation, this.this$0, this.$overlayFrame, this.$reason, this.$preserveMultiSlotOverlays, this.$refreshPlan, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00de, code lost:
    
        if (r6.T0(r7, r8, r9, r10, r11, r12) == r0) goto L36;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        i iVar;
        TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1 templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1;
        i iVar2;
        a.C0424a c0424a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$generation == this.this$0.getBindGeneration() && (iVar = this.this$0.callbacks) != null) {
                a.C0424a c0424aB = iVar.b();
                final int i2 = this.$generation;
                final TemplateVpPageBinder templateVpPageBinder = this.this$0;
                Function0<Boolean> function0 = new Function0() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.session.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.invokeSuspend$lambda$0(i2, templateVpPageBinder));
                    }
                };
                TemplatePreviewFrame templatePreviewFrame = this.$overlayFrame;
                boolean active = this.this$0.getActive();
                this.L$0 = SpillingKt.nullOutSpilledVariable(iVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(c0424aB);
                this.label = 1;
                templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1 = this;
                obj = iVar.C(c0424aB, function0, templatePreviewFrame, active, templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1);
                if (obj != coroutine_suspended) {
                    iVar2 = iVar;
                    c0424a = c0424aB;
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        c0424a = (a.C0424a) this.L$1;
        iVar2 = (i) this.L$0;
        ResultKt.throwOnFailure(obj);
        templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1 = this;
        if (!((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        if (!templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.this$0.session.f()) {
            hnp.a(templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.this$0.logTag, "vp_preview refreshOverlays surface invalid page=" + templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.$overlayFrame.getPageId());
            return Unit.INSTANCE;
        }
        if (templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.$generation != templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.this$0.getBindGeneration()) {
            return Unit.INSTANCE;
        }
        TemplateVpPageBinder templateVpPageBinder2 = templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.this$0;
        TemplatePreviewFrame templatePreviewFrame2 = templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.$overlayFrame;
        String str = templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1.$reason;
        TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1 templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$12 = templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1;
        int i3 = templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$12.$generation;
        boolean z = templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$12.$preserveMultiSlotOverlays;
        VpOverlayRefreshPlan vpOverlayRefreshPlan = templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$12.$refreshPlan;
        templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$12.L$0 = SpillingKt.nullOutSpilledVariable(iVar2);
        templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$12.L$1 = SpillingKt.nullOutSpilledVariable(c0424a);
        templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$12.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
