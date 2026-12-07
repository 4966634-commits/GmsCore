package com.heytap.health.main.protocol;

import com.heytap.health.main.protocol.UpdateAccountRegionHelper;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.f2b;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.main.protocol.UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1", f = "UpdateAccountRegionHelper.kt", i = {0, 0, 0}, l = {206}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1$1"}, s = {"L$0", "L$1", "I$0"})
@SourceDebugExtension({"SMAP\nUpdateAccountRegionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateAccountRegionHelper.kt\ncom/heytap/health/main/protocol/UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,469:1\n1#2:470\n*E\n"})
/* loaded from: classes10.dex */
public final class UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    public UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1(Continuation<? super UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1 updateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1 = new UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1(continuation);
        updateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1.L$0 = obj;
        return updateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                UpdateAccountRegionHelper.b bVar = (UpdateAccountRegionHelper.b) k3h.b(UpdateAccountRegionHelper.b.class);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                obj = bVar.b(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            f2b.c("UpdateAccountHelper", "updateUserRegisterCountrySyncFlag response " + ((BaseResponse) obj));
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
