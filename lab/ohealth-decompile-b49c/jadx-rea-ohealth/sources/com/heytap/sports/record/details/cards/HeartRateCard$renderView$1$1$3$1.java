package com.heytap.sports.record.details.cards;

import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.HeartRateCard$renderView$1$1$3$1", f = "HeartRateCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHeartRateCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateCard.kt\ncom/heytap/sports/record/details/cards/HeartRateCard$renderView$1$1$3$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,425:1\n1869#2,2:426\n*S KotlinDebug\n*F\n+ 1 HeartRateCard.kt\ncom/heytap/sports/record/details/cards/HeartRateCard$renderView$1$1$3$1\n*L\n93#1:426,2\n*E\n"})
/* loaded from: classes7.dex */
public final class HeartRateCard$renderView$1$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TimeStampedData> $list;
    int label;
    final /* synthetic */ HeartRateCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeartRateCard$renderView$1$1$3$1(List<? extends TimeStampedData> list, HeartRateCard heartRateCard, Continuation<? super HeartRateCard$renderView$1$1$3$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = heartRateCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HeartRateCard$renderView$1$1$3$1(this.$list, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        List<TimeStampedData> list = this.$list;
        Intrinsics.checkNotNull(list);
        HeartRateCard heartRateCard = this.this$0;
        for (TimeStampedData timeStampedData : list) {
            timeStampedData.setY(heartRateCard.k0(timeStampedData.getY()));
            if (timeStampedData.getY() > heartRateCard.maxHr) {
                heartRateCard.maxHr = timeStampedData.getY();
            }
            arrayList.add(timeStampedData);
        }
        this.this$0.chartList.setValue(arrayList);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HeartRateCard$renderView$1$1$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
