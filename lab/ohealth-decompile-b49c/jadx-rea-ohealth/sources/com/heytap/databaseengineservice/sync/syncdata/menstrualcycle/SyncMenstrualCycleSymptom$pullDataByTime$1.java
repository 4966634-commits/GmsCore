package com.heytap.databaseengineservice.sync.syncdata.menstrualcycle;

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
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByTime$1", f = "SyncMenstrualCycleSymptom.kt", i = {0, 0, 0}, l = {175}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-SyncMenstrualCycleSymptom$pullDataByTime$1$1"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes8.dex */
public final class SyncMenstrualCycleSymptom$pullDataByTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PullSportHealthDataTimeParams $resReq;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SyncMenstrualCycleSymptom this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncMenstrualCycleSymptom$pullDataByTime$1(SyncMenstrualCycleSymptom syncMenstrualCycleSymptom, PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super SyncMenstrualCycleSymptom$pullDataByTime$1> continuation) {
        super(2, continuation);
        this.this$0 = syncMenstrualCycleSymptom;
        this.$resReq = pullSportHealthDataTimeParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncMenstrualCycleSymptom$pullDataByTime$1 syncMenstrualCycleSymptom$pullDataByTime$1 = new SyncMenstrualCycleSymptom$pullDataByTime$1(this.this$0, this.$resReq, continuation);
        syncMenstrualCycleSymptom$pullDataByTime$1.L$0 = obj;
        return syncMenstrualCycleSymptom$pullDataByTime$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        SyncMenstrualCycleSymptom syncMenstrualCycleSymptom;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SyncMenstrualCycleSymptom syncMenstrualCycleSymptom2 = this.this$0;
                PullSportHealthDataTimeParams pullSportHealthDataTimeParams = this.$resReq;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$2 = syncMenstrualCycleSymptom2;
                this.I$0 = 0;
                this.label = 1;
                Object objL = syncMenstrualCycleSymptom2.L(pullSportHealthDataTimeParams, this);
                if (objL == coroutine_suspended) {
                    return coroutine_suspended;
                }
                syncMenstrualCycleSymptom = syncMenstrualCycleSymptom2;
                obj = objL;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                syncMenstrualCycleSymptom = (SyncMenstrualCycleSymptom) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            syncMenstrualCycleSymptom.R((List) ((DBBaseResponse) obj).getBody());
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.c("SyncMenstrualCycleSymptom", "pullDataByTime error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncMenstrualCycleSymptom$pullDataByTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
