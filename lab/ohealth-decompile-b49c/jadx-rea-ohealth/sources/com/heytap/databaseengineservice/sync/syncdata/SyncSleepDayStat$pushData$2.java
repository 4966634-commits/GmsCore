package com.heytap.databaseengineservice.sync.syncdata;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SleepDayStatPOJO;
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
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.SyncSleepDayStat$pushData$2", f = "SyncSleepDayStat.kt", i = {0}, l = {Opcodes.IFLE}, m = "invokeSuspend", n = {"$i$a$-runCatching-SyncSleepDayStat$pushData$2$1"}, s = {"I$0"})
/* loaded from: classes8.dex */
public final class SyncSleepDayStat$pushData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<DBSleepDayStat> $list;
    final /* synthetic */ List<SleepDayStatPOJO> $pushPOJOList;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SyncSleepDayStat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncSleepDayStat$pushData$2(SyncSleepDayStat syncSleepDayStat, List<SleepDayStatPOJO> list, List<DBSleepDayStat> list2, Continuation<? super SyncSleepDayStat$pushData$2> continuation) {
        super(2, continuation);
        this.this$0 = syncSleepDayStat;
        this.$pushPOJOList = list;
        this.$list = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SyncSleepDayStat$pushData$2(this.this$0, this.$pushPOJOList, this.$list, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        SyncSleepDayStat syncSleepDayStat;
        List<DBSleepDayStat> list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SyncSleepDayStat syncSleepDayStat2 = this.this$0;
                List<SleepDayStatPOJO> list2 = this.$pushPOJOList;
                List<DBSleepDayStat> list3 = this.$list;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = syncSleepDayStat2;
                this.L$1 = list3;
                this.I$0 = 0;
                this.label = 1;
                Object objW0 = syncSleepDayStat2.w0(list2, this);
                if (objW0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objW0;
                syncSleepDayStat = syncSleepDayStat2;
                list = list3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$1;
                syncSleepDayStat = (SyncSleepDayStat) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            PushSportHealthDataRspBody pushSportHealthDataRspBody = (PushSportHealthDataRspBody) ((DBBaseResponse) obj).getBody();
            wm4.c("SyncSleepDayStat", "pushData result:" + pushSportHealthDataRspBody.getModifiedTime());
            syncSleepDayStat.l0(list, pushSportHealthDataRspBody);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.c("SyncSleepDayStat", "push data error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncSleepDayStat$pushData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
