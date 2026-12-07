package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePackExportVpGate$awaitExportContextForSlot$result$1", f = "TemplatePackExportVpGate.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplatePackExportVpGate$awaitExportContextForSlot$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplatePackExportContext>, Object> {
    final /* synthetic */ CompletableDeferred<TemplatePackExportContext> $deferred;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePackExportVpGate$awaitExportContextForSlot$result$1(CompletableDeferred<TemplatePackExportContext> completableDeferred, Continuation<? super TemplatePackExportVpGate$awaitExportContextForSlot$result$1> continuation) {
        super(2, continuation);
        this.$deferred = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplatePackExportVpGate$awaitExportContextForSlot$result$1(this.$deferred, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        CompletableDeferred<TemplatePackExportContext> completableDeferred = this.$deferred;
        this.label = 1;
        Object objAwait = completableDeferred.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplatePackExportContext> continuation) {
        return ((TemplatePackExportVpGate$awaitExportContextForSlot$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
