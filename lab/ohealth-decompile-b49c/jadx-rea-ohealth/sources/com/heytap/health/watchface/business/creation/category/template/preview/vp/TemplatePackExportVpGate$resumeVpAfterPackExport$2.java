package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import com.oplus.aiunit.vision.VpRefreshPlan;
import com.oplus.aiunit.vision.mym;
import com.oplus.aiunit.vision.pqo;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePackExportVpGate$resumeVpAfterPackExport$2", f = "TemplatePackExportVpGate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplatePackExportVpGate$resumeVpAfterPackExport$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ TemplatePackExportVpGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePackExportVpGate$resumeVpAfterPackExport$2(TemplatePackExportVpGate templatePackExportVpGate, int i, Continuation<? super TemplatePackExportVpGate$resumeVpAfterPackExport$2> continuation) {
        super(2, continuation);
        this.this$0 = templatePackExportVpGate;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplatePackExportVpGate$resumeVpAfterPackExport$2(this.this$0, this.$position, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        VpRefreshPlan vpRefreshPlanE = pqo.e(this.this$0.host.getItem(this.$position), false);
        if (vpRefreshPlanE != null) {
            this.this$0.host.p(this.$position, vpRefreshPlanE, "packExportResume");
        } else {
            mym.m(this.this$0.host, this.$position, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplatePackExportVpGate$resumeVpAfterPackExport$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
