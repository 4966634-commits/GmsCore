package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.menstrual_period.view.CircleStyle;
import com.heytap.health.menstrual_period.viewmodel.CycleCalendarViewModel;
import com.oplus.aiunit.vision.odc;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(R6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R0\u0010=\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001209j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0012`:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/gn2;", "Lcom/oplus/aiunit/vision/qb1;", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "Lkotlin/Function2;", "Ljava/time/LocalDate;", "", "", "onClickDay", "selectDate", "Lcom/heytap/health/menstrual_period/viewmodel/CycleCalendarViewModel;", "calendarViewModel", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/time/LocalDate;Lcom/heytap/health/menstrual_period/viewmodel/CycleCalendarViewModel;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "n", "()Z", "dayView", "actualDay", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "j", "(Ljava/util/List;)V", "b", "()Ljava/lang/Integer;", "Lcom/oplus/aiunit/vision/d73;", "circleView", "q", "(Lcom/oplus/aiunit/vision/d73;)V", "f", "Lkotlin/jvm/functions/Function2;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lkotlin/jvm/functions/Function2;", "o", "(Lkotlin/jvm/functions/Function2;)V", "g", "Ljava/time/LocalDate;", "getSelectDate", "()Ljava/time/LocalDate;", TtmlNode.TAG_P, "(Ljava/time/LocalDate;)V", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/menstrual_period/viewmodel/CycleCalendarViewModel;", "getCalendarViewModel", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleCalendarViewModel;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/HashMap;", "monthViewMap", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarViewAdapter.kt\ncom/heytap/health/menstrual_period/adapter/CalendarViewAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n3829#2:151\n4344#2,2:152\n1#3:154\n*S KotlinDebug\n*F\n+ 1 CalendarViewAdapter.kt\ncom/heytap/health/menstrual_period/adapter/CalendarViewAdapter\n*L\n98#1:151\n98#1:152,2\n*E\n"})
/* loaded from: classes10.dex */
public final class gn2 extends qb1 {

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Function2<? super LocalDate, ? super Boolean, Unit> onClickDay;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public LocalDate selectDate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CycleCalendarViewModel calendarViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final HashMap<LocalDate, View> monthViewMap;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/gn2$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements a.c {
        public final /* synthetic */ d73 b;

        public a(d73 d73Var) {
            this.b = d73Var;
        }

        @Override // com.heytap.health.base.view.calendar.a.c
        public void a(LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            if (gn2.this.n() && date.isAfter(LocalDate.now())) {
                return;
            }
            if (!date.isAfter(LocalDate.now())) {
                gn2.this.q(this.b);
            }
            Function2<LocalDate, Boolean, Unit> function2M = gn2.this.m();
            if (function2M != null) {
                function2M.invoke(date, Boolean.valueOf(this.b.getCircleStyle() == CircleStyle.Period));
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ gn2(List list, Function2 function2, LocalDate localDate, CycleCalendarViewModel cycleCalendarViewModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        function2 = (i & 2) != 0 ? null : function2;
        if ((i & 4) != 0) {
            localDate = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDate, "now(...)");
        }
        this(list, function2, localDate, cycleCalendarViewModel);
    }

    @Override // com.oplus.aiunit.vision.km2
    public int a() {
        return com.heytap.health.menstrual_period.R$layout.menstrual_month_layout_calendar;
    }

    @Override // com.oplus.aiunit.vision.km2
    @Nullable
    public Integer b() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.km2
    @NotNull
    public com.heytap.health.base.view.calendar.a c(@NotNull View dayParentView) {
        Intrinsics.checkNotNullParameter(dayParentView, "dayParentView");
        float fA = oth.a(dayParentView.getContext(), 5.0f);
        Context context = dayParentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        d73 d73Var = new d73(context, null, new RectF(fA, fA, fA, fA), 2, null);
        if (d73Var.getOnClickDayListener() == null) {
            d73Var.setOnClickDayListener(new a(d73Var));
        }
        return d73Var;
    }

    @Override // com.oplus.aiunit.vision.km2
    public void d(@NotNull com.heytap.health.base.view.calendar.a dayView, @NotNull LocalDate actualDay) {
        CircleStyle circleStyleC;
        CircleStyle circleStyle;
        Intrinsics.checkNotNullParameter(dayView, "dayView");
        Intrinsics.checkNotNullParameter(actualDay, "actualDay");
        if (dayView instanceof d73) {
            odc.CycleMonthData cycleMonthData = h().get(y45.w(actualDay));
            if (cycleMonthData == null || (circleStyleC = getMonthDataTransfer().c(actualDay, cycleMonthData)) == null) {
                circleStyleC = CircleStyle.NormalDay;
            }
            d73 d73Var = (d73) dayView;
            d73Var.D(Intrinsics.areEqual(actualDay, this.selectDate));
            Boolean value = this.calendarViewModel.p().getValue();
            Intrinsics.checkNotNull(value);
            if (!value.booleanValue()) {
                d73Var.C(actualDay, circleStyleC);
                return;
            }
            if (circleStyleC == CircleStyle.Period || circleStyleC == (circleStyle = CircleStyle.Future)) {
                d73Var.C(actualDay, circleStyleC);
            } else if (c73.a(actualDay)) {
                d73Var.C(actualDay, circleStyle);
            } else {
                d73Var.C(actualDay, CircleStyle.NormalDay);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.km2
    public void e(@NotNull View monthParentView, @NotNull LocalDate firstDayOfMonth) {
        Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
        Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
        ((TextView) monthParentView.findViewById(com.heytap.health.menstrual_period.R$id.month_date)).setText(y45.F(firstDayOfMonth));
        f2b.o("BaseMenstrualMonthAdapter", "reflateMonthLayout ");
        this.monthViewMap.put(firstDayOfMonth, monthParentView);
    }

    @Override // com.oplus.aiunit.vision.qb1
    public void j(@NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        super.j(cycleList);
    }

    @Nullable
    public final Function2<LocalDate, Boolean, Unit> m() {
        return this.onClickDay;
    }

    public final boolean n() {
        Boolean value = this.calendarViewModel.p().getValue();
        Intrinsics.checkNotNull(value);
        return value.booleanValue();
    }

    public final void o(@Nullable Function2<? super LocalDate, ? super Boolean, Unit> function2) {
        this.onClickDay = function2;
    }

    public final void p(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.selectDate = localDate;
    }

    public final void q(d73 circleView) {
        Boolean value = this.calendarViewModel.p().getValue();
        Intrinsics.checkNotNull(value);
        if (value.booleanValue()) {
            CircleStyle circleStyle = circleView.getCircleStyle();
            CircleStyle circleStyle2 = CircleStyle.Period;
            if (circleStyle == circleStyle2) {
                circleStyle2 = CircleStyle.NormalDay;
            }
            circleView.B(circleStyle2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn2(@NotNull List<Cycle> cycleList, @Nullable Function2<? super LocalDate, ? super Boolean, Unit> function2, @NotNull LocalDate selectDate, @NotNull CycleCalendarViewModel calendarViewModel) {
        super(cycleList);
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        Intrinsics.checkNotNullParameter(calendarViewModel, "calendarViewModel");
        this.onClickDay = function2;
        this.selectDate = selectDate;
        this.calendarViewModel = calendarViewModel;
        this.monthViewMap = new HashMap<>();
    }
}
