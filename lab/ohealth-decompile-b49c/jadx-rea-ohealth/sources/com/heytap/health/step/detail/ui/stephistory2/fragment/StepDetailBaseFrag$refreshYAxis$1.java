package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.oplus.aiunit.vision.a8l;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$refreshYAxis$1", f = "StepDetailBaseFrag.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailBaseFrag$refreshYAxis$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $highX;
    final /* synthetic */ float $lowX;
    int label;
    final /* synthetic */ StepDetailBaseFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailBaseFrag$refreshYAxis$1(StepDetailBaseFrag stepDetailBaseFrag, float f, float f2, Continuation<? super StepDetailBaseFrag$refreshYAxis$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailBaseFrag;
        this.$lowX = f;
        this.$highX = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailBaseFrag$refreshYAxis$1(this.this$0, this.$lowX, this.$highX, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        a8l chartAttrHelper = this.this$0.getChartAttrHelper();
        float fK = chartAttrHelper != null ? chartAttrHelper.k(this.$lowX, this.$highX) : RangesKt.coerceAtLeast(((BarData) this.this$0.V0().getData()).getYMax(), 0.0f);
        f2b.o("StepDetailYear", "refreshYAxis " + this.$lowX + "-" + this.$highX + ",yMax:" + fK + ",min:" + ((BarData) this.this$0.V0().getData()).getYMin());
        int entryCount = ((IBarDataSet) ((BarData) this.this$0.V0().getData()).getDataSetByIndex(0)).getEntryCount();
        StringBuilder sb = new StringBuilder();
        sb.append("chart data size:");
        sb.append(entryCount);
        f2b.o("StepDetailBaseFrag", sb.toString());
        a8l chartAttrHelper2 = this.this$0.getChartAttrHelper();
        if (chartAttrHelper2 != null) {
            chartAttrHelper2.E(this.this$0.Z0(), fK);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailBaseFrag$refreshYAxis$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
