package com.heytap.health.main.card;

import com.heytap.health.menstrual.inter.MenstrualService;
import java.util.List;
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
@DebugMetadata(c = "com.heytap.health.main.card.MenstrualPeriodCard$fetchData$1$1$1", f = "MenstrualPeriodCard.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class MenstrualPeriodCard$fetchData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ MenstrualPeriodCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualPeriodCard$fetchData$1$1$1(MenstrualPeriodCard menstrualPeriodCard, Continuation<? super MenstrualPeriodCard$fetchData$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = menstrualPeriodCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MenstrualPeriodCard$fetchData$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MenstrualPeriodCard menstrualPeriodCard;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MenstrualPeriodCard menstrualPeriodCard2 = this.this$0;
            MenstrualService menstrualServiceT = menstrualPeriodCard2.T();
            this.L$0 = menstrualPeriodCard2;
            this.label = 1;
            Object objW = menstrualServiceT.W(this);
            if (objW == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objW;
            menstrualPeriodCard = menstrualPeriodCard2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            menstrualPeriodCard = (MenstrualPeriodCard) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        menstrualPeriodCard.cycleList = (List) obj;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MenstrualPeriodCard$fetchData$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
