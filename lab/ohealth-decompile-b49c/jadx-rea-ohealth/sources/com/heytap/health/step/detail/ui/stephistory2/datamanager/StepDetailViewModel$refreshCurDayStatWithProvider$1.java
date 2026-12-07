package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pda;
import java.time.LocalDate;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel$refreshCurDayStatWithProvider$1", f = "StepDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class StepDetailViewModel$refreshCurDayStatWithProvider$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<pda.StepAndGoal> $parseProviderStep;
    int label;
    final /* synthetic */ StepDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailViewModel$refreshCurDayStatWithProvider$1(Function0<pda.StepAndGoal> function0, StepDetailViewModel stepDetailViewModel, Continuation<? super StepDetailViewModel$refreshCurDayStatWithProvider$1> continuation) {
        super(2, continuation);
        this.$parseProviderStep = function0;
        this.this$0 = stepDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailViewModel$refreshCurDayStatWithProvider$1(this.$parseProviderStep, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        pda.StepAndGoal stepAndGoalInvoke = this.$parseProviderStep.invoke();
        int step = stepAndGoalInvoke.getStep();
        f2b.c("StepDetailViewModel", "refreshCurDayStatWithContentProvider " + step + Consistents.SPLIT_DOS + stepAndGoalInvoke.getGoal());
        ConcurrentHashMap<LocalDate, StepStat> value = this.this$0.u0().getValue();
        StepStat stepStat = value != null ? value.get(LocalDate.now()) : null;
        if (stepStat == null) {
            this.this$0.l0().postValue(Boxing.boxInt(step));
        } else if (stepStat.getStep() != step) {
            f2b.o("StepDetailViewModel", "refreshCurDayStatWithContentProvider stat changed");
            stepStat.z(step);
            this.this$0.l0().postValue(Boxing.boxInt(step));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailViewModel$refreshCurDayStatWithProvider$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
