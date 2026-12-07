package com.heytap.sports.home;

import com.oplus.aiunit.vision.f1l;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.Result;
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
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$keepTabSwitch$1", f = "SportsHomeViewModel.kt", i = {0, 0, 0}, l = {471}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-SportsHomeViewModel$keepTabSwitch$1$1"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel$keepTabSwitch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SportsHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeViewModel$keepTabSwitch$1(SportsHomeViewModel sportsHomeViewModel, Continuation<? super SportsHomeViewModel$keepTabSwitch$1> continuation) {
        super(2, continuation);
        this.this$0 = sportsHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportsHomeViewModel$keepTabSwitch$1 sportsHomeViewModel$keepTabSwitch$1 = new SportsHomeViewModel$keepTabSwitch$1(this.this$0, continuation);
        sportsHomeViewModel$keepTabSwitch$1.L$0 = obj;
        return sportsHomeViewModel$keepTabSwitch$1;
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
                SportsHomeViewModel sportsHomeViewModel = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                f1l f1lVar = sportsHomeViewModel.keepRepository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                obj = f1lVar.c(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        SportsHomeViewModel sportsHomeViewModel2 = this.this$0;
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            boolean zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
            f2b.o("SportsHomeViewModel", "keepTabSwitch:" + zBooleanValue);
            if (!zBooleanValue) {
                sportsHomeViewModel2.M().postValue(Boxing.boxBoolean(false));
            }
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("SportsHomeViewModel", "queryKeepTabSwitch onFailure:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeViewModel$keepTabSwitch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
