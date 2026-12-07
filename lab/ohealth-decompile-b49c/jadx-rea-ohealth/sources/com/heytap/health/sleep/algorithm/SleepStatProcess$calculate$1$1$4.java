package com.heytap.health.sleep.algorithm;

import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.wv8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/Flow;", "", "it", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$1$4", f = "SleepStatProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SleepStatProcess$calculate$1$1$4 extends SuspendLambda implements Function2<SleepDayStat, Continuation<? super Flow<? extends Boolean>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SleepStatProcess this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$1$4$1", f = "SleepStatProcess.kt", i = {0, 1, 1}, l = {113, 121}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "saveResult"}, s = {"L$0", "L$0", "Z$0"})
    /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$1$4$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ SleepDayStat $it;
        private /* synthetic */ Object L$0;
        boolean Z$0;
        int label;
        final /* synthetic */ SleepStatProcess this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SleepDayStat sleepDayStat, SleepStatProcess sleepStatProcess, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$it = sleepDayStat;
            this.this$0 = sleepStatProcess;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$it, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x00aa, code lost:
        
            if (r0.emit(r2, r8) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2b.c("SleepStatProcess", "SleepDayStat:" + this.$it);
                ocd<Boolean> ocdVarC = this.this$0.sleepStatRepository.c(this.$it);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = qeh.c(ocdVarC, this);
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
            Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            f2b.o("SleepStatProcess", "saveSleepStat:" + zBooleanValue);
            if (zBooleanValue) {
                this.this$0.m(this.$it.getSleepInTime());
                if (this.$it.getDate() == wv8.a.d(System.currentTimeMillis())) {
                    this.this$0.hasCurDaySleepData = true;
                }
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(zBooleanValue);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.Z$0 = zBooleanValue;
            this.label = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepStatProcess$calculate$1$1$4(SleepStatProcess sleepStatProcess, Continuation<? super SleepStatProcess$calculate$1$1$4> continuation) {
        super(2, continuation);
        this.this$0 = sleepStatProcess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SleepStatProcess$calculate$1$1$4 sleepStatProcess$calculate$1$1$4 = new SleepStatProcess$calculate$1$1$4(this.this$0, continuation);
        sleepStatProcess$calculate$1$1$4.L$0 = obj;
        return sleepStatProcess$calculate$1$1$4;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(SleepDayStat sleepDayStat, Continuation<? super Flow<Boolean>> continuation) {
        return ((SleepStatProcess$calculate$1$1$4) create(sleepDayStat, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SleepDayStat sleepDayStat = (SleepDayStat) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return FlowKt.flow(new AnonymousClass1(sleepDayStat, this.this$0, null));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(SleepDayStat sleepDayStat, Continuation<? super Flow<? extends Boolean>> continuation) {
        return invoke2(sleepDayStat, (Continuation<? super Flow<Boolean>>) continuation);
    }
}
