package com.heytap.health.wallet.entrance.vmodel;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.wallet.model.response.ErrorResponse;
import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.oplus.aiunit.vision.f2b;
import com.oppo.wear.wallet.proto.SwipeIndexConfigProto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wallet.entrance.vmodel.EntranceTunningParamVm$getIndexPatamCfgFromDevice$1", f = "EntranceTunningParamVm.kt", i = {0, 0}, l = {180}, m = "invokeSuspend", n = {"configBuilder", DBTableConstants.BreathRateTable.CONFIG}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class EntranceTunningParamVm$getIndexPatamCfgFromDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $aid;
    final /* synthetic */ String $appCode;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ EntranceTunningParamVm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntranceTunningParamVm$getIndexPatamCfgFromDevice$1(String str, String str2, EntranceTunningParamVm entranceTunningParamVm, Continuation<? super EntranceTunningParamVm$getIndexPatamCfgFromDevice$1> continuation) {
        super(2, continuation);
        this.$aid = str;
        this.$appCode = str2;
        this.this$0 = entranceTunningParamVm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EntranceTunningParamVm$getIndexPatamCfgFromDevice$1(this.$aid, this.$appCode, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SwipeIndexConfigProto.SwipeIndexConfig.Builder builderNewBuilder = SwipeIndexConfigProto.SwipeIndexConfig.newBuilder();
            String str = this.$aid;
            if (str != null && str.length() != 0) {
                builderNewBuilder.setAid(this.$aid);
            }
            String str2 = this.$appCode;
            if (str2 != null && str2.length() != 0) {
                builderNewBuilder.setAppCode(this.$appCode);
            }
            SwipeIndexConfigProto.SwipeIndexConfig swipeIndexConfigBuild = builderNewBuilder.build();
            this.L$0 = SpillingKt.nullOutSpilledVariable(builderNewBuilder);
            this.L$1 = SpillingKt.nullOutSpilledVariable(swipeIndexConfigBuild);
            this.label = 1;
            obj = OperateCardRepositoryKt.g(swipeIndexConfigBuild, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SwipeIndexConfigProto.SwipeIndexConfig swipeIndexConfig = (SwipeIndexConfigProto.SwipeIndexConfig) obj;
        if (swipeIndexConfig == null || swipeIndexConfig.getState() != 1) {
            f2b.c("TunningParamVm", "getIndexPatamCfgFromDevice 哎呀！ 发送后手表文件解析异常，返回状态不对");
            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.setMessage(this.this$0.getGetFromWatchError());
            this.this$0.innerErrorResponse.postValue(errorResponse);
        } else {
            this.this$0.innerTotalIndex.postValue(Boxing.boxInt(swipeIndexConfig.getSumIndex()));
        }
        f2b.c("TunningParamVm", "getIndexPatamCfgFromDevice getCfgFromWatch?.state = " + (swipeIndexConfig != null ? Boxing.boxInt(swipeIndexConfig.getState()) : null));
        f2b.c("TunningParamVm", "getIndexPatamCfgFromDevice getCfgFromWatch.sumIndex = " + (swipeIndexConfig != null ? Boxing.boxInt(swipeIndexConfig.getSumIndex()) : null));
        this.this$0.innerLoading.postValue(Boxing.boxBoolean(false));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EntranceTunningParamVm$getIndexPatamCfgFromDevice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
