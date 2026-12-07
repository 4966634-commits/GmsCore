package com.heytap.sports.record.details.cards;

import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.f2b;
import java.util.Map;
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
@DebugMetadata(c = "com.heytap.sports.record.details.cards.PaceCard$renderView$1$1$5", f = "PaceCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class PaceCard$renderView$1$1$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PaceCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaceCard$renderView$1$1$5(PaceCard paceCard, Continuation<? super PaceCard$renderView$1$1$5> continuation) {
        super(2, continuation);
        this.this$0 = paceCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaceCard$renderView$1$1$5(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<Integer, Integer> mapI0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SportChartDataViewModel viewModel = this.this$0.getViewModel();
        if (viewModel != null && (mapI0 = viewModel.i0(this.this$0.oneTimeSport)) != null) {
            PaceCard paceCard = this.this$0;
            if (!mapI0.isEmpty()) {
                paceCard.s0(mapI0);
            }
            f2b.c("PaceCard", "paceMap.size=" + mapI0.size());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaceCard$renderView$1$1$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
