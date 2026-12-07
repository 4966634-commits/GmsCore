package com.heytap.health.wallet.entrance.vmodel;

import com.oplus.aiunit.vision.y1b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wallet.entrance.vmodel.CardPackageViewModel$getNfcState$1", f = "CardPackageViewModel.kt", i = {0, 0}, l = {63}, m = "invokeSuspend", n = {"$this$launch", "nfcStateJob"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class CardPackageViewModel$getNfcState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CardPackageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardPackageViewModel$getNfcState$1(CardPackageViewModel cardPackageViewModel, Continuation<? super CardPackageViewModel$getNfcState$1> continuation) {
        super(2, continuation);
        this.this$0 = cardPackageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CardPackageViewModel$getNfcState$1 cardPackageViewModel$getNfcState$1 = new CardPackageViewModel$getNfcState$1(this.this$0, continuation);
        cardPackageViewModel$getNfcState$1.L$0 = obj;
        return cardPackageViewModel$getNfcState$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            y1b.b(this.this$0.TAG, "Enter getNfcState");
            Deferred deferredZ = this.this$0.z(coroutineScope);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredZ);
            this.label = 1;
            obj = deferredZ.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0._initDevInfoState.postValue(DevInfoState.SUCCESS);
            return Unit.INSTANCE;
        }
        y1b.e(this.this$0.TAG, "get NFC state error");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CardPackageViewModel$getNfcState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
