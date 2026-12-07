package com.heytap.databaseengineservice.sync.syncdata.snore;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.snore.SnoreOsaSumPOJO;
import com.oplus.aiunit.vision.wm4;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.snore.SyncSnoreOsaSum$pullDataByTime$1", f = "SyncSnoreOsaSum.kt", i = {0, 0, 0}, l = {124}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u242", "$i$a$-runCatching-SyncSnoreOsaSum$pullDataByTime$1$1"}, s = {"L$0", "L$2", "I$0"})
@SourceDebugExtension({"SMAP\nSyncSnoreOsaSum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSnoreOsaSum.kt\ncom/heytap/databaseengineservice/sync/syncdata/snore/SyncSnoreOsaSum$pullDataByTime$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,233:1\n1869#2,2:234\n*S KotlinDebug\n*F\n+ 1 SyncSnoreOsaSum.kt\ncom/heytap/databaseengineservice/sync/syncdata/snore/SyncSnoreOsaSum$pullDataByTime$1\n*L\n125#1:234,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncSnoreOsaSum$pullDataByTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ PullSportHealthDataTimeParams $resReq;
    final /* synthetic */ long $startTime;
    int I$0;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SyncSnoreOsaSum this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncSnoreOsaSum$pullDataByTime$1(SyncSnoreOsaSum syncSnoreOsaSum, PullSportHealthDataTimeParams pullSportHealthDataTimeParams, long j, long j2, Continuation<? super SyncSnoreOsaSum$pullDataByTime$1> continuation) {
        super(2, continuation);
        this.this$0 = syncSnoreOsaSum;
        this.$resReq = pullSportHealthDataTimeParams;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncSnoreOsaSum$pullDataByTime$1 syncSnoreOsaSum$pullDataByTime$1 = new SyncSnoreOsaSum$pullDataByTime$1(this.this$0, this.$resReq, this.$startTime, this.$endTime, continuation);
        syncSnoreOsaSum$pullDataByTime$1.L$0 = obj;
        return syncSnoreOsaSum$pullDataByTime$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        SyncSnoreOsaSum syncSnoreOsaSum;
        long j;
        long j2;
        Unit unit;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SyncSnoreOsaSum syncSnoreOsaSum2 = this.this$0;
                PullSportHealthDataTimeParams pullSportHealthDataTimeParams = this.$resReq;
                long j3 = this.$startTime;
                long j4 = this.$endTime;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = syncSnoreOsaSum2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.J$0 = j3;
                this.J$1 = j4;
                this.I$0 = 0;
                this.label = 1;
                Object objE0 = syncSnoreOsaSum2.e0(pullSportHealthDataTimeParams, this);
                if (objE0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objE0;
                syncSnoreOsaSum = syncSnoreOsaSum2;
                j = j3;
                j2 = j4;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = this.J$1;
                j = this.J$0;
                syncSnoreOsaSum = (SyncSnoreOsaSum) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) ((DBBaseResponse) obj).getBody();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((SnoreOsaSumPOJO) it.next()).setModifiedTimestamp(0L);
                }
                syncSnoreOsaSum.l0(list);
                syncSnoreOsaSum.c.a(j, j2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.c("SyncSnoreOsaSum", "pullDataByTime error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncSnoreOsaSum$pullDataByTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
