package com.heytap.health.menstrual_period.view;

import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.utils.MPPointF;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/github/mikephil/charting/data/BarDataSet;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.view.CycleCandleChart$setCycleCandleData$1$dataSet$1", f = "CycleCandleChart.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CycleCandleChart$setCycleCandleData$1$dataSet$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BarDataSet>, Object> {
    final /* synthetic */ List<Pair<BarEntry, Integer>> $barEntries;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CycleCandleChart$setCycleCandleData$1$dataSet$1(List<? extends Pair<? extends BarEntry, Integer>> list, Continuation<? super CycleCandleChart$setCycleCandleData$1$dataSet$1> continuation) {
        super(2, continuation);
        this.$barEntries = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CycleCandleChart$setCycleCandleData$1$dataSet$1(this.$barEntries, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Pair<BarEntry, Integer> pair : this.$barEntries) {
            BarEntry barEntryComponent1 = pair.component1();
            arrayList.add(Boxing.boxInt(pair.component2().intValue()));
            arrayList2.add(barEntryComponent1);
        }
        BarDataSet barDataSet = new BarDataSet(arrayList2, "");
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        barDataSet.setColors(arrayList);
        barDataSet.setIconsOffset(MPPointF.getInstance(0.0f, 27.0f));
        return barDataSet;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BarDataSet> continuation) {
        return ((CycleCandleChart$setCycleCandleData$1$dataSet$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
