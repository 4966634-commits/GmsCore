package com.heytap.databaseengineservice.sync.syncdata.bloodsugar;

import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.bloodsugar.BloodSugarStatPOJO;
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
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugarStat$pushData$2", f = "SyncBloodSugarStat.kt", i = {0, 0, 0}, l = {122}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-SyncBloodSugarStat$pushData$2$1"}, s = {"L$0", "L$3", "I$0"})
/* loaded from: classes8.dex */
public final class SyncBloodSugarStat$pushData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<DBBloodSugarStat> $list;
    final /* synthetic */ List<BloodSugarStatPOJO> $pushPOJOList;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SyncBloodSugarStat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncBloodSugarStat$pushData$2(SyncBloodSugarStat syncBloodSugarStat, List<BloodSugarStatPOJO> list, List<DBBloodSugarStat> list2, Continuation<? super SyncBloodSugarStat$pushData$2> continuation) {
        super(2, continuation);
        this.this$0 = syncBloodSugarStat;
        this.$pushPOJOList = list;
        this.$list = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncBloodSugarStat$pushData$2 syncBloodSugarStat$pushData$2 = new SyncBloodSugarStat$pushData$2(this.this$0, this.$pushPOJOList, this.$list, continuation);
        syncBloodSugarStat$pushData$2.L$0 = obj;
        return syncBloodSugarStat$pushData$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        SyncBloodSugarStat syncBloodSugarStat;
        List<DBBloodSugarStat> list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SyncBloodSugarStat syncBloodSugarStat2 = this.this$0;
                List<BloodSugarStatPOJO> list2 = this.$pushPOJOList;
                List<DBBloodSugarStat> list3 = this.$list;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = syncBloodSugarStat2;
                this.L$2 = list3;
                this.L$3 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                Object objN0 = syncBloodSugarStat2.n0(list2, this);
                if (objN0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objN0;
                syncBloodSugarStat = syncBloodSugarStat2;
                list = list3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$2;
                syncBloodSugarStat = (SyncBloodSugarStat) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            PushSportHealthDataRspBody pushSportHealthDataRspBody = (PushSportHealthDataRspBody) ((DBBaseResponse) obj).getBody();
            wm4.c("SyncBloodSugarStat", "pushData result:" + pushSportHealthDataRspBody.getModifiedTime());
            syncBloodSugarStat.d0(list, pushSportHealthDataRspBody);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.c("SyncBloodSugarStat", "push data error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncBloodSugarStat$pushData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
