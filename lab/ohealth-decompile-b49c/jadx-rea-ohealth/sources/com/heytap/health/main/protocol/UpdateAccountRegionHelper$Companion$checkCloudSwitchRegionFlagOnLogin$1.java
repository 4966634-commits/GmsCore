package com.heytap.health.main.protocol;

import com.heytap.health.main.protocol.UpdateAccountRegionHelper;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.k3h;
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
@DebugMetadata(c = "com.heytap.health.main.protocol.UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1", f = "UpdateAccountRegionHelper.kt", i = {0, 0, 0}, l = {120}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1$1"}, s = {"L$0", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $ssoid;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1(String str, Continuation<? super UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1> continuation) {
        super(2, continuation);
        this.$ssoid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1 updateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1 = new UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1(this.$ssoid, continuation);
        updateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1.L$0 = obj;
        return updateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        String str;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str2 = this.$ssoid;
                Result.Companion companion = Result.INSTANCE;
                UpdateAccountRegionHelper.b bVar = (UpdateAccountRegionHelper.b) k3h.b(UpdateAccountRegionHelper.b.class);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = str2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                Object objA = bVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objA;
                str = str2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            f2b.c("UpdateAccountHelper", "checkCloudSwitchRegionFlagOnLogin " + baseResponse);
            if (baseResponse.isSuccess()) {
                UpdateAccountRegionHelper.QueryResult queryResult = (UpdateAccountRegionHelper.QueryResult) baseResponse.getBody();
                f2b.c("UpdateAccountHelper", "checkCloudSwitchRegionFlagOnLogin result " + queryResult);
                if (queryResult != null && queryResult.getSyncFlag() == 0) {
                    UpdateAccountRegionHelper.INSTANCE.m();
                }
                hnh.m("APP_UPDATE_ACCOUNT_REGION").H("record_error" + str);
            } else {
                UpdateAccountRegionHelper.INSTANCE.w(false);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.h("UpdateAccountHelper", "checkCloudSwitchRegionFlagOnLogin onFailure " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
            UpdateAccountRegionHelper.INSTANCE.w(false);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
