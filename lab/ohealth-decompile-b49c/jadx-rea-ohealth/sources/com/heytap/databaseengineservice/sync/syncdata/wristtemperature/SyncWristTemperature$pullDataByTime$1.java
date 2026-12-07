package com.heytap.databaseengineservice.sync.syncdata.wristtemperature;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.wristtemperature.WristTemperaturePOJO;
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
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.wristtemperature.SyncWristTemperature$pullDataByTime$1", f = "SyncWristTemperature.kt", i = {0, 0, 0}, l = {214}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u242", "$i$a$-runCatching-SyncWristTemperature$pullDataByTime$1$1"}, s = {"L$0", "L$2", "I$0"})
@SourceDebugExtension({"SMAP\nSyncWristTemperature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncWristTemperature.kt\ncom/heytap/databaseengineservice/sync/syncdata/wristtemperature/SyncWristTemperature$pullDataByTime$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1869#2,2:366\n*S KotlinDebug\n*F\n+ 1 SyncWristTemperature.kt\ncom/heytap/databaseengineservice/sync/syncdata/wristtemperature/SyncWristTemperature$pullDataByTime$1\n*L\n215#1:366,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncWristTemperature$pullDataByTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
    final /* synthetic */ SyncWristTemperature this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncWristTemperature$pullDataByTime$1(SyncWristTemperature syncWristTemperature, PullSportHealthDataTimeParams pullSportHealthDataTimeParams, long j, long j2, Continuation<? super SyncWristTemperature$pullDataByTime$1> continuation) {
        super(2, continuation);
        this.this$0 = syncWristTemperature;
        this.$resReq = pullSportHealthDataTimeParams;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncWristTemperature$pullDataByTime$1 syncWristTemperature$pullDataByTime$1 = new SyncWristTemperature$pullDataByTime$1(this.this$0, this.$resReq, this.$startTime, this.$endTime, continuation);
        syncWristTemperature$pullDataByTime$1.L$0 = obj;
        return syncWristTemperature$pullDataByTime$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        SyncWristTemperature syncWristTemperature;
        long j;
        long j2;
        Unit unit;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SyncWristTemperature syncWristTemperature2 = this.this$0;
                PullSportHealthDataTimeParams pullSportHealthDataTimeParams = this.$resReq;
                long j3 = this.$startTime;
                long j4 = this.$endTime;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = syncWristTemperature2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.J$0 = j3;
                this.J$1 = j4;
                this.I$0 = 0;
                this.label = 1;
                Object objN0 = syncWristTemperature2.n0(pullSportHealthDataTimeParams, this);
                if (objN0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objN0;
                syncWristTemperature = syncWristTemperature2;
                j = j3;
                j2 = j4;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = this.J$1;
                j = this.J$0;
                syncWristTemperature = (SyncWristTemperature) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) ((DBBaseResponse) obj).getBody();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((WristTemperaturePOJO) it.next()).setModifiedTimestamp(0L);
                }
                syncWristTemperature.s0(list);
                syncWristTemperature.c.a(j, j2);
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
            wm4.c("SyncWristTemperature", "pullDataByTime error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncWristTemperature$pullDataByTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
