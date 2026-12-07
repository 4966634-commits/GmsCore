package com.heytap.sports.record.details.cards;

import android.content.Context;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ni7;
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
@DebugMetadata(c = "com.heytap.sports.record.details.cards.NewFatReduceCard$renderView$1$1$2$1", f = "NewFatReduceCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNewFatReduceCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewFatReduceCard.kt\ncom/heytap/sports/record/details/cards/NewFatReduceCard$renderView$1$1$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,173:1\n1869#2,2:174\n*S KotlinDebug\n*F\n+ 1 NewFatReduceCard.kt\ncom/heytap/sports/record/details/cards/NewFatReduceCard$renderView$1$1$2$1\n*L\n66#1:174,2\n*E\n"})
/* loaded from: classes7.dex */
public final class NewFatReduceCard$renderView$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<TimeStampedData> $list;
    final /* synthetic */ SportMetaData $metaData;
    int label;
    final /* synthetic */ NewFatReduceCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NewFatReduceCard$renderView$1$1$2$1(List<? extends TimeStampedData> list, NewFatReduceCard newFatReduceCard, SportMetaData sportMetaData, Context context, Continuation<? super NewFatReduceCard$renderView$1$1$2$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = newFatReduceCard;
        this.$metaData = sportMetaData;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewFatReduceCard$renderView$1$1$2$1(this.$list, this.this$0, this.$metaData, this.$context, continuation);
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
        NewFatReduceCard newFatReduceCard = this.this$0;
        for (TimeStampedData timeStampedData : list) {
            timeStampedData.setY(newFatReduceCard.d0(timeStampedData.getY()));
            if (timeStampedData.getY() > newFatReduceCard.maxHr) {
                newFatReduceCard.maxHr = timeStampedData.getY();
            }
            arrayList.add(timeStampedData);
        }
        this.this$0.proportion = (int) ((r0.runExtra.getFatTime() * 100000) / this.$metaData.getTotalTime());
        NewFatReduceCard newFatReduceCard2 = this.this$0;
        String strB = i55.b(newFatReduceCard2.runExtra.getFatTime() * 1000, "HH:mm:ss", TimeZone.getTimeZone("UTC"));
        Intrinsics.checkNotNullExpressionValue(strB, "dateFormat(...)");
        newFatReduceCard2.fatLossDur = strB;
        this.this$0.fatLossCal = this.$metaData.getTotalCalories() / 1000;
        Context context = this.$context;
        if (context != null) {
            NewFatReduceCard newFatReduceCard3 = this.this$0;
            String string = context.getString(ni7.a.a(newFatReduceCard3.proportion));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            newFatReduceCard3.fatLossTitle = string;
        }
        this.this$0.chartList.setValue(arrayList);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NewFatReduceCard$renderView$1$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
