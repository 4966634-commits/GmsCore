package com.heytap.sports.record.details.cards;

import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.oplus.aiunit.vision.i55;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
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
@DebugMetadata(c = "com.heytap.sports.record.details.cards.BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1", f = "BurnFatAdvanceEfficiencyCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBurnFatAdvanceEfficiencyCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BurnFatAdvanceEfficiencyCard.kt\ncom/heytap/sports/record/details/cards/BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n1869#2,2:185\n*S KotlinDebug\n*F\n+ 1 BurnFatAdvanceEfficiencyCard.kt\ncom/heytap/sports/record/details/cards/BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1\n*L\n67#1:185,2\n*E\n"})
/* loaded from: classes7.dex */
public final class BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TimeStampedData> $list;
    final /* synthetic */ SportMetaData $metaData;
    int label;
    final /* synthetic */ BurnFatAdvanceEfficiencyCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1(List<? extends TimeStampedData> list, BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard, SportMetaData sportMetaData, Continuation<? super BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = burnFatAdvanceEfficiencyCard;
        this.$metaData = sportMetaData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1(this.$list, this.this$0, this.$metaData, continuation);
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
        BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard = this.this$0;
        for (TimeStampedData timeStampedData : list) {
            timeStampedData.setY(burnFatAdvanceEfficiencyCard.b0(timeStampedData.getY()));
            if (timeStampedData.getY() > burnFatAdvanceEfficiencyCard.maxHr) {
                burnFatAdvanceEfficiencyCard.maxHr = timeStampedData.getY();
            }
            arrayList.add(timeStampedData);
        }
        this.this$0.chartList.setValue(arrayList);
        this.this$0.proportion = this.$metaData.getTotalTime() == 0 ? 0 : (int) ((this.this$0.runExtra.getBestFatBurningDuration() * 100000) / this.$metaData.getTotalTime());
        BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard2 = this.this$0;
        String strB = i55.b(this.$metaData.getTotalTime(), "HH:mm:ss", TimeZone.getTimeZone("UTC"));
        Intrinsics.checkNotNullExpressionValue(strB, "dateFormat(...)");
        burnFatAdvanceEfficiencyCard2.totalDur = strB;
        BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard3 = this.this$0;
        String strB2 = i55.b(burnFatAdvanceEfficiencyCard3.runExtra.getBestFatBurningDuration() * 1000, "HH:mm:ss", TimeZone.getTimeZone("UTC"));
        Intrinsics.checkNotNullExpressionValue(strB2, "dateFormat(...)");
        burnFatAdvanceEfficiencyCard3.fatLossDur = strB2;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
