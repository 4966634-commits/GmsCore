package com.heytap.health.cardiovascular.viewmodel;

import androidx.compose.runtime.MutableState;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.viewmodel.CardiovascularPrepareViewModel$syncState$1", f = "CardiovascularPrepareViewModel.kt", i = {}, l = {59, 61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class CardiovascularPrepareViewModel$syncState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ CardiovascularPrepareViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularPrepareViewModel$syncState$1(CardiovascularPrepareViewModel cardiovascularPrepareViewModel, Continuation<? super CardiovascularPrepareViewModel$syncState$1> continuation) {
        super(2, continuation);
        this.this$0 = cardiovascularPrepareViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardiovascularPrepareViewModel$syncState$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState mutableStateV;
        MutableState mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateV = this.this$0.v();
            CardiovascularPrepareViewModel cardiovascularPrepareViewModel = this.this$0;
            this.L$0 = mutableStateV;
            this.label = 1;
            obj = cardiovascularPrepareViewModel.p(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
            mutableState.setValue(obj);
            return Unit.INSTANCE;
        }
        mutableStateV = (MutableState) this.L$0;
        ResultKt.throwOnFailure(obj);
        mutableStateV.setValue(obj);
        MutableState<Boolean> mutableStateS = this.this$0.s();
        CardiovascularUtil cardiovascularUtil = CardiovascularUtil.a;
        this.L$0 = mutableStateS;
        this.label = 2;
        Object objF = cardiovascularUtil.f(this);
        if (objF != coroutine_suspended) {
            obj = objF;
            mutableState = mutableStateS;
            mutableState.setValue(obj);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CardiovascularPrepareViewModel$syncState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
