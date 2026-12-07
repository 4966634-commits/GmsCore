package com.heytap.health.sleep.disturb.util;

import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.DisturbSleep;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.v4o;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.disturb.util.UsageProcess$calculate$2", f = "UsageProcess.kt", i = {0, 1, 1, 1, 1, 2}, l = {73, 82, 87}, m = "invokeSuspend", n = {"disturbList", "disturbList", "commonBackBean", "lastData", "newLastSyncEndTime", "disturbList"}, s = {"L$0", "L$0", "L$1", "L$2", "J$0", "L$0"})
/* loaded from: classes11.dex */
public final class UsageProcess$calculate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $sleepEndTime;
    final /* synthetic */ Ref.LongRef $sleepStartTime;
    final /* synthetic */ long $startTime;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UsageProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsageProcess$calculate$2(Ref.LongRef longRef, long j, UsageProcess usageProcess, long j2, long j3, Continuation<? super UsageProcess$calculate$2> continuation) {
        super(2, continuation);
        this.$sleepStartTime = longRef;
        this.$sleepEndTime = j;
        this.this$0 = usageProcess;
        this.$startTime = j2;
        this.$endTime = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageProcess$calculate$2(this.$sleepStartTime, this.$sleepEndTime, this.this$0, this.$startTime, this.$endTime, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c8, code lost:
    
        if (r8.f(r9, r11, r14) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e0, code lost:
    
        if (r1.f(r2, r4, r14) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0086  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<DisturbSleep> listF;
        CommonBackBean commonBackBean;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            listF = v4o.f(this.$sleepStartTime.element, this.$sleepEndTime);
            if (listF.isEmpty()) {
                UsageProcess usageProcess = this.this$0;
                long j = this.$startTime;
                long j2 = this.$endTime;
                this.L$0 = SpillingKt.nullOutSpilledVariable(listF);
                this.label = 3;
            } else {
                ocd<CommonBackBean> ocdVarG = this.this$0.disturbRepository.g(listF);
                this.L$0 = listF;
                this.label = 1;
                obj = qeh.c(ocdVarG, this);
                if (obj != coroutine_suspended) {
                    Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
                    commonBackBean = (CommonBackBean) obj;
                    jd6.c("UsageProcess", "save details data:" + commonBackBean.getErrorCode());
                    if (commonBackBean.getErrorCode() == 0) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
            } else if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        listF = (List) this.L$0;
        ResultKt.throwOnFailure(obj);
        Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
        commonBackBean = (CommonBackBean) obj;
        jd6.c("UsageProcess", "save details data:" + commonBackBean.getErrorCode());
        if (commonBackBean.getErrorCode() == 0) {
            DisturbSleep disturbSleep = listF.get(listF.size() - 1);
            long startTimestamp = disturbSleep.getStartTimestamp() + (disturbSleep.getUseTime() * 1000);
            hnh.l().A("disturb_data_sync_time", startTimestamp);
            UsageProcess usageProcess2 = this.this$0;
            long j3 = this.$startTime;
            long j4 = this.$endTime;
            this.L$0 = SpillingKt.nullOutSpilledVariable(listF);
            this.L$1 = SpillingKt.nullOutSpilledVariable(commonBackBean);
            this.L$2 = SpillingKt.nullOutSpilledVariable(disturbSleep);
            this.J$0 = startTimestamp;
            this.label = 2;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UsageProcess$calculate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
