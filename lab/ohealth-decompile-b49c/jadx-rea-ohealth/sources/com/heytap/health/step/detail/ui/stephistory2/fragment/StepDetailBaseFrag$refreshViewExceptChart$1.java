package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.oplus.aiunit.vision.WeekPair;
import java.time.LocalDate;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$refreshViewExceptChart$1", f = "StepDetailBaseFrag.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailBaseFrag$refreshViewExceptChart$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isPatch;
    final /* synthetic */ WeekPair $weekPair;
    int label;
    final /* synthetic */ StepDetailBaseFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailBaseFrag$refreshViewExceptChart$1(WeekPair weekPair, StepDetailBaseFrag stepDetailBaseFrag, boolean z, Continuation<? super StepDetailBaseFrag$refreshViewExceptChart$1> continuation) {
        super(2, continuation);
        this.$weekPair = weekPair;
        this.this$0 = stepDetailBaseFrag;
        this.$isPatch = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailBaseFrag$refreshViewExceptChart$1(this.$weekPair, this.this$0, this.$isPatch, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WeekPair weekPair = this.$weekPair;
        LocalDate startDate = weekPair.getStartDate();
        LocalDate endDate = weekPair.getEndDate();
        this.this$0.t2(this.$weekPair, this.$isPatch);
        StepDetailBaseFrag.s2(this.this$0, startDate, endDate, false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailBaseFrag$refreshViewExceptChart$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
