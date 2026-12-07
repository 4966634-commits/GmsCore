package com.heytap.health.menstrual_period.viewmodel;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.CycleViewModel$queryWrist$1", f = "CycleViewModel.kt", i = {0}, l = {557}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class CycleViewModel$queryWrist$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $date;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CycleViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleViewModel$queryWrist$1(CycleViewModel cycleViewModel, LocalDate localDate, Continuation<? super CycleViewModel$queryWrist$1> continuation) {
        super(2, continuation);
        this.this$0 = cycleViewModel;
        this.$date = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CycleViewModel$queryWrist$1 cycleViewModel$queryWrist$1 = new CycleViewModel$queryWrist$1(this.this$0, this.$date, continuation);
        cycleViewModel$queryWrist$1.L$0 = obj;
        return cycleViewModel$queryWrist$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CycleViewModel$queryWrist$1 cycleViewModel$queryWrist$1;
        String str;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SymptomRepository symptomRepositoryO0 = this.this$0.o0();
            long jV = y45.v(this.$date);
            long jI = y45.i(this.$date);
            this.L$0 = coroutineScope;
            this.label = 1;
            cycleViewModel$queryWrist$1 = this;
            obj = symptomRepositoryO0.j(jV, jI, cycleViewModel$queryWrist$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            cycleViewModel$queryWrist$1 = this;
        }
        Float f = (Float) obj;
        CoroutineScopeKt.ensureActive(coroutineScope);
        if (!Intrinsics.areEqual(cycleViewModel$queryWrist$1.$date, cycleViewModel$queryWrist$1.this$0.latestWristQueryDate)) {
            f2b.o("MenstrualCycleViewModel", "queryWrist discard stale result, request=" + cycleViewModel$queryWrist$1.$date + ", latest=" + cycleViewModel$queryWrist$1.this$0.latestWristQueryDate);
            return Unit.INSTANCE;
        }
        f2b.o("MenstrualCycleViewModel", "queryWrist:" + f + ", date=" + cycleViewModel$queryWrist$1.$date);
        if (f != null) {
            float fM0 = cycleViewModel$queryWrist$1.this$0.m0(f.floatValue());
            if (fM0 >= 0.0f) {
                str = "+ " + fM0 + " °C";
            } else {
                str = fM0 + " °C";
            }
            cycleViewModel$queryWrist$1.this$0.r0().setValue(str);
        } else {
            cycleViewModel$queryWrist$1.this$0.r0().setValue("");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CycleViewModel$queryWrist$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
