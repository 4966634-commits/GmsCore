package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.ui.itemview.CardMode;
import com.oplus.aiunit.vision.u45;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 -2\u00020\u0001:\u0001LB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJI\u0010&\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\b&\u0010'J-\u0010(\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b(\u0010)J/\u0010*\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010\u0014J\u001d\u0010-\u001a\u00020\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b-\u0010.J\u001d\u0010/\u001a\u00020\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b/\u0010.J/\u00100\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b0\u00101J/\u00102\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b2\u00101J\u001f\u00103\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b3\u00104J/\u00105\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b5\u0010)J/\u00106\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b6\u0010)J+\u00108\u001a\b\u0012\u0004\u0012\u0002070\"2\u0006\u0010 \u001a\u00020\u001d2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020:2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010>R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020#0@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020#0@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/t14;", "Lcom/oplus/aiunit/vision/b04;", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "cardMode", "<init>", "(Lcom/heytap/health/daily/ui/itemview/CardMode;)V", "", "z", "()I", "Lcom/github/mikephil/charting/data/LineDataSet;", "lineDataSet", "lineColor", "", "H", "(Lcom/github/mikephil/charting/data/LineDataSet;I)V", "", "e", "()Ljava/lang/String;", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "Landroid/view/View;", "rootView", "Landroid/widget/FrameLayout;", "subViewRoot", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "c", "()V", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "beforeStatList", "afterStatList", "D", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;)V", "G", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "statList", "r", "(Ljava/util/List;)I", CmcdData.STREAMING_FORMAT_SS, "u", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Landroid/view/View;", "t", "v", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Landroid/view/View;", "C", ExifInterface.LONGITUDE_EAST, "Lcom/github/mikephil/charting/data/Entry;", "I", "(Ljava/time/LocalDate;Ljava/util/List;)Ljava/util/List;", "Lcom/github/mikephil/charting/data/LineData;", "y", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Lcom/github/mikephil/charting/data/LineData;", "Lcom/oplus/aiunit/vision/p14;", "Lcom/oplus/aiunit/vision/p14;", "dataHandler", "Ljava/util/concurrent/CopyOnWriteArrayList;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/concurrent/CopyOnWriteArrayList;", "n", "o", "Landroid/view/View;", TtmlNode.TAG_P, "chart", "Landroid/widget/LinearLayout;", "q", "Landroid/widget/LinearLayout;", "chartParent", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConsumptionReachGoalView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConsumptionReachGoalView.kt\ncom/heytap/health/daily/ui/itemview/ConsumptionReachGoalView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,411:1\n1#2:412\n774#3:413\n865#3,2:414\n1563#3:416\n1634#3,3:417\n*S KotlinDebug\n*F\n+ 1 ConsumptionReachGoalView.kt\ncom/heytap/health/daily/ui/itemview/ConsumptionReachGoalView\n*L\n197#1:413\n197#1:414,2\n373#1:416\n373#1:417,3\n*E\n"})
/* loaded from: classes10.dex */
public final class t14 extends b04 {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final p14 dataHandler;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<ConsumptionCompareData> beforeStatList;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<ConsumptionCompareData> afterStatList;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public View subViewRoot;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public View chart;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public LinearLayout chartParent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t14(@NotNull CardMode cardMode) {
        super(cardMode);
        Intrinsics.checkNotNullParameter(cardMode, "cardMode");
        this.dataHandler = new p14();
        this.beforeStatList = new CopyOnWriteArrayList<>();
        this.afterStatList = new CopyOnWriteArrayList<>();
    }

