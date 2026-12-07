package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.R$string;
import com.oplus.aiunit.vision.StepStat;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$refreshDesc$2", f = "StepReachGoalView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepReachGoalView$refreshDesc$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<StepStat> $afterStepStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStepStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepReachGoalView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView$refreshDesc$2(StepReachGoalView stepReachGoalView, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, List<StepStat> list, List<StepStat> list2, Continuation<? super StepReachGoalView$refreshDesc$2> continuation) {
        super(2, continuation);
        this.this$0 = stepReachGoalView;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
        this.$beforeStepStatList = list;
        this.$afterStepStatList = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(StepReachGoalView stepReachGoalView, List list, List list2, String str, TextView textView, TextView textView2, TextView textView3, TextView textView4, Drawable drawable, Drawable drawable2, Drawable drawable3) throws Resources.NotFoundException {
        int iF = stepReachGoalView.F(list);
        int iF2 = stepReachGoalView.F(list2);
        if (iF == 0 && iF2 == 0) {
            StepItemDataHandler stepItemDataHandler = stepReachGoalView.dataHandler;
            String string = stepReachGoalView.getContext().getString(R$string.step_reach_goal_days_constant);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(stepItemDataHandler.e(string, drawable3));
            textView2.setText(stepReachGoalView.dataHandler.t(stepReachGoalView.getContext(), R$plurals.step_reach_goal_days_total_same, iF2));
            textView3.setVisibility(8);
            textView4.setVisibility(8);
            return Unit.INSTANCE;
        }
        textView4.setVisibility(8);
        textView2.setVisibility(0);
        textView3.setVisibility(8);
        if (iF < iF2) {
            textView.setText(stepReachGoalView.dataHandler.e(stepReachGoalView.dataHandler.t(stepReachGoalView.getContext(), R$plurals.step_reach_goal_days_increase, iF2 - iF), drawable));
            textView2.setText(stepReachGoalView.dataHandler.u(stepReachGoalView.getContext(), R$plurals.step_reach_goal_days_total, iF2, str));
        } else if (iF == iF2) {
            StepItemDataHandler stepItemDataHandler2 = stepReachGoalView.dataHandler;
            String string2 = stepReachGoalView.getContext().getString(R$string.step_reach_goal_days_constant);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            textView.setText(stepItemDataHandler2.e(string2, drawable3));
            textView2.setText(stepReachGoalView.dataHandler.t(stepReachGoalView.getContext(), R$plurals.step_reach_goal_days_total_same, iF2));
        } else {
            textView.setText(stepReachGoalView.dataHandler.e(stepReachGoalView.dataHandler.t(stepReachGoalView.getContext(), R$plurals.step_reach_goal_days_decrease, iF - iF2), drawable2));
            textView2.setText(stepReachGoalView.dataHandler.u(stepReachGoalView.getContext(), R$plurals.step_reach_goal_days_total, iF2, str));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepReachGoalView$refreshDesc$2(this.this$0, this.$beforeStartDate, this.$beforeEndDate, this.$startDate, this.$endDate, this.$beforeStepStatList, this.$afterStepStatList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String strP = this.this$0.dataHandler.p(this.this$0.getContext(), true, this.$beforeStartDate, this.$beforeEndDate);
        final String strP2 = this.this$0.dataHandler.p(this.this$0.getContext(), false, this.$startDate, this.$endDate);
        StepItemDataHandler stepItemDataHandler = this.this$0.dataHandler;
        View view = this.this$0.subViewRoot;
        final StepReachGoalView stepReachGoalView = this.this$0;
        final List<StepStat> list = this.$beforeStepStatList;
        final List<StepStat> list2 = this.$afterStepStatList;
        stepItemDataHandler.A(view, new Function7() { // from class: com.heytap.health.step.detail.ui.stephistory2.detailitem.h
            @Override // kotlin.jvm.functions.Function7
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
                return StepReachGoalView$refreshDesc$2.invokeSuspend$lambda$0(stepReachGoalView, list, list2, strP2, (TextView) obj2, (TextView) obj3, (TextView) obj4, (TextView) obj5, (Drawable) obj6, (Drawable) obj7, (Drawable) obj8);
            }
        });
        View view2 = this.this$0.subViewRoot;
        TextView textView = view2 != null ? (TextView) view2.findViewById(R$id.before_text) : null;
        View view3 = this.this$0.subViewRoot;
        TextView textView2 = view3 != null ? (TextView) view3.findViewById(R$id.after_text) : null;
        if (textView != null) {
            textView.setText(strP);
        }
        if (textView2 != null) {
            textView2.setText(strP2);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepReachGoalView$refreshDesc$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
