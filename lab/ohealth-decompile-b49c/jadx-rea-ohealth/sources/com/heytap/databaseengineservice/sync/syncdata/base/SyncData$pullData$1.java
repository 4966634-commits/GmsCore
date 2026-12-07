package com.heytap.databaseengineservice.sync.syncdata.base;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.ocd;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.base.SyncData$pullData$1", f = "SyncData.kt", i = {1, 2}, l = {130, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 135}, m = "invokeSuspend", n = {"modifiedTimeVersions", "modifiedTimeVersions"}, s = {"L$0", "L$0"})
/* loaded from: classes8.dex */
public final class SyncData$pullData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<PullHealthDataVersionParamsNew, ocd<DBBaseResponse<VersionListRspBodyNewModify>>> $queryVersionList;
    final /* synthetic */ Function1<T, Unit> $saveData;
    final /* synthetic */ Function2<Long, Long, ocd<DBBaseResponse<T>>> $servicePullData;
    final /* synthetic */ boolean $supportLazyLoad;
    final /* synthetic */ Function1<T, List<Long>> $syncDoneVersion;
    final /* synthetic */ long $version;
    Object L$0;
    int label;
    final /* synthetic */ SyncData<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SyncData$pullData$1(SyncData<T> syncData, long j, Function1<? super PullHealthDataVersionParamsNew, ? extends ocd<DBBaseResponse<VersionListRspBodyNewModify>>> function1, boolean z, Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function2, Function1<? super T, Unit> function12, Function1<? super T, ? extends List<Long>> function13, Continuation<? super SyncData$pullData$1> continuation) {
        super(2, continuation);
        this.this$0 = syncData;
        this.$version = j;
        this.$queryVersionList = function1;
        this.$supportLazyLoad = z;
        this.$servicePullData = function2;
        this.$saveData = function12;
        this.$syncDoneVersion = function13;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SyncData$pullData$1(this.this$0, this.$version, this.$queryVersionList, this.$supportLazyLoad, this.$servicePullData, this.$saveData, this.$syncDoneVersion, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (r1.O(r2, r4, r5, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        if (r1.N(r3, r4, r5, r7) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SyncData<T> syncData = this.this$0;
            long j = this.$version;
            Function1<PullHealthDataVersionParamsNew, ocd<DBBaseResponse<VersionListRspBodyNewModify>>> function1 = this.$queryVersionList;
            this.label = 1;
            obj = syncData.P(j, function1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.J();
            this.this$0.x();
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        List list = (List) obj;
        SyncData<T> syncData2 = this.this$0;
        syncData2.Q(list, this.$supportLazyLoad, syncData2);
        if (this.this$0.getSupportVersions()) {
            SyncData<T> syncData3 = this.this$0;
            Function2<Long, Long, ocd<DBBaseResponse<T>>> function2 = this.$servicePullData;
            Function1<T, Unit> function12 = this.$saveData;
            Function1<T, List<Long>> function13 = this.$syncDoneVersion;
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.label = 2;
        } else {
            SyncData<T> syncData4 = this.this$0;
            Function2<Long, Long, ocd<DBBaseResponse<T>>> function22 = this.$servicePullData;
            Function1<T, Unit> function14 = this.$saveData;
            Function1<T, List<Long>> function15 = this.$syncDoneVersion;
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.label = 3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncData$pullData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
