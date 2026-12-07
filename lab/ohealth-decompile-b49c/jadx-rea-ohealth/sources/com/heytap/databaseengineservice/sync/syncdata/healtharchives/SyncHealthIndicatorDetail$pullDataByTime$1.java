package com.heytap.databaseengineservice.sync.syncdata.healtharchives;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.oplus.aiunit.vision.wm4;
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
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorDetail$pullDataByTime$1", f = "SyncHealthIndicatorDetail.kt", i = {0, 0, 0}, l = {89}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-SyncHealthIndicatorDetail$pullDataByTime$1$1"}, s = {"L$0", "L$2", "I$0"})
/* loaded from: classes8.dex */
public final class SyncHealthIndicatorDetail$pullDataByTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ PullSportHealthDataTimeParams $resReq;
    final /* synthetic */ long $startTime;
    int I$0;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SyncHealthIndicatorDetail this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncHealthIndicatorDetail$pullDataByTime$1(SyncHealthIndicatorDetail syncHealthIndicatorDetail, PullSportHealthDataTimeParams pullSportHealthDataTimeParams, long j, long j2, Continuation<? super SyncHealthIndicatorDetail$pullDataByTime$1> continuation) {
        super(2, continuation);
        this.this$0 = syncHealthIndicatorDetail;
        this.$resReq = pullSportHealthDataTimeParams;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncHealthIndicatorDetail$pullDataByTime$1 syncHealthIndicatorDetail$pullDataByTime$1 = new SyncHealthIndicatorDetail$pullDataByTime$1(this.this$0, this.$resReq, this.$startTime, this.$endTime, continuation);
        syncHealthIndicatorDetail$pullDataByTime$1.L$0 = obj;
        return syncHealthIndicatorDetail$pullDataByTime$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        SyncHealthIndicatorDetail syncHealthIndicatorDetail;
        SyncHealthIndicatorDetail syncHealthIndicatorDetail2;
        long j;
        long j2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                syncHealthIndicatorDetail = this.this$0;
                PullSportHealthDataTimeParams pullSportHealthDataTimeParams = this.$resReq;
                long j3 = this.$startTime;
                long j4 = this.$endTime;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = syncHealthIndicatorDetail;
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$3 = syncHealthIndicatorDetail;
                this.J$0 = j3;
                this.J$1 = j4;
                this.I$0 = 0;
                this.label = 1;
                obj = syncHealthIndicatorDetail.a0(pullSportHealthDataTimeParams, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                syncHealthIndicatorDetail2 = syncHealthIndicatorDetail;
                j = j3;
                j2 = j4;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = this.J$1;
                j = this.J$0;
                syncHealthIndicatorDetail = (SyncHealthIndicatorDetail) this.L$3;
                syncHealthIndicatorDetail2 = (SyncHealthIndicatorDetail) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            syncHealthIndicatorDetail.f0((List) ((DBBaseResponse) obj).getBody());
            syncHealthIndicatorDetail2.c.a(j, j2);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.c("SyncHealthIndicatorDetail", "pullDataByTime error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncHealthIndicatorDetail$pullDataByTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
