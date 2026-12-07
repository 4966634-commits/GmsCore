package com.heytap.health.sleep.algorithm;

import com.heytap.health.sleep.algorithm.SleepStatTimeProcess;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.wv8;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a*\u0012&\u0012$\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00050\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "kotlin.jvm.PlatformType", "", "it", "Lcom/heytap/health/sleep/algorithm/SleepStatTimeProcess$SleepNeedSyncTime;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$1$1", f = "SleepStatProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SleepStatProcess$calculate$1$1$1 extends SuspendLambda implements Function2<SleepStatTimeProcess.SleepNeedSyncTime, Continuation<? super Flow<? extends List<SleepDayBean>>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SleepStatProcess this$0;

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001**\u0012&\u0012$\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u00060\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "kotlin.jvm.PlatformType", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$1$1$1", f = "SleepStatProcess.kt", i = {0, 1, 1}, l = {91, 93}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "sleepDayBeanList"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super List<SleepDayBean>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ SleepStatTimeProcess.SleepNeedSyncTime $it;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SleepStatProcess this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SleepStatProcess sleepStatProcess, SleepStatTimeProcess.SleepNeedSyncTime sleepNeedSyncTime, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sleepStatProcess;
            this.$it = sleepNeedSyncTime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$it, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
        
            if (r0.emit(r13, r12) == r1) goto L15;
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
                ocd<List<SleepDayBean>> ocdVarD0 = this.this$0.sleepDayDataRepository.d0(this.$it.getStartDayTime(), this.$it.getEndDayTime() - 1, 0, false);
                Intrinsics.checkNotNullExpressionValue(ocdVarD0, "fetchSleepDayData(...)");
                this.L$0 = flowCollector;
                this.label = 1;
                obj = qeh.c(ocdVarD0, this);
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
            List list = (List) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
            this.label = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super List<SleepDayBean>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepStatProcess$calculate$1$1$1(SleepStatProcess sleepStatProcess, Continuation<? super SleepStatProcess$calculate$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sleepStatProcess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SleepStatProcess$calculate$1$1$1 sleepStatProcess$calculate$1$1$1 = new SleepStatProcess$calculate$1$1$1(this.this$0, continuation);
        sleepStatProcess$calculate$1$1$1.L$0 = obj;
        return sleepStatProcess$calculate$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SleepStatTimeProcess.SleepNeedSyncTime sleepNeedSyncTime, Continuation<? super Flow<? extends List<SleepDayBean>>> continuation) {
        return ((SleepStatProcess$calculate$1$1$1) create(sleepNeedSyncTime, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SleepStatTimeProcess.SleepNeedSyncTime sleepNeedSyncTime = (SleepStatTimeProcess.SleepNeedSyncTime) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        wv8 wv8Var = wv8.a;
        f2b.o("SleepStatProcess", "calculate: ,startTime: " + wv8Var.x(sleepNeedSyncTime.getStartDayTime(), "yyyy/MM/dd HH:mm:ss") + ",endTime: " + wv8Var.x(sleepNeedSyncTime.getEndDayTime(), "yyyy/MM/dd HH:mm:ss"));
        return FlowKt.flow(new AnonymousClass1(this.this$0, sleepNeedSyncTime, null));
    }
}
