package com.heytap.health.menstrual_period.datahandler;

import com.heytap.health.menstrual_period.viewmodel.CycleRepository;
import com.oplus.aiunit.vision.Period;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.datahandler.PeriodDataHandler$autoExtendLastPeriod$1", f = "PeriodDataHandler.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PeriodDataHandler$autoExtendLastPeriod$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Period $tempPeriod;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodDataHandler$autoExtendLastPeriod$1(Period period, Continuation<? super PeriodDataHandler$autoExtendLastPeriod$1> continuation) {
        super(2, continuation);
        this.$tempPeriod = period;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PeriodDataHandler$autoExtendLastPeriod$1(this.$tempPeriod, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CycleRepository cycleRepository = new CycleRepository();
            List<Period> listListOf = CollectionsKt.listOf(this.$tempPeriod);
            this.label = 1;
            if (cycleRepository.A(listListOf, this) == coroutine_suspended) {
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
        return ((PeriodDataHandler$autoExtendLastPeriod$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
