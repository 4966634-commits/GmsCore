package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.heytap.health.step.R$drawable;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepTrentView$refreshDesc$2", f = "StepTrentView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStepTrentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepTrentView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepTrentView$refreshDesc$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1#2:244\n1999#3,14:245\n*S KotlinDebug\n*F\n+ 1 StepTrentView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepTrentView$refreshDesc$2\n*L\n183#1:245,14\n*E\n"})
/* loaded from: classes11.dex */
public final class StepTrentView$refreshDesc$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<StepStat> $afterStepStatList;
    final /* synthetic */ List<StepStat> $beforeStepStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepTrentView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepTrentView$refreshDesc$2(StepTrentView stepTrentView, LocalDate localDate, LocalDate localDate2, List<StepStat> list, List<StepStat> list2, Continuation<? super StepTrentView$refreshDesc$2> continuation) {
        super(2, continuation);
        this.this$0 = stepTrentView;
        this.$startDate = localDate;
        this.$endDate = localDate2;
        this.$beforeStepStatList = list;
        this.$afterStepStatList = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit invokeSuspend$lambda$5(List list, List list2, StepTrentView stepTrentView, String str, TextView textView, TextView textView2, TextView textView3, TextView textView4, Drawable drawable, Drawable drawable2, Drawable drawable3) throws Resources.NotFoundException {
        Object next;
        int i;
        List list3 = list;
        Iterator it = list3.iterator();
        int step = 0;
        while (it.hasNext()) {
            step += ((StepStat) it.next()).getStep();
        }
        List list4 = list2;
        Iterator it2 = list4.iterator();
        int step2 = 0;
        while (it2.hasNext()) {
            step2 += ((StepStat) it2.next()).getStep();
        }
        Iterator it3 = list4.iterator();
        int totalStepValidDays = 0;
        while (it3.hasNext()) {
            totalStepValidDays += ((StepStat) it3.next()).getTotalStepValidDays();
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(totalStepValidDays, 1);
        Iterator it4 = list3.iterator();
        int totalStepValidDays2 = 0;
        while (it4.hasNext()) {
            totalStepValidDays2 += ((StepStat) it4.next()).getTotalStepValidDays();
        }
        int i2 = step2 / iCoerceAtLeast;
        int iCoerceAtLeast2 = step / RangesKt.coerceAtLeast(totalStepValidDays2, 1);
        if (step == 0 && step2 == 0) {
            StepItemDataHandler stepItemDataHandler = stepTrentView.dataHandler;
            String string = stepTrentView.getContext().getString(R$string.step_walk_average_step_equal_daily);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(stepItemDataHandler.e(string, drawable3));
            textView2.setText(stepTrentView.dataHandler.h(stepTrentView.getContext(), stepTrentView.dataHandler.u(stepTrentView.getContext(), R$plurals.step_walk_a_total_of_steps, step2, str), stepTrentView.dataHandler.t(stepTrentView.getContext(), R$plurals.step_walk_a_total_of_steps_2, i2)));
            textView3.setVisibility(8);
            textView4.setVisibility(8);
            return Unit.INSTANCE;
        }
        textView3.setVisibility(0);
        textView4.setVisibility(0);
        Iterator it5 = list4.iterator();
        if (it5.hasNext()) {
            next = it5.next();
            if (it5.hasNext()) {
                int step3 = ((StepStat) next).getStep();
                do {
                    Object next2 = it5.next();
                    int step4 = ((StepStat) next2).getStep();
                    if (step3 < step4) {
                        step3 = step4;
                        next = next2;
                    }
                } while (it5.hasNext());
            }
        } else {
            next = null;
        }
        StepStat stepStat = (StepStat) next;
        if (stepTrentView.getMode() != BaseItemView.CARD_MODE.WEEK || list2.isEmpty()) {
            i = 8;
            textView4.setVisibility(8);
        } else {
            if ((stepStat != null ? stepStat.getStep() : 0) > 5000) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = stepTrentView.getContext().getString(R$string.step_walk_step_max);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{op9.a(stepTrentView.getContext(), stepStat != null ? stepStat.getTimeStamp() : System.currentTimeMillis())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView4.setText(str2);
                Drawable drawable4 = stepTrentView.getContext().getDrawable(R$drawable.step_ic_step_bravo);
                if (drawable4 != null) {
                    drawable4.setBounds(0, 0, oth.a(stepTrentView.getContext(), 16.0f), oth.a(stepTrentView.getContext(), 16.0f));
                }
                textView4.setCompoundDrawables(null, null, drawable4, null);
                i = 8;
            }
        }
        textView3.setVisibility(i);
        if (i2 > iCoerceAtLeast2) {
            textView.setText(stepTrentView.dataHandler.e(stepTrentView.dataHandler.t(stepTrentView.getContext(), R$plurals.step_walk_average_step_increase_daily, i2 - iCoerceAtLeast2), drawable));
        } else if (i2 == iCoerceAtLeast2) {
            String string3 = stepTrentView.getContext().getString(R$string.step_walk_average_step_equal_daily);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            textView.setText(stepTrentView.dataHandler.e(string3, drawable3));
        } else {
            textView.setText(stepTrentView.dataHandler.e(stepTrentView.dataHandler.t(stepTrentView.getContext(), R$plurals.step_walk_average_step_decrease_daily, iCoerceAtLeast2 - i2), drawable2));
        }
        String strU = stepTrentView.dataHandler.u(stepTrentView.getContext(), R$plurals.step_walk_a_total_of_steps, step2, str);
        String strT = stepTrentView.dataHandler.t(stepTrentView.getContext(), R$plurals.step_walk_a_total_of_steps_2, i2);
        if (i2 != 0) {
            strU = stepTrentView.dataHandler.h(stepTrentView.getContext(), strU, strT);
        }
        textView2.setText(strU);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepTrentView$refreshDesc$2(this.this$0, this.$startDate, this.$endDate, this.$beforeStepStatList, this.$afterStepStatList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final String strP = this.this$0.dataHandler.p(this.this$0.getContext(), false, this.$startDate, this.$endDate);
        StepItemDataHandler stepItemDataHandler = this.this$0.dataHandler;
        View view = this.this$0.subViewRoot;
        final List<StepStat> list = this.$beforeStepStatList;
        final List<StepStat> list2 = this.$afterStepStatList;
        final StepTrentView stepTrentView = this.this$0;
        stepItemDataHandler.A(view, new Function7() { // from class: com.heytap.health.step.detail.ui.stephistory2.detailitem.k
            @Override // kotlin.jvm.functions.Function7
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
                return StepTrentView$refreshDesc$2.invokeSuspend$lambda$5(list, list2, stepTrentView, strP, (TextView) obj2, (TextView) obj3, (TextView) obj4, (TextView) obj5, (Drawable) obj6, (Drawable) obj7, (Drawable) obj8);
            }
        });
        f2b.o("StepDetailTrentView", "refreshDesc end:" + Thread.currentThread().getName());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepTrentView$refreshDesc$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
