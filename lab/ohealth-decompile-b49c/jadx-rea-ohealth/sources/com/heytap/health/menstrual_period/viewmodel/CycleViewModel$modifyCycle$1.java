package com.heytap.health.menstrual_period.viewmodel;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.CycleViewModel$modifyCycle$1", f = "CycleViewModel.kt", i = {1}, l = {210, 222}, m = "invokeSuspend", n = {"matchingPeriod"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class CycleViewModel$modifyCycle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ boolean $isPeriod;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    int label;
    final /* synthetic */ CycleViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleViewModel$modifyCycle$1(LocalDate localDate, LocalDate localDate2, boolean z, CycleViewModel cycleViewModel, Continuation<? super CycleViewModel$modifyCycle$1> continuation) {
        super(2, continuation);
        this.$startDate = localDate;
        this.$endDate = localDate2;
        this.$isPeriod = z;
        this.this$0 = cycleViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CycleViewModel$modifyCycle$1(this.$startDate, this.$endDate, this.$isPeriod, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x008b, code lost:
    
        if (r9.A(r1, r8) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c6, code lost:
    
        if (r1.t(r3, r5, r8) == r0) goto L19;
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
            f2b.o("MenstrualCycleViewModel", "modifyCycle " + this.$startDate + Consistents.SPLIT_DOS + this.$endDate + Consistents.SPLIT_DOS + this.$isPeriod + ", cur zone:" + y45.c());
            if (this.$isPeriod) {
                CycleRepository cycleRepository = this.this$0.repository;
                List<Period> listListOf = CollectionsKt.listOf(this.this$0.Z().z(this.this$0.a0().getValue(), this.$startDate, this.$endDate));
                this.label = 1;
            } else {
                Period periodS = this.this$0.S(this.$startDate);
                f2b.o("MenstrualCycleViewModel", "to delete period:" + periodS);
                if (periodS != null) {
                    CycleRepository cycleRepository2 = this.this$0.repository;
                    long startDate = periodS.getStartDate();
                    String dataClient = periodS.getDataClient();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(periodS);
                    this.label = 2;
                }
                Unit unit = Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Unit unit2 = Unit.INSTANCE;
        }
        this.this$0.c0().e0();
        this.this$0.G0();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CycleViewModel$modifyCycle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
