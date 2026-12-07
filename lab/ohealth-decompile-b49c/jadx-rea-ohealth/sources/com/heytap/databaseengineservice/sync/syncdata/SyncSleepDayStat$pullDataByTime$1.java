package com.heytap.databaseengineservice.sync.syncdata;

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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.SyncSleepDayStat$pullDataByTime$1", f = "SyncSleepDayStat.kt", i = {0}, l = {172}, m = "invokeSuspend", n = {"$i$a$-runCatching-SyncSleepDayStat$pullDataByTime$1$1"}, s = {"I$0"})
/* loaded from: classes8.dex */
public final class SyncSleepDayStat$pullDataByTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PullSportHealthDataTimeParams $resReq;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ SyncSleepDayStat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncSleepDayStat$pullDataByTime$1(SyncSleepDayStat syncSleepDayStat, PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super SyncSleepDayStat$pullDataByTime$1> continuation) {
        super(2, continuation);
        this.this$0 = syncSleepDayStat;
        this.$resReq = pullSportHealthDataTimeParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SyncSleepDayStat$pullDataByTime$1(this.this$0, this.$resReq, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        SyncSleepDayStat syncSleepDayStat;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SyncSleepDayStat syncSleepDayStat2 = this.this$0;
                PullSportHealthDataTimeParams pullSportHealthDataTimeParams = this.$resReq;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = syncSleepDayStat2;
                this.I$0 = 0;
                this.label = 1;
                Object objM0 = syncSleepDayStat2.m0(pullSportHealthDataTimeParams, this);
                if (objM0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objM0;
                syncSleepDayStat = syncSleepDayStat2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                syncSleepDayStat = (SyncSleepDayStat) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            syncSleepDayStat.r0((List) ((DBBaseResponse) obj).getBody());
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.c("SyncSleepDayStat", "pullDataByTime error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncSleepDayStat$pullDataByTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
