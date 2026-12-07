package com.heytap.health.insight.signs;

import java.util.List;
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
@DebugMetadata(c = "com.heytap.health.insight.signs.InsightRepository$updateDbSleepHrWarnField$1", f = "InsightRepository.kt", i = {1}, l = {387, 388}, m = "invokeSuspend", n = {"sleepIndexes"}, s = {"L$0"})
/* loaded from: classes10.dex */
final class InsightRepository$updateDbSleepHrWarnField$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $deviceUniqueId;
    Object L$0;
    int label;
    final /* synthetic */ InsightRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightRepository$updateDbSleepHrWarnField$1(InsightRepository insightRepository, String str, Continuation<? super InsightRepository$updateDbSleepHrWarnField$1> continuation) {
        super(2, continuation);
        this.this$0 = insightRepository;
        this.$deviceUniqueId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InsightRepository$updateDbSleepHrWarnField$1(this.this$0, this.$deviceUniqueId, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r1.V(r5, r4) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InsightRepository insightRepository = this.this$0;
            String str = this.$deviceUniqueId;
            this.label = 1;
            obj = insightRepository.L(str, this);
            if (obj != coroutine_suspended) {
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
        ResultKt.throwOnFailure(obj);
        List list = (List) obj;
        InsightRepository insightRepository2 = this.this$0;
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InsightRepository$updateDbSleepHrWarnField$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
