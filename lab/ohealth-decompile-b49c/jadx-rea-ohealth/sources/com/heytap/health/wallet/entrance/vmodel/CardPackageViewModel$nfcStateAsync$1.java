package com.heytap.health.wallet.entrance.vmodel;

import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y1b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wallet.entrance.vmodel.CardPackageViewModel$nfcStateAsync$1", f = "CardPackageViewModel.kt", i = {0}, l = {74}, m = "invokeSuspend", n = {"$this$async"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class CardPackageViewModel$nfcStateAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CardPackageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardPackageViewModel$nfcStateAsync$1(CardPackageViewModel cardPackageViewModel, Continuation<? super CardPackageViewModel$nfcStateAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = cardPackageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CardPackageViewModel$nfcStateAsync$1 cardPackageViewModel$nfcStateAsync$1 = new CardPackageViewModel$nfcStateAsync$1(this.this$0, continuation);
        cardPackageViewModel$nfcStateAsync$1.L$0 = obj;
        return cardPackageViewModel$nfcStateAsync$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String currActiveMac = lo4.managerApi.getCurrActiveMac();
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = OperateCardRepositoryKt.h(currActiveMac, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.this$0._initDevInfoState.postValue(DevInfoState.DISABLED);
                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
            }
        } catch (Exception e) {
            y1b.c(this.this$0.TAG, "exception encountered while getNfcEnable! e = " + e.getMessage());
            this.this$0._initDevInfoState.postValue(DevInfoState.DISABLED);
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        return Boxing.boxBoolean(true);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((CardPackageViewModel$nfcStateAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
