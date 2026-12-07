package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.step.R$id;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import java.time.LocalDate;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepTrentView$inflateSubView$1", f = "StepTrentView.kt", i = {0, 0, 0, 0, 0}, l = {65}, m = "invokeSuspend", n = {"subView", "lastStartDate", "lastEndDate", "startDate", "endDate"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes11.dex */
public final class StepTrentView$inflateSubView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FrameLayout $incomSubViewRoot;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ StepTrentView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepTrentView$inflateSubView$1(StepTrentView stepTrentView, FrameLayout frameLayout, Continuation<? super StepTrentView$inflateSubView$1> continuation) {
        super(2, continuation);
        this.this$0 = stepTrentView;
        this.$incomSubViewRoot = frameLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepTrentView$inflateSubView$1(this.this$0, this.$incomSubViewRoot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z;
        Object objW;
        LinearLayout linearLayout;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.g("StepDetailTrentView", "inflateSubView:" + Thread.currentThread().getName());
            View viewInflate = LayoutInflater.from(this.this$0.getContext()).inflate(this.this$0.y(), (ViewGroup) this.$incomSubViewRoot, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout2 = (LinearLayout) viewInflate;
            this.this$0.subViewRoot = linearLayout2;
            this.this$0.chartParent = (LinearLayout) linearLayout2.findViewById(R$id.chart_content);
            LinearLayout linearLayout3 = this.this$0.chartParent;
            if (linearLayout3 != null) {
                linearLayout3.removeAllViews();
            }
            WeekPair weekPairG = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.g(this.this$0.getMode());
            LocalDate beforeStartDate = weekPairG.getBeforeStartDate();
            LocalDate beforeEndDate = weekPairG.getBeforeEndDate();
            LocalDate startDate = weekPairG.getStartDate();
            LocalDate endDate = weekPairG.getEndDate();
            StepItemDataHandler stepItemDataHandler = this.this$0.dataHandler;
            Context context = this.this$0.getContext();
            BaseItemView.CARD_MODE mode = this.this$0.getMode();
            LocalDate localDateMinusDays = LocalDate.now().minusDays(6L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            ArrayList arrayList = new ArrayList();
            str = "StepDetailTrentView";
            ArrayList arrayList2 = new ArrayList();
            this.L$0 = linearLayout2;
            this.L$1 = SpillingKt.nullOutSpilledVariable(beforeStartDate);
            this.L$2 = SpillingKt.nullOutSpilledVariable(beforeEndDate);
            this.L$3 = SpillingKt.nullOutSpilledVariable(startDate);
            this.L$4 = SpillingKt.nullOutSpilledVariable(endDate);
            this.label = 1;
            z = true;
            objW = stepItemDataHandler.w(context, mode, beforeStartDate, beforeEndDate, localDateMinusDays, localDateNow, arrayList, arrayList2, false, (512 & 512) != 0 ? false : false, this);
            if (objW == coroutine_suspended) {
                return coroutine_suspended;
            }
            linearLayout = linearLayout2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LinearLayout linearLayout4 = (LinearLayout) this.L$0;
            ResultKt.throwOnFailure(obj);
            str = "StepDetailTrentView";
            z = true;
            linearLayout = linearLayout4;
            objW = obj;
        }
        WeekTrentChart.StepTrent stepTrent = (WeekTrentChart.StepTrent) objW;
        StepTrentView stepTrentView = this.this$0;
        stepTrentView.weekTrentChart = new WeekTrentChart.Builder(stepTrentView.getContext(), stepTrent, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null).drawRightLine(z).build();
        WeekTrentChart weekTrentChart = this.this$0.weekTrentChart;
        if (weekTrentChart != null) {
            weekTrentChart.setForceDarkAllowed(false);
        }
        LinearLayout linearLayout5 = this.this$0.chartParent;
        if (linearLayout5 != null) {
            linearLayout5.addView(this.this$0.weekTrentChart, new FrameLayout.LayoutParams(-1, oth.a(this.this$0.getContext(), 138.0f)));
        }
        this.$incomSubViewRoot.removeAllViews();
        this.$incomSubViewRoot.addView(linearLayout);
        f2b.g(str, "inflateSubView end:" + Thread.currentThread().getName());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepTrentView$inflateSubView$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