    public static final Unit F(t14 t14Var, String str, TextView tvTitle, TextView tvDesc1, TextView tvDesc2, TextView tvDesc3) {
        Intrinsics.checkNotNullParameter(tvTitle, "tvTitle");
        Intrinsics.checkNotNullParameter(tvDesc1, "tvDesc1");
        Intrinsics.checkNotNullParameter(tvDesc2, "tvDesc2");
        Intrinsics.checkNotNullParameter(tvDesc3, "tvDesc3");
        int iR = t14Var.r(t14Var.beforeStatList);
        int iR2 = t14Var.r(t14Var.afterStatList);
        if (iR == 0 && iR2 == 0) {
            tvTitle.setText(t14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_reach_goal_days_constant));
            tvDesc1.setText(t14Var.dataHandler.j(t14Var.getContext(), com.heytap.health.daily.R$plurals.health_daily_reach_goal_days_total_same_1, iR2));
            tvDesc2.setVisibility(8);
            tvDesc3.setVisibility(8);
            return Unit.INSTANCE;
        }
        tvDesc3.setVisibility(8);
        tvDesc1.setVisibility(0);
        tvDesc2.setVisibility(8);
        int iDip = (int) UIUtil.dip(t14Var.getContext(), 16.0f);
        if (iR < iR2) {
            Drawable drawable = t14Var.getContext().getDrawable(com.heytap.health.daily.R$drawable.health_daily_ic_consumption_increase);
            Intrinsics.checkNotNull(drawable);
            tvTitle.setText(t14Var.dataHandler.p(t14Var.dataHandler.j(t14Var.getContext(), com.heytap.health.daily.R$plurals.health_daily_reach_goal_days_increase_1, iR2 - iR), iDip, iDip, drawable));
            tvDesc1.setText(t14Var.dataHandler.k(t14Var.getContext(), com.heytap.health.daily.R$plurals.health_daily_reach_goal_days_total_1, iR2, str));
        } else if (iR == iR2) {
            Drawable drawable2 = t14Var.getContext().getDrawable(com.heytap.health.daily.R$drawable.health_daily_ic_consumption_constant);
            Intrinsics.checkNotNull(drawable2);
            p14 p14Var = t14Var.dataHandler;
            String string = t14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_reach_goal_days_constant);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            tvTitle.setText(p14Var.p(string, iDip, iDip, drawable2));
            tvDesc1.setText(t14Var.dataHandler.j(t14Var.getContext(), com.heytap.health.daily.R$plurals.health_daily_reach_goal_days_total_same_1, iR2));
        } else {
            Drawable drawable3 = t14Var.getContext().getDrawable(com.heytap.health.daily.R$drawable.health_daily_ic_consumption_decrease);
            Intrinsics.checkNotNull(drawable3);
            tvTitle.setText(t14Var.dataHandler.p(t14Var.dataHandler.j(t14Var.getContext(), com.heytap.health.daily.R$plurals.health_daily_reach_goal_days_decrease_1, iR - iR2), iDip, iDip, drawable3));
            tvDesc1.setText(t14Var.dataHandler.k(t14Var.getContext(), com.heytap.health.daily.R$plurals.health_daily_reach_goal_days_total_1, iR2, str));
        }
        return Unit.INSTANCE;
    }

    private final void H(LineDataSet lineDataSet, int lineColor) {
        lineDataSet.setColor(lineColor);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
    }

    public static final String w(int i, double d) {
        return d > 12.0d ? c3d.h((int) (d - 12)) : c3d.h((int) d);
    }

    public static final String x(int i, double d) {
        return c3d.h((int) d);
    }

    private final int z() {
        return com.heytap.health.daily.R$layout.health_daily_view_trent;
    }

    public final boolean A() {
        if (getMode() != CardMode.YEAR) {
            return (r(this.beforeStatList) == 0 && r(this.afterStatList) == 0) ? false : true;
        }
        if (s(this.beforeStatList) != 0 || s(this.afterStatList) != 0) {
            return true;
        }
        f2b.c("ConsumptionReachGoalView", "two year sum == 0");
        return false;
    }

    public final void B(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        if (A()) {
            LinearLayout linearLayout = this.chartParent;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            C(beforeStartDate, beforeEndDate, startDate, endDate);
            return;
        }
        f2b.c("ConsumptionReachGoalView", "two weeks sum == 0");
        LinearLayout linearLayout2 = this.chartParent;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    public final void C(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        f2b.c("ConsumptionReachGoalView", "=== refreshData ==");
        if (getMode() == CardMode.YEAR) {
            View view = this.chart;
            if (view instanceof HealthLineChart) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
                XAxis xAxis = ((HealthLineChart) view).getXAxis();
                xAxis.setAxisMinimum(startDate.getMonthValue());
                xAxis.setAxisMaximum(startDate.getMonthValue() + 11);
                View view2 = this.chart;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
                ((HealthLineChart) view2).setData((HealthLineChart) y(beforeStartDate, startDate));
                View view3 = this.chart;
                Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
                ((HealthLineChart) view3).notifyDataSetChanged();
                View view4 = this.chart;
                Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
                ((HealthLineChart) view4).invalidate();
                return;
            }
        }
        if (this.chart instanceof WeekTrentChart) {
            WeekTrentChart.StepTrent stepTrentI = this.dataHandler.i(getContext(), getMode(), beforeStartDate, beforeEndDate, startDate, endDate, this.beforeStatList, this.afterStatList, true);
            f2b.c("ConsumptionReachGoalView", "refresh refreshTrentData:" + stepTrentI);
            View view5 = this.chart;
            Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.customChart.WeekTrentChart");
            ((WeekTrentChart) view5).refreshData(stepTrentI, false);
        }
    }

    public final void D(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<ConsumptionCompareData> beforeStatList, @NotNull List<ConsumptionCompareData> afterStatList) {
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(beforeStatList, "beforeStatList");
        Intrinsics.checkNotNullParameter(afterStatList, "afterStatList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (getMode() == CardMode.YEAR) {
            this.dataHandler.d(beforeStartDate, beforeEndDate, beforeStatList, this.beforeStatList);
            p14 p14Var = this.dataHandler;
            LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            p14Var.d(startDate, (LocalDate) RangesKt.coerceAtMost(endDate, localDateWith), afterStatList, this.afterStatList);
        } else {
            this.dataHandler.c(beforeStartDate, beforeEndDate, beforeStatList, this.beforeStatList);
            this.dataHandler.c(startDate, endDate, afterStatList, this.afterStatList);
        }
        f2b.c("ConsumptionReachGoalView", "refreshData beforeStartDate:" + beforeStartDate + ",beforeEndDate:" + beforeEndDate + ",startDate:" + startDate + ",endDate:" + endDate);
        StringBuilder sb = new StringBuilder();
        sb.append("refreshData beforeStatList: ");
        sb.append(beforeStatList);
        f2b.c("ConsumptionReachGoalView", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("refreshData afterStatList: ");
        sb2.append(afterStatList);
        f2b.c("ConsumptionReachGoalView", sb2.toString());
        f2b.c("ConsumptionReachGoalView", "refreshData cost : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void E(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f2b.c("ConsumptionReachGoalView", "refreshDesc startTime : " + jCurrentTimeMillis);
        String strH = this.dataHandler.h(getContext(), true, beforeStartDate, beforeEndDate);
        final String strH2 = this.dataHandler.h(getContext(), false, startDate, endDate);
        this.dataHandler.o(this.subViewRoot, new Function4() { // from class: com.oplus.aiunit.vision.q14
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return t14.F(this.i, strH2, (TextView) obj, (TextView) obj2, (TextView) obj3, (TextView) obj4);
            }
        });
        View view = this.subViewRoot;
        TextView textView = view != null ? (TextView) view.findViewById(com.heytap.health.daily.R$id.before_text) : null;
        View view2 = this.subViewRoot;
        TextView textView2 = view2 != null ? (TextView) view2.findViewById(com.heytap.health.daily.R$id.after_text) : null;
        if (textView != null) {
            textView.setText(strH);
        }
        if (textView2 != null) {
            textView2.setText(strH2);
        }
        f2b.c("ConsumptionReachGoalView", "refreshDesc cost : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void G(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        long jCurrentTimeMillis = System.currentTimeMillis();
        E(beforeStartDate, beforeEndDate, startDate, endDate);
        B(beforeStartDate, beforeEndDate, startDate, endDate);
        c();
        f2b.c("ConsumptionReachGoalView", "refreshView cost : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final List<Entry> I(LocalDate startDate, List<ConsumptionCompareData> statList) {
        List<ConsumptionCompareData> list = statList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ConsumptionCompareData consumptionCompareData : list) {
            u45.Companion companion = u45.INSTANCE;
            arrayList.add(new Entry(companion.b(startDate, companion.j(consumptionCompareData.getTimestamp())) + startDate.getMonthValue(), consumptionCompareData.getReachGoalDays()));
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.b04
    public void c() {
        super.c();
        View view = this.chart;
        if (view instanceof WeekTrentChart) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.customChart.WeekTrentChart");
            ((WeekTrentChart) view).animateY();
        }
        View view2 = this.chart;
        if (view2 instanceof HealthLineChart) {
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
            ((HealthLineChart) view2).animateY(AnimatorUtil.INSTANCE.getDetailAnimateDur());
        }
    }

    @Override // com.oplus.aiunit.vision.b04
    @NotNull
    public String e() {
        String string = getContext().getString(com.heytap.health.daily.R$string.health_daily_card_reach_goal_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.b04
    public void h(@NotNull View rootView, @NotNull FrameLayout subViewRoot) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subViewRoot, "subViewRoot");
        View viewInflate = LayoutInflater.from(getContext()).inflate(z(), (ViewGroup) subViewRoot, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        this.subViewRoot = linearLayout;
        u45.Companion.WeekPair weekPairG = u45.INSTANCE.g(getMode());
        LocalDate beforeStartDate = weekPairG.getBeforeStartDate();
        LocalDate beforeEndDate = weekPairG.getBeforeEndDate();
        LocalDate startDate = weekPairG.getStartDate();
        LocalDate endDate = weekPairG.getEndDate();
        this.chart = u(beforeStartDate, beforeEndDate, startDate, endDate);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(com.heytap.health.daily.R$id.chart_content);
        this.chartParent = linearLayout2;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        LinearLayout linearLayout3 = this.chartParent;
        if (linearLayout3 != null) {
            linearLayout3.addView(this.chart, new LinearLayout.LayoutParams(-1, oth.a(getContext(), getMode() == CardMode.YEAR ? 154.0f : 138.0f)));
        }
        if (getMode() == CardMode.YEAR) {
            View viewInflate2 = LayoutInflater.from(getContext()).inflate(com.heytap.health.daily.R$layout.health_daily_view_consumption_goal_chart_bottom_text, (ViewGroup) subViewRoot, false);
            LinearLayout linearLayout4 = this.chartParent;
            if (linearLayout4 != null) {
                linearLayout4.addView(viewInflate2);
            }
        }
        E(beforeStartDate, beforeEndDate, startDate, endDate);
        B(beforeStartDate, beforeEndDate, startDate, endDate);
        subViewRoot.removeAllViews();
        subViewRoot.addView(linearLayout);
    }

    @Override // com.oplus.aiunit.vision.b04
    public boolean l() {
        return false;
    }

    public final int r(List<ConsumptionCompareData> statList) {
        if (getMode() == CardMode.YEAR) {
            Iterator<T> it = statList.iterator();
            int reachGoalDays = 0;
            while (it.hasNext()) {
                reachGoalDays += ((ConsumptionCompareData) it.next()).getReachGoalDays();
            }
            return reachGoalDays;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : statList) {
            ConsumptionCompareData consumptionCompareData = (ConsumptionCompareData) obj;
            if (consumptionCompareData.getCalorieGoal() > 0 && consumptionCompareData.getCalorie() >= consumptionCompareData.getCalorieGoal()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public final int s(List<ConsumptionCompareData> statList) {
        Iterator<T> it = statList.iterator();
        int reachGoalDays = 0;
        while (it.hasNext()) {
            reachGoalDays += ((ConsumptionCompareData) it.next()).getReachGoalDays();
        }
        return reachGoalDays;
    }

    public final View t(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        return new WeekTrentChart.Builder(getContext(), this.dataHandler.i(getContext(), getMode(), beforeStartDate, beforeEndDate, startDate, endDate, this.beforeStatList, this.afterStatList, true), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null).build();
    }

    public final View u(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        return getMode() == CardMode.YEAR ? v(beforeStartDate, startDate) : t(beforeStartDate, beforeEndDate, startDate, endDate);
    }

    public final View v(LocalDate beforeStartDate, LocalDate startDate) {
        HealthLineChart healthLineChart = new HealthLineChart(getContext());
        healthLineChart.getRenderer().getPaintRender().setStrokeJoin(Paint.Join.MITER);
        XAxis xAxis = healthLineChart.getXAxis();
        xAxis.setAxisMinimum(startDate.getMonthValue());
        xAxis.setAxisMaximum(startDate.getMonthValue() + 11);
        xAxis.setGranularity(1.0f);
        xAxis.setLabelCount(12);
        YAxis axisRight = healthLineChart.getAxisRight();
        axisRight.setAxisMinimum(-0.4f);
        axisRight.setAxisMaximum(33.0f);
        axisRight.setDrawGridLines(false);
        axisRight.setXOffset(10.0f);
        if (healthLineChart.getYAxisRenderer() != null) {
            healthLineChart.getYAxisRenderer().setDrawZeroGridLine(true);
            healthLineChart.getYAxisRenderer().setUseDefaultLabelPosition(true);
            healthLineChart.getYAxisRenderer().setYAxisValues(new float[]{0.0f, 10.0f, 21.0f, 31.0f});
        }
        healthLineChart.setShowYAxisStartLine(true);
        healthLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.r14
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return t14.w(i, d);
            }
        });
        healthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.s14
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return t14.x(i, d);
            }
        });
        healthLineChart.setData((HealthLineChart) y(beforeStartDate, startDate));
        return healthLineChart;
    }

    public final LineData y(LocalDate beforeStartDate, LocalDate startDate) {
        LineDataSet lineDataSet = new LineDataSet(I(beforeStartDate, this.beforeStatList), "");
        LineDataSet lineDataSet2 = new LineDataSet(I(startDate, this.afterStatList), "");
        H(lineDataSet, getContext().getColor(com.heytap.health.daily.R$color.health_daily_19000000));
        H(lineDataSet2, getContext().getColor(com.heytap.health.daily.R$color.lib_core_charts_daily_consumption_primary_color));
        LineData lineData = new LineData();
        lineData.addDataSet(lineDataSet);
        lineData.addDataSet(lineDataSet2);
        return lineData;
    }
}
