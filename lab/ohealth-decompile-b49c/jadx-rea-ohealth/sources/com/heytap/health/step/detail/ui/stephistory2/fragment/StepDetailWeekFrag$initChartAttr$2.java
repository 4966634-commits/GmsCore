package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.widget.LinearLayout;
import com.github.mikephil.charting.data.BarData;
import com.heytap.health.step.R$id;
import com.heytap.health.step.detail.bean.StepChartType;
import com.oplus.aiunit.vision.z45;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailWeekFrag$initChartAttr$2", f = "StepDetailWeekFrag.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailWeekFrag$initChartAttr$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Float, ? extends Float>>, Object> {
    int label;
    final /* synthetic */ StepDetailWeekFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailWeekFrag$initChartAttr$2(StepDetailWeekFrag stepDetailWeekFrag, Continuation<? super StepDetailWeekFrag$initChartAttr$2> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailWeekFrag;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailWeekFrag$initChartAttr$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Float, ? extends Float>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Float, Float>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LinearLayout linearLayout = (LinearLayout) this.this$0.g0(R$id.week_loading_layout);
        if (linearLayout != null) {
            linearLayout.setVisibility(4);
        }
        this.this$0.V0().setTouchEnabled(true);
        this.this$0.V0().setXAxisMaximum(((BarData) this.this$0.V0().getData()).getXMax());
        this.this$0.V0().setVisibleXRange(6.0f, 6.0f);
        StepDetailWeekFrag stepDetailWeekFrag = this.this$0;
        return stepDetailWeekFrag.S1(z45.t(stepDetailWeekFrag.getJumpTime()), 6, StepChartType.WEEK);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Float, Float>> continuation) {
        return ((StepDetailWeekFrag$initChartAttr$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
