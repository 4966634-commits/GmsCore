package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.menstrual_period.ui.PeriodDescActivity;
import com.heytap.health.menstrual_period.view.CircleStyle;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.oplus.aiunit.vision.odc;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/mo5;", "Lcom/oplus/aiunit/vision/qb1;", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "Lcom/heytap/health/base/view/calendar/a$c;", "onClickDayViewListener", "<init>", "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Ljava/util/List;Lcom/heytap/health/base/view/calendar/a$c;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "monthParentView", "Ljava/time/LocalDate;", "firstDayOfMonth", "", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "actualDay", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "f", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "getCycleViewModel", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "g", "Lcom/heytap/health/base/view/calendar/a$c;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDetailMonthViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailMonthViewAdapter.kt\ncom/heytap/health/menstrual_period/adapter/DetailMonthViewAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1869#2,2:75\n*S KotlinDebug\n*F\n+ 1 DetailMonthViewAdapter.kt\ncom/heytap/health/menstrual_period/adapter/DetailMonthViewAdapter\n*L\n32#1:75,2\n*E\n"})
/* loaded from: classes10.dex */
public final class mo5 extends qb1 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CycleViewModel cycleViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final a.c onClickDayViewListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo5(@NotNull CycleViewModel cycleViewModel, @NotNull List<Cycle> cycleList, @NotNull a.c onClickDayViewListener) {
        super(cycleList);
        Intrinsics.checkNotNullParameter(cycleViewModel, "cycleViewModel");
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        Intrinsics.checkNotNullParameter(onClickDayViewListener, "onClickDayViewListener");
        this.cycleViewModel = cycleViewModel;
        this.onClickDayViewListener = onClickDayViewListener;
    }

    public static final void m(View view, View view2) {
        Context context = view.getContext();
        Intent intent = new Intent(view.getContext(), (Class<?>) PeriodDescActivity.class);
        intent.putExtra("intent_need_jump", true);
        context.startActivity(intent);
    }

    @Override // com.oplus.aiunit.vision.km2
    public int a() {
        return com.heytap.health.menstrual_period.R$layout.menstrual_month_layout_detail;
    }

    @Override // com.oplus.aiunit.vision.km2
    @NotNull
    public Integer b() {
        return Integer.valueOf(com.heytap.health.menstrual_period.R$id.month_view);
    }

    @Override // com.oplus.aiunit.vision.km2
    @NotNull
    public com.heytap.health.base.view.calendar.a c(@NotNull View dayParentView) {
        Intrinsics.checkNotNullParameter(dayParentView, "dayParentView");
        Context context = dayParentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        d73 d73Var = new d73(context, null, new RectF(0.0f, 0.0f, 0.0f, 0.0f), 2, null);
        d73Var.setOnClickDayListener(this.onClickDayViewListener);
        return d73Var;
    }

    @Override // com.oplus.aiunit.vision.km2
    public void d(@NotNull com.heytap.health.base.view.calendar.a dayView, @NotNull LocalDate actualDay) {
        Intrinsics.checkNotNullParameter(dayView, "dayView");
        Intrinsics.checkNotNullParameter(actualDay, "actualDay");
        if (dayView instanceof d73) {
            odc.CycleMonthData cycleMonthData = h().get(y45.w(actualDay));
            if (cycleMonthData == null) {
                ((d73) dayView).C(actualDay, c73.a(actualDay) ? CircleStyle.Future : CircleStyle.NormalDay);
            } else {
                ((d73) dayView).C(actualDay, getMonthDataTransfer().c(actualDay, cycleMonthData));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.km2
    public void e(@NotNull final View monthParentView, @NotNull LocalDate firstDayOfMonth) {
        Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
        Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
        Iterator it = CollectionsKt.listOf((Object[]) new TextView[]{(TextView) monthParentView.findViewById(com.heytap.health.menstrual_period.R$id.period_1), (TextView) monthParentView.findViewById(com.heytap.health.menstrual_period.R$id.period_2), (TextView) monthParentView.findViewById(com.heytap.health.menstrual_period.R$id.period_3), (TextView) monthParentView.findViewById(com.heytap.health.menstrual_period.R$id.period_4)}).iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lo5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mo5.m(monthParentView, view);
                }
            });
        }
    }
}
