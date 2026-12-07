package com.heytap.health.insight.singledimen.heartrate;

import com.oplus.aiunit.vision.q49;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.singledimen.heartrate.HeartRateModuleLogic$fetchHeartRateData$2", f = "HeartRateModuleLogic.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {95, 96}, m = "invokeSuspend", n = {"$this$supervisorScope", "statusBeanListAsync", "sleepIndexListAsync", "$this$supervisorScope", "statusBeanListAsync", "sleepIndexListAsync", "tempStatusBeanList"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class HeartRateModuleLogic$fetchHeartRateData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    final /* synthetic */ Ref.ObjectRef<List<q49>> $statusBeanList;
    final /* synthetic */ int $type;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ HeartRateModuleLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateModuleLogic$fetchHeartRateData$2(Ref.ObjectRef<List<q49>> objectRef, HeartRateModuleLogic heartRateModuleLogic, long j, long j2, int i, Continuation<? super HeartRateModuleLogic$fetchHeartRateData$2> continuation) {
        super(2, continuation);
        this.$statusBeanList = objectRef;
        this.this$0 = heartRateModuleLogic;
        this.$startTime = j;
        this.$endTime = j2;
        this.$type = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HeartRateModuleLogic$fetchHeartRateData$2 heartRateModuleLogic$fetchHeartRateData$2 = new HeartRateModuleLogic$fetchHeartRateData$2(this.$statusBeanList, this.this$0, this.$startTime, this.$endTime, this.$type, continuation);
        heartRateModuleLogic$fetchHeartRateData$2.L$0 = obj;
        return heartRateModuleLogic$fetchHeartRateData$2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Deferred deferredAsync$default2;
        Object objAwait;
        Object objAwait2;
        List list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new HeartRateModuleLogic$fetchHeartRateData$2$statusBeanListAsync$1(this.this$0, this.$startTime, this.$endTime, this.$type, null), 3, null);
            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new HeartRateModuleLogic$fetchHeartRateData$2$sleepIndexListAsync$1(this.this$0, this.$startTime, this.$endTime, this.$type, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$2 = deferredAsync$default2;
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$3;
            ResultKt.throwOnFailure(obj);
            objAwait2 = obj;
            Intrinsics.checkNotNullExpressionValue(objAwait2, "await(...)");
            this.$statusBeanList.element = this.this$0.i(list, (List) objAwait2);
            return Unit.INSTANCE;
        }
        deferredAsync$default2 = (Deferred) this.L$2;
        Deferred deferred = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        deferredAsync$default = deferred;
        objAwait = obj;
        Intrinsics.checkNotNullExpressionValue(objAwait, "await(...)");
        List list2 = (List) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
        this.L$3 = list2;
        this.label = 2;
        objAwait2 = deferredAsync$default2.await(this);
        if (objAwait2 != coroutine_suspended) {
            list = list2;
            Intrinsics.checkNotNullExpressionValue(objAwait2, "await(...)");
            this.$statusBeanList.element = this.this$0.i(list, (List) objAwait2);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HeartRateModuleLogic$fetchHeartRateData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
