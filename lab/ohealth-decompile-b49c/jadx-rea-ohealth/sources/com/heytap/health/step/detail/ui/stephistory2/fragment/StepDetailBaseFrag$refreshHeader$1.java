package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.widget.ImageView;
import android.widget.TextView;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xt7;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$refreshHeader$1", f = "StepDetailBaseFrag.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailBaseFrag$refreshHeader$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ boolean $isPatch;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepDetailBaseFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailBaseFrag$refreshHeader$1(StepDetailBaseFrag stepDetailBaseFrag, LocalDate localDate, LocalDate localDate2, boolean z, Continuation<? super StepDetailBaseFrag$refreshHeader$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailBaseFrag;
        this.$startDate = localDate;
        this.$endDate = localDate2;
        this.$isPatch = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailBaseFrag$refreshHeader$1(this.this$0, this.$startDate, this.$endDate, this.$isPatch, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StepDetailViewModel detailViewModel = this.this$0.getDetailViewModel();
            LocalDate localDate = this.$startDate;
            LocalDate localDate2 = this.$endDate;
            boolean z = this.$isPatch;
            this.label = 1;
            obj = detailViewModel.x0(localDate, localDate2, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        StepStat stepStat = (StepStat) obj;
        f2b.c("StepDetailBaseFrag", "refreshHeader " + this.$startDate + " stat:" + stepStat);
        TextView textView = (TextView) this.this$0.g0(R$id.step_date);
        if (textView != null) {
            textView.setText(this.this$0.H0(this.$startDate, this.$endDate));
        }
        TextView textView2 = (TextView) this.this$0.g0(R$id.week_steps);
        if (textView2 != null) {
            StepDetailBaseFrag stepDetailBaseFrag = this.this$0;
            String strE = xt7.e(R$plurals.step_steps1, stepStat.getAverageStep(), Boxing.boxInt(stepStat.getAverageStep()));
            Intrinsics.checkNotNullExpressionValue(strE, "findQuantityString(...)");
            textView2.setText(stepDetailBaseFrag.n1(strE));
        }
        ImageView imageView = (ImageView) this.this$0.g0(R$id.iv_next);
        if (imageView != null) {
            imageView.setVisibility(Intrinsics.areEqual(this.$endDate, this.this$0.j1()) ? 4 : 0);
        }
        ImageView imageView2 = (ImageView) this.this$0.g0(R$id.iv_last);
        if (imageView2 != null) {
            imageView2.setVisibility(Intrinsics.areEqual(this.$startDate, this.this$0.k1()) ? 4 : 0);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailBaseFrag$refreshHeader$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
