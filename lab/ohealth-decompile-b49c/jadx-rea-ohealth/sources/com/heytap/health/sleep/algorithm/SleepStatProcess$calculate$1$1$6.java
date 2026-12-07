package com.heytap.health.sleep.algorithm;

import com.heytap.health.sleep.disturb.util.UsageProcess;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$1$6", f = "SleepStatProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SleepStatProcess$calculate$1$1$6 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $calibration;
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ SleepStatProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepStatProcess$calculate$1$1$6(SleepStatProcess sleepStatProcess, boolean z, long j, long j2, Continuation<? super SleepStatProcess$calculate$1$1$6> continuation) {
        super(3, continuation);
        this.this$0 = sleepStatProcess;
        this.$calibration = z;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("SleepStatProcess", "onCompletion");
        this.this$0.process.d(this.this$0.sleepTimeList);
        SleepStatProcess sleepStatProcess = this.this$0;
        sleepStatProcess.n(sleepStatProcess.hasCurDaySleepData);
        if (this.$calibration) {
            UsageProcess.INSTANCE.a().e(this.$startTime, this.$endTime);
        } else {
            UsageProcess.INSTANCE.a().d(this.$startTime, this.$endTime);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new SleepStatProcess$calculate$1$1$6(this.this$0, this.$calibration, this.$startTime, this.$endTime, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
