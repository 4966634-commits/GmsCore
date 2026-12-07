package com.heytap.health.menstrual_period.service;

import com.heytap.health.menstrual_period.net.CycleNetRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.service.MenstrualServiceImpl$updateMenstrualCyclePredictiveData$1", f = "MenstrualServiceImpl.kt", i = {0}, l = {462}, m = "invokeSuspend", n = {"cycleNetRepository"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class MenstrualServiceImpl$updateMenstrualCyclePredictiveData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $dataStr;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualServiceImpl$updateMenstrualCyclePredictiveData$1(String str, Continuation<? super MenstrualServiceImpl$updateMenstrualCyclePredictiveData$1> continuation) {
        super(2, continuation);
        this.$dataStr = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MenstrualServiceImpl$updateMenstrualCyclePredictiveData$1(this.$dataStr, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CycleNetRepository cycleNetRepository = new CycleNetRepository();
            String str = this.$dataStr;
            Intrinsics.checkNotNull(str);
            this.L$0 = SpillingKt.nullOutSpilledVariable(cycleNetRepository);
            this.label = 1;
            if (cycleNetRepository.r(str, this) == coroutine_suspended) {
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
        return ((MenstrualServiceImpl$updateMenstrualCyclePredictiveData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
