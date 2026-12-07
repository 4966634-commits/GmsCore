package com.heytap.databaseengineservice.store.business.menstrualcycle;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.account.DeleteUserDataBySceneReq;
import com.heytap.databaseengineservice.sync.responsebean.account.UserDataDeleteRecordRsp;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\r\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u0003*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/account/UserDataDeleteRecordRsp;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper$queryCloudDeleteTime$response$1", f = "MenstrualCycleDeleteHelper.kt", i = {}, l = {UserInfoProto$UserInfoCmdId.CID_RECEIVER_USER_INFO_FROM_DEVICE_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class MenstrualCycleDeleteHelper$queryCloudDeleteTime$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DBBaseResponse<UserDataDeleteRecordRsp>>, Object> {
    int label;

    public MenstrualCycleDeleteHelper$queryCloudDeleteTime$response$1(Continuation<? super MenstrualCycleDeleteHelper$queryCloudDeleteTime$response$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MenstrualCycleDeleteHelper$queryCloudDeleteTime$response$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        ocd<DBBaseResponse<UserDataDeleteRecordRsp>> ocdVarB = MenstrualCycleDeleteHelper.a.i().b(new DeleteUserDataBySceneReq(1));
        this.label = 1;
        Object objC = qeh.c(ocdVarB, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DBBaseResponse<UserDataDeleteRecordRsp>> continuation) {
        return ((MenstrualCycleDeleteHelper$queryCloudDeleteTime$response$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
