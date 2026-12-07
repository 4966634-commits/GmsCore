package com.heytap.health.homev4.cards.timeline;

import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ugn;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ugn;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineSleep$fetchData$2", f = "TimelineSleep.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {53, 54, 55}, m = "invokeSuspend", n = {"$this$coroutineScope", "nodes", "tags", "sleepDayFragsAsync", "snoreResultAsync", "userInfoAsync", "$this$coroutineScope", "nodes", "tags", "sleepDayFragsAsync", "snoreResultAsync", "userInfoAsync", "sleepDayFrags", "$this$coroutineScope", "nodes", "tags", "sleepDayFragsAsync", "snoreResultAsync", "userInfoAsync", "sleepDayFrags", "snoreResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
/* loaded from: classes10.dex */
public final class TimelineSleep$fetchData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TimelineData>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ TimelineSleep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineSleep$fetchData$2(TimelineSleep timelineSleep, Continuation<? super TimelineSleep$fetchData$2> continuation) {
        super(2, continuation);
        this.this$0 = timelineSleep;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0() {
        u1.c().a("/sleep/SleepHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TimelineSleep$fetchData$2 timelineSleep$fetchData$2 = new TimelineSleep$fetchData$2(this.this$0, continuation);
        timelineSleep$fetchData$2.L$0 = obj;
        return timelineSleep$fetchData$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0146 A[LOOP:0: B:25:0x0140->B:27:0x0146, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Deferred deferredAsync$default2;
        Object objAwait;
        List list;
        List list2;
        Deferred deferred;
        Object objAwait2;
        Deferred deferred2;
        List<SleepDayFrgData> list3;
        Object objAwait3;
        List list4;
        List list5;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("TimelineSleep", "start get fetch sleep");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineSleep$fetchData$2$sleepDayFragsAsync$1(this.this$0, null), 3, null);
            Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineSleep$fetchData$2$snoreResultAsync$1(this.this$0, null), 3, null);
            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineSleep$fetchData$2$userInfoAsync$1(this.this$0, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = arrayList;
            this.L$2 = arrayList2;
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$4 = deferredAsync$default3;
            this.L$5 = deferredAsync$default2;
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                list = arrayList;
                list2 = arrayList2;
                deferred = deferredAsync$default3;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list5 = (List) this.L$7;
                List list6 = (List) this.L$6;
                List list7 = (List) this.L$2;
                list4 = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
                list2 = list7;
                list3 = list6;
                objAwait3 = obj;
                UserInfo userInfo = (UserInfo) objAwait3;
                int totalSleepTime = 0;
                for (SleepDayFrgData sleepDayFrgData : list3) {
                    totalSleepTime += sleepDayFrgData.getTotalSleepTime();
                    ce5 ce5Var = new ce5(NodeType.SLEEP, sleepDayFrgData.getSleepInTime(), sleepDayFrgData.getSleepOutTime() - 60000);
                    ce5Var.v(R$drawable.home_timeline_sleep);
                    ce5Var.u(R$drawable.home_timeline_sleep_bg);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(w0h.j(R$string.home_tl_sleep_desc), Arrays.copyOf(new Object[]{j55.b(sleepDayFrgData.getTotalSleepTime())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    ce5Var.t(str);
                    ce5Var.w(new Function0() { // from class: com.heytap.health.homev4.cards.timeline.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimelineSleep$fetchData$2.invokeSuspend$lambda$0();
                        }
                    });
                    list4.add(ce5Var);
                }
                this.this$0.j(list5, userInfo, totalSleepTime, list2);
                f2b.c("TimelineSleep", "sleep nodes result > " + list4);
                f2b.c("TimelineSleep", "sleep tags result > " + list2);
                return new TimelineData(list4, list2);
            }
            list3 = (List) this.L$6;
            deferred2 = (Deferred) this.L$5;
            deferred = (Deferred) this.L$4;
            Deferred deferred3 = (Deferred) this.L$3;
            List list8 = (List) this.L$2;
            List list9 = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            deferredAsync$default = deferred3;
            list2 = list8;
            list = list9;
            objAwait2 = obj;
            List list10 = (List) objAwait2;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = list;
            this.L$2 = list2;
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$6 = list3;
            this.L$7 = list10;
            this.label = 3;
            objAwait3 = deferred2.await(this);
            if (objAwait3 != coroutine_suspended) {
                list4 = list;
                list5 = list10;
                UserInfo userInfo2 = (UserInfo) objAwait3;
                int totalSleepTime2 = 0;
                while (r3.hasNext()) {
                }
                this.this$0.j(list5, userInfo2, totalSleepTime2, list2);
                f2b.c("TimelineSleep", "sleep nodes result > " + list4);
                f2b.c("TimelineSleep", "sleep tags result > " + list2);
                return new TimelineData(list4, list2);
            }
            return coroutine_suspended;
        }
        deferredAsync$default2 = (Deferred) this.L$5;
        Deferred deferred4 = (Deferred) this.L$4;
        Deferred deferred5 = (Deferred) this.L$3;
        list2 = (List) this.L$2;
        list = (List) this.L$1;
        ResultKt.throwOnFailure(obj);
        deferredAsync$default = deferred5;
        deferred = deferred4;
        objAwait = obj;
        List list11 = (List) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = list;
        this.L$2 = list2;
        this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$5 = deferredAsync$default2;
        this.L$6 = list11;
        this.label = 2;
        objAwait2 = deferred.await(this);
        if (objAwait2 != coroutine_suspended) {
            deferred2 = deferredAsync$default2;
            list3 = list11;
            List list102 = (List) objAwait2;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = list;
            this.L$2 = list2;
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$6 = list3;
            this.L$7 = list102;
            this.label = 3;
            objAwait3 = deferred2.await(this);
            if (objAwait3 != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TimelineData> continuation) {
        return ((TimelineSleep$fetchData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
