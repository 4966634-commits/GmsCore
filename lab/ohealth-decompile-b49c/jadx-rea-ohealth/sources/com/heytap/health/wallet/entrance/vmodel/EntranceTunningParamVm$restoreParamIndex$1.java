package com.heytap.health.wallet.entrance.vmodel;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.wallet.model.response.ErrorResponse;
import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.oplus.aiunit.vision.y1b;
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
@DebugMetadata(c = "com.heytap.health.wallet.entrance.vmodel.EntranceTunningParamVm$restoreParamIndex$1", f = "EntranceTunningParamVm.kt", i = {0, 0}, l = {110}, m = "invokeSuspend", n = {"configBuilder", DBTableConstants.BreathRateTable.CONFIG}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class EntranceTunningParamVm$restoreParamIndex$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $aid;
    final /* synthetic */ String $appCode;
    final /* synthetic */ int $index;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ EntranceTunningParamVm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntranceTunningParamVm$restoreParamIndex$1(EntranceTunningParamVm entranceTunningParamVm, String str, String str2, int i, Continuation<? super EntranceTunningParamVm$restoreParamIndex$1> continuation) {
        super(2, continuation);
        this.this$0 = entranceTunningParamVm;
        this.$aid = str;
        this.$appCode = str2;
        this.$index = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EntranceTunningParamVm$restoreParamIndex$1(this.this$0, this.$aid, this.$appCode, this.$index, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.innerLoading.postValue(Boxing.boxBoolean(true));
            SwipeIndexConfigProto.SwipeIndexConfig.Builder builderNewBuilder = SwipeIndexConfigProto.SwipeIndexConfig.newBuilder();
            String str = this.$aid;
            if (str != null && str.length() != 0) {
                builderNewBuilder.setAid(this.$aid);
            }
            String str2 = this.$appCode;
            if (str2 != null && str2.length() != 0) {
                builderNewBuilder.setAppCode(this.$appCode);
            }
            builderNewBuilder.setCurrentIndex(this.$index);
            SwipeIndexConfigProto.SwipeIndexConfig swipeIndexConfigBuild = builderNewBuilder.build();
            this.L$0 = SpillingKt.nullOutSpilledVariable(builderNewBuilder);
            this.L$1 = SpillingKt.nullOutSpilledVariable(swipeIndexConfigBuild);
            this.label = 1;
            obj = OperateCardRepositoryKt.m(swipeIndexConfigBuild, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        y1b.b("TunningParamVm", "restoreParamIndex setIndexToWatch = " + zBooleanValue);
        if (zBooleanValue) {
            this.this$0.innerLoading.postValue(Boxing.boxBoolean(false));
            this.this$0.innerRestoreIndexSuccess.postValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setMessage(this.this$0.getSendToWatchError());
        this.this$0.innerErrorResponse.postValue(errorResponse);
        this.this$0.innerRestoreIndexSuccess.postValue(Boxing.boxBoolean(false));
        this.this$0.innerLoading.postValue(Boxing.boxBoolean(false));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EntranceTunningParamVm$restoreParamIndex$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
