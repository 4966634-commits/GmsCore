package com.heytap.health.homev4.cards.timeline;

import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.r99;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineHeartRate$fetchData$2", f = "TimelineHeartRate.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {34, 35}, m = "invokeSuspend", n = {"$this$coroutineScope", "nodes", "tags", "heartRateWarningAsync", "fibrilWarnAsync", "$this$coroutineScope", "nodes", "tags", "heartRateWarningAsync", "fibrilWarnAsync", "heartRateWarningList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes10.dex */
public final class TimelineHeartRate$fetchData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TimelineData>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ TimelineHeartRate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineHeartRate$fetchData$2(TimelineHeartRate timelineHeartRate, Continuation<? super TimelineHeartRate$fetchData$2> continuation) {
        super(2, continuation);
        this.this$0 = timelineHeartRate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0() {
        u1.c().a("/heartrate/HeartRateHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TimelineHeartRate$fetchData$2 timelineHeartRate$fetchData$2 = new TimelineHeartRate$fetchData$2(this.this$0, continuation);
        timelineHeartRate$fetchData$2.L$0 = obj;
        return timelineHeartRate$fetchData$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0143 A[LOOP:1: B:30:0x013d->B:32:0x0143, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0175  */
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
        Object objAwait2;
        List<HeartRateWarning> list3;
        List list4;
        List list5;
        boolean z;
        Iterator it;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineHeartRate$fetchData$2$heartRateWarningAsync$1(this.this$0, null), 3, null);
            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineHeartRate$fetchData$2$fibrilWarnAsync$1(this.this$0, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = arrayList;
            this.L$2 = arrayList2;
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$4 = deferredAsync$default2;
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                list = arrayList;
                list2 = arrayList2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list3 = (List) this.L$5;
            list4 = (List) this.L$2;
            List list6 = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            list = list6;
            objAwait2 = obj;
            list5 = (List) objAwait2;
            Function0<Unit> function0 = new Function0() { // from class: com.heytap.health.homev4.cards.timeline.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimelineHeartRate$fetchData$2.invokeSuspend$lambda$0();
                }
            };
            z = false;
            for (HeartRateWarning heartRateWarning : list3) {
                if (heartRateWarning.getWarningHeartRateType() != 2) {
                    ce5 ce5Var = new ce5(NodeType.HEART_RATE, heartRateWarning.getStartTimestamp(), 0L, 4, null);
                    ce5Var.v(R$drawable.home_timeline_heartrate);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(w0h.j(R$string.home_tl_heart_rate_warning), Arrays.copyOf(new Object[]{Boxing.boxInt(heartRateWarning.getMinHeartRate()), Boxing.boxInt(heartRateWarning.getMaxHeartRate())}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    ce5Var.t(str);
                    ce5Var.w(function0);
                    list.add(ce5Var);
                }
                if (heartRateWarning.getWarningHeartRateType() == 1) {
                    z = true;
                }
            }
            if (z) {
                list4.add(new r99(w0h.j(R$string.home_tl_tag_heart_rate_rest), function0));
            }
            it = list5.iterator();
            while (it.hasNext()) {
                ce5 ce5Var2 = new ce5(NodeType.HEART_RATE, ((AtrialFibrilWarn) it.next()).getDataCreatedTimestamp(), 0L, 4, null);
                ce5Var2.v(R$drawable.home_timeline_heartrate);
                ce5Var2.t(w0h.j(R$string.home_tl_fibril_warn));
                ce5Var2.w(function0);
                list.add(ce5Var2);
            }
            if (!list5.isEmpty()) {
                list4.add(new r99(w0h.j(R$string.home_tl_tag_heart_rate_fibril), function0));
            }
            f2b.c("TimelineHeartRate", "heartRate nodes result > " + list);
            f2b.c("TimelineHeartRate", "heartRate tags result > " + list4);
            return new TimelineData(list, list4);
        }
        deferredAsync$default2 = (Deferred) this.L$4;
        Deferred deferred = (Deferred) this.L$3;
        list2 = (List) this.L$2;
        list = (List) this.L$1;
        ResultKt.throwOnFailure(obj);
        deferredAsync$default = deferred;
        objAwait = obj;
        List list7 = (List) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = list;
        this.L$2 = list2;
        this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        this.L$4 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
        this.L$5 = list7;
        this.label = 2;
        objAwait2 = deferredAsync$default2.await(this);
        if (objAwait2 != coroutine_suspended) {
            list3 = list7;
            list4 = list2;
            list5 = (List) objAwait2;
            Function0<Unit> function02 = new Function0() { // from class: com.heytap.health.homev4.cards.timeline.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimelineHeartRate$fetchData$2.invokeSuspend$lambda$0();
                }
            };
            z = false;
            while (r1.hasNext()) {
            }
            if (z) {
            }
            it = list5.iterator();
            while (it.hasNext()) {
            }
            if (!list5.isEmpty()) {
            }
            f2b.c("TimelineHeartRate", "heartRate nodes result > " + list);
            f2b.c("TimelineHeartRate", "heartRate tags result > " + list4);
            return new TimelineData(list, list4);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TimelineData> continuation) {
        return ((TimelineHeartRate$fetchData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
