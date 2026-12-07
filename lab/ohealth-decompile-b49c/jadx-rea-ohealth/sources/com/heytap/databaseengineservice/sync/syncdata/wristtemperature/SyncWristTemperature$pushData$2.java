package com.heytap.databaseengineservice.sync.syncdata.wristtemperature;

import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.wristtemperature.WristTemperaturePOJO;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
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
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.wristtemperature.SyncWristTemperature$pushData$2", f = "SyncWristTemperature.kt", i = {0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-SyncWristTemperature$pushData$2$1"}, s = {"L$0", "L$3", "I$0"})
/* loaded from: classes8.dex */
public final class SyncWristTemperature$pushData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<List<DBWristTemperature>> $list;
    final /* synthetic */ List<WristTemperaturePOJO> $pushPOJOList;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SyncWristTemperature this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SyncWristTemperature$pushData$2(SyncWristTemperature syncWristTemperature, List<WristTemperaturePOJO> list, List<? extends List<DBWristTemperature>> list2, Continuation<? super SyncWristTemperature$pushData$2> continuation) {
        super(2, continuation);
        this.this$0 = syncWristTemperature;
        this.$pushPOJOList = list;
        this.$list = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncWristTemperature$pushData$2 syncWristTemperature$pushData$2 = new SyncWristTemperature$pushData$2(this.this$0, this.$pushPOJOList, this.$list, continuation);
        syncWristTemperature$pushData$2.L$0 = obj;
        return syncWristTemperature$pushData$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        SyncWristTemperature syncWristTemperature;
        List<List<DBWristTemperature>> list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SyncWristTemperature syncWristTemperature2 = this.this$0;
                List<WristTemperaturePOJO> list2 = this.$pushPOJOList;
                List<List<DBWristTemperature>> list3 = this.$list;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = syncWristTemperature2;
                this.L$2 = list3;
                this.L$3 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                Object objV0 = syncWristTemperature2.v0(list2, this);
                if (objV0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objV0;
                syncWristTemperature = syncWristTemperature2;
                list = list3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$2;
                syncWristTemperature = (SyncWristTemperature) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            PushSportHealthDataRspBody pushSportHealthDataRspBody = (PushSportHealthDataRspBody) ((DBBaseResponse) obj).getBody();
            wm4.c("SyncWristTemperature", "pushData result:" + pushSportHealthDataRspBody.getModifiedTime());
            syncWristTemperature.m0(list, pushSportHealthDataRspBody);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.c("SyncWristTemperature", "push data error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncWristTemperature$pushData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
