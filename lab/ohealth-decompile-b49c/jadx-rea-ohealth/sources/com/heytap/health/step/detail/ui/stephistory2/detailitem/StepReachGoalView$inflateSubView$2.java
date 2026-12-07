package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$inflateSubView$2", f = "StepReachGoalView.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {119, 157, 165}, m = "invokeSuspend", n = {"subView", "lastStartDate", "lastEndDate", "startDate", "endDate", "subView", "lastStartDate", "lastEndDate", "startDate", "endDate", "attachParent", "pending", "$i$a$-let-StepReachGoalView$inflateSubView$2$1", "subView", "lastStartDate", "lastEndDate", "startDate", "endDate", "attachParent", "pending", "$i$a$-let-StepReachGoalView$inflateSubView$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0"})
/* loaded from: classes11.dex */
public final class StepReachGoalView$inflateSubView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FrameLayout $incomSubViewRoot;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ StepReachGoalView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView$inflateSubView$2(StepReachGoalView stepReachGoalView, FrameLayout frameLayout, Continuation<? super StepReachGoalView$inflateSubView$2> continuation) {
        super(2, continuation);
        this.this$0 = stepReachGoalView;
        this.$incomSubViewRoot = frameLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepReachGoalView$inflateSubView$2(this.this$0, this.$incomSubViewRoot, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0267, code lost:
    
        if (r0.P(r9, r2, r3, r4, r5, r6, r19) != r8) goto L48;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        StepReachGoalView stepReachGoalView;
        Object objI;
        LocalDate localDate;
        LocalDate localDate2;
        LocalDate localDate3;
        LinearLayout linearLayout;
        LocalDate localDate4;
        StepReachGoalView stepReachGoalView2;
        StepReachGoalView.PendingRefresh pendingRefresh;
        LocalDate localDate5;
        LocalDate localDate6;
        LocalDate localDate7;
        LocalDate localDate8;
        LinearLayout linearLayout2;
        FrameLayout frameLayout;
        View view;
        StepReachGoalView stepReachGoalView3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            View viewInflate = LayoutInflater.from(this.this$0.getContext()).inflate(this.this$0.L(), (ViewGroup) this.$incomSubViewRoot, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout3 = (LinearLayout) viewInflate;
            this.this$0.subViewRoot = linearLayout3;
            WeekPair weekPairG = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.g(this.this$0.getMode());
            LocalDate beforeStartDate = weekPairG.getBeforeStartDate();
            LocalDate beforeEndDate = weekPairG.getBeforeEndDate();
            LocalDate startDate = weekPairG.getStartDate();
            LocalDate endDate = weekPairG.getEndDate();
            stepReachGoalView = this.this$0;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            this.L$0 = linearLayout3;
            this.L$1 = SpillingKt.nullOutSpilledVariable(beforeStartDate);
            this.L$2 = SpillingKt.nullOutSpilledVariable(beforeEndDate);
            this.L$3 = SpillingKt.nullOutSpilledVariable(startDate);
            this.L$4 = SpillingKt.nullOutSpilledVariable(endDate);
            this.L$5 = stepReachGoalView;
            this.label = 1;
            objI = stepReachGoalView.I(beforeStartDate, beforeEndDate, startDate, endDate, arrayList, arrayList2, this);
            if (objI != coroutine_suspended) {
                localDate = beforeStartDate;
                localDate2 = beforeEndDate;
                localDate3 = startDate;
                linearLayout = linearLayout3;
                localDate4 = endDate;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            stepReachGoalView = (StepReachGoalView) this.L$5;
            LocalDate localDate9 = (LocalDate) this.L$4;
            LocalDate localDate10 = (LocalDate) this.L$3;
            LocalDate localDate11 = (LocalDate) this.L$2;
            LocalDate localDate12 = (LocalDate) this.L$1;
            LinearLayout linearLayout4 = (LinearLayout) this.L$0;
            ResultKt.throwOnFailure(obj);
            localDate4 = localDate9;
            localDate3 = localDate10;
            localDate2 = localDate11;
            localDate = localDate12;
            linearLayout = linearLayout4;
            objI = obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                stepReachGoalView3 = (StepReachGoalView) this.L$6;
                ResultKt.throwOnFailure(obj);
                stepReachGoalView3.pendingRefresh = null;
                return Unit.INSTANCE;
            }
            i2 = this.I$0;
            pendingRefresh = (StepReachGoalView.PendingRefresh) this.L$7;
            stepReachGoalView2 = (StepReachGoalView) this.L$6;
            frameLayout = (FrameLayout) this.L$5;
            localDate5 = (LocalDate) this.L$4;
            localDate6 = (LocalDate) this.L$3;
            localDate7 = (LocalDate) this.L$2;
            localDate8 = (LocalDate) this.L$1;
            linearLayout2 = (LinearLayout) this.L$0;
            ResultKt.throwOnFailure(obj);
            LocalDate beforeStartDate2 = pendingRefresh.getBeforeStartDate();
            FrameLayout frameLayout2 = frameLayout;
            LocalDate beforeEndDate2 = pendingRefresh.getBeforeEndDate();
            LocalDate localDate13 = localDate5;
            LocalDate startDate2 = pendingRefresh.getStartDate();
            LocalDate localDate14 = localDate6;
            LocalDate endDate2 = pendingRefresh.getEndDate();
            LocalDate localDate15 = localDate7;
            List<StepStat> listD = pendingRefresh.d();
            LocalDate localDate16 = localDate8;
            List<StepStat> listA = pendingRefresh.a();
            this.L$0 = SpillingKt.nullOutSpilledVariable(linearLayout2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(localDate16);
            this.L$2 = SpillingKt.nullOutSpilledVariable(localDate15);
            this.L$3 = SpillingKt.nullOutSpilledVariable(localDate14);
            this.L$4 = SpillingKt.nullOutSpilledVariable(localDate13);
            this.L$5 = SpillingKt.nullOutSpilledVariable(frameLayout2);
            this.L$6 = stepReachGoalView2;
            this.L$7 = SpillingKt.nullOutSpilledVariable(pendingRefresh);
            this.I$0 = i2;
            this.label = 3;
            stepReachGoalView3 = stepReachGoalView2;
        }
        stepReachGoalView.chart = (View) objI;
        if (Build.VERSION.SDK_INT > 29 && (view = this.this$0.chart) != null) {
            view.setForceDarkAllowed(false);
        }
        this.this$0.chartParent = (LinearLayout) linearLayout.findViewById(R$id.chart_content);
        LinearLayout linearLayout5 = this.this$0.chartParent;
        if (linearLayout5 != null) {
            linearLayout5.removeAllViews();
        }
        LinearLayout linearLayout6 = this.this$0.chartParent;
        if (linearLayout6 != null) {
            linearLayout6.addView(this.this$0.chart, new LinearLayout.LayoutParams(-1, oth.a(this.this$0.getContext(), this.this$0.getMode() == BaseItemView.CARD_MODE.YEAR ? 154.0f : 138.0f)));
        }
        FrameLayout frameLayout3 = this.this$0.pendingAttachParent;
        if (frameLayout3 == null) {
            frameLayout3 = this.$incomSubViewRoot;
        }
        if (this.this$0.getMode() == BaseItemView.CARD_MODE.YEAR) {
            View viewInflate2 = LayoutInflater.from(this.this$0.getContext()).inflate(R$layout.step_goal_chart_bottom_text, (ViewGroup) frameLayout3, false);
            LinearLayout linearLayout7 = this.this$0.chartParent;
            if (linearLayout7 != null) {
                linearLayout7.addView(viewInflate2);
            }
        }
        frameLayout3.removeAllViews();
        frameLayout3.addView(linearLayout);
        StepReachGoalView.PendingRefresh pendingRefresh2 = this.this$0.pendingRefresh;
        if (pendingRefresh2 != null) {
            FrameLayout frameLayout4 = frameLayout3;
            StepReachGoalView stepReachGoalView4 = this.this$0;
            f2b.o("StepDetailReachGoalView", "apply pendingRefresh after inflate");
            LinearLayout linearLayout8 = linearLayout;
            LocalDate beforeStartDate3 = pendingRefresh2.getBeforeStartDate();
            LocalDate beforeEndDate3 = pendingRefresh2.getBeforeEndDate();
            LocalDate startDate3 = pendingRefresh2.getStartDate();
            LocalDate endDate3 = pendingRefresh2.getEndDate();
            List<StepStat> listD2 = pendingRefresh2.d();
            List<StepStat> listA2 = pendingRefresh2.a();
            this.L$0 = SpillingKt.nullOutSpilledVariable(linearLayout8);
            this.L$1 = SpillingKt.nullOutSpilledVariable(localDate);
            this.L$2 = SpillingKt.nullOutSpilledVariable(localDate2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(localDate3);
            this.L$4 = SpillingKt.nullOutSpilledVariable(localDate4);
            this.L$5 = SpillingKt.nullOutSpilledVariable(frameLayout4);
            this.L$6 = stepReachGoalView4;
            this.L$7 = pendingRefresh2;
            this.I$0 = 0;
            this.label = 2;
            if (stepReachGoalView4.R(beforeStartDate3, beforeEndDate3, startDate3, endDate3, listD2, listA2, this) != coroutine_suspended) {
                stepReachGoalView2 = stepReachGoalView4;
                pendingRefresh = pendingRefresh2;
                localDate5 = localDate4;
                localDate6 = localDate3;
                localDate7 = localDate2;
                localDate8 = localDate;
                linearLayout2 = linearLayout8;
                frameLayout = frameLayout4;
                LocalDate beforeStartDate22 = pendingRefresh.getBeforeStartDate();
                FrameLayout frameLayout22 = frameLayout;
                LocalDate beforeEndDate22 = pendingRefresh.getBeforeEndDate();
                LocalDate localDate132 = localDate5;
                LocalDate startDate22 = pendingRefresh.getStartDate();
                LocalDate localDate142 = localDate6;
                LocalDate endDate22 = pendingRefresh.getEndDate();
                LocalDate localDate152 = localDate7;
                List<StepStat> listD3 = pendingRefresh.d();
                LocalDate localDate162 = localDate8;
                List<StepStat> listA3 = pendingRefresh.a();
                this.L$0 = SpillingKt.nullOutSpilledVariable(linearLayout2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(localDate162);
                this.L$2 = SpillingKt.nullOutSpilledVariable(localDate152);
                this.L$3 = SpillingKt.nullOutSpilledVariable(localDate142);
                this.L$4 = SpillingKt.nullOutSpilledVariable(localDate132);
                this.L$5 = SpillingKt.nullOutSpilledVariable(frameLayout22);
                this.L$6 = stepReachGoalView2;
                this.L$7 = SpillingKt.nullOutSpilledVariable(pendingRefresh);
                this.I$0 = i2;
                this.label = 3;
                stepReachGoalView3 = stepReachGoalView2;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepReachGoalView$inflateSubView$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
