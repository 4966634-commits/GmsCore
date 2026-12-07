package com.heytap.health.stress.ui;

import android.R;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.base.R$string;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.stress.R$color;
import com.heytap.health.stress.bean.StressBean;
import com.heytap.health.stress.ui.StressHistoryMonthFragment;
import com.heytap.health.stress.util.ChartType;
import com.heytap.health.stress.util.StressChartTouchListener;
import com.oplus.aiunit.vision.bpl;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.eil;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rnl;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00062\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0003J\u001f\u0010$\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/heytap/health/stress/ui/StressHistoryMonthFragment;", "Lcom/heytap/health/stress/ui/StressHistoryBaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "m3", "v1", "Lcom/heytap/health/stress/bean/StressBean;", "stressBean", "s3", "(Lcom/heytap/health/stress/bean/StressBean;)V", "", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "statList", "q3", "(Ljava/util/List;)V", "z2", "x2", "Ljava/time/LocalDate;", "date", "B2", "(Ljava/time/LocalDate;)V", "", "startTime", "endTime", "V3", "(JJ)V", "P3", "timestamp", "", "amount", "E3", "(JI)J", "Landroidx/lifecycle/Observer;", "", "h0", "Landroidx/lifecycle/Observer;", "setChartDataObserver", "I0", "()Ljava/time/LocalDate;", "chartCurrentStartTime", "Lcom/heytap/health/stress/util/ChartType;", "L0", "()Lcom/heytap/health/stress/util/ChartType;", "chartType", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StressHistoryMonthFragment extends StressHistoryBaseFragment {

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public final Observer<Boolean> setChartDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.anl
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryMonthFragment.Q3(this.i, ((Boolean) obj).booleanValue());
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/stress/ui/StressHistoryMonthFragment$a", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            rnl.c(StressHistoryMonthFragment.this.getTAG(), "month onScrollStateChanged: " + state.name());
            if (state == ChartScrollState.IDLE) {
                long lowestVisibleValueX = (long) ((StressHistoryMonthFragment.this.W0().getLowestVisibleValueX() + StressHistoryMonthFragment.this.W0().getBarWidth()) * StressHistoryMonthFragment.this.W0().getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) ((StressHistoryMonthFragment.this.W0().getHighestVisibleValueX() + StressHistoryMonthFragment.this.W0().getBarWidth()) * StressHistoryMonthFragment.this.W0().getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                rnl.c(StressHistoryMonthFragment.this.getTAG(), "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)));
                if (StressHistoryMonthFragment.this.getMLastStartTime() == epochMilli && StressHistoryMonthFragment.this.getMLastEndTime() == epochMilli2) {
                    return;
                }
                StressHistoryMonthFragment.this.S2(epochMilli);
                StressHistoryMonthFragment.this.P2(epochMilli2);
                StressHistoryMonthFragment.this.P3();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/stress/ui/StressHistoryMonthFragment$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            StressHistoryMonthFragment.this.g3(null);
            StressHistoryMonthFragment.this.u3();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            StressHistoryMonthFragment.this.g3(e);
            StressHistoryMonthFragment.this.u3();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/stress/ui/StressHistoryMonthFragment$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends MarkerViewValueFormatter {
        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.stress.bean.StressCandleData");
            eil eilVar = (eil) data;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(eilVar.getMinimum()), Integer.valueOf(eilVar.getMaximum())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.stress.bean.StressCandleData");
            String strD = op9.d(((eil) data).getTimestamp(), "yyyyMMMd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            return strD;
        }
    }

    public static final String F3(int i, double d) {
        return i == 0 ? "" : c3d.h((int) d);
    }

    public static final String M3(StressHistoryMonthFragment stressHistoryMonthFragment, int i, double d) {
        long unit = (long) (stressHistoryMonthFragment.W0().getXAxisTimeUnit().getUnit() * d);
        if (i == 0) {
            unit = (long) ((d + 1) * stressHistoryMonthFragment.W0().getXAxisTimeUnit().getUnit());
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(unit));
        return i == 0 ? op9.d(unit, "MMMd") : op9.b(unit, System.currentTimeMillis()) ? stressHistoryMonthFragment.getString(R$string.lib_base_chart_today) : c3d.h(calendar.get(5));
    }

    public static final void O3(StressHistoryMonthFragment stressHistoryMonthFragment) {
        if (stressHistoryMonthFragment.W0().getRendererXAxis() instanceof HealthXAxisRenderer) {
            float width = stressHistoryMonthFragment.W0().getWidth() - oth.a(stressHistoryMonthFragment.getContext(), 34.0f);
            XAxisRenderer rendererXAxis = stressHistoryMonthFragment.W0().getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer");
            ((HealthXAxisRenderer) rendererXAxis).setGridLinePos(new float[]{0.0f, width / 2, width});
        }
    }

    public static final void Q3(StressHistoryMonthFragment stressHistoryMonthFragment, boolean z) {
        if (z) {
            rnl.a(stressHistoryMonthFragment.getTAG(), "set data success");
            LocalDateTime localDateTimeWith = stressHistoryMonthFragment.s2(stressHistoryMonthFragment.getMDefaultEndTime()).with(TemporalAdjusters.firstDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
            stressHistoryMonthFragment.S2(stressHistoryMonthFragment.h2(localDateTimeWith));
            stressHistoryMonthFragment.P2(stressHistoryMonthFragment.M0(stressHistoryMonthFragment.getMLastStartTime()));
            stressHistoryMonthFragment.V3(stressHistoryMonthFragment.getMLastStartTime(), stressHistoryMonthFragment.getMLastEndTime());
            stressHistoryMonthFragment.t2(stressHistoryMonthFragment.W0().getXAxisTimeUnit().timeStampToUnitDouble(stressHistoryMonthFragment.getMLastStartTime()) - stressHistoryMonthFragment.W0().getBarWidth());
        }
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void B2(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        rnl.c(getTAG(), "Stress History Month");
        long lowestVisibleValueX = (long) ((W0().getLowestVisibleValueX() + W0().getBarWidth()) * W0().getXAxisTimeUnit().getUnit());
        long jE3 = E3(date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), 0);
        if (lowestVisibleValueX == jE3) {
            return;
        }
        S2(jE3);
        P2(M0(jE3));
        W0().moveToDataX(W0().getXAxisTimeUnit().timeStampToUnitDouble(jE3) - W0().getBarWidth());
        P3();
        A0();
    }

    public final long E3(long timestamp, int amount) {
        LocalDateTime localDateTimeWith = s2(timestamp).plusMonths(amount).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    @NotNull
    public LocalDate I0() {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((W0().getLowestVisibleValueX() + W0().getBarWidth()) * W0().getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    @NotNull
    public ChartType L0() {
        return ChartType.MONTH;
    }

    public final void P3() {
        B0(k1(), getMLastStartTime(), getMLastEndTime());
        D0(V0(), getMLastStartTime(), getMLastEndTime());
        V3(getMLastStartTime(), getMLastEndTime());
        t3(M0(System.currentTimeMillis()));
    }

    public final void V3(long startTime, long endTime) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate();
        if (localDate.getDayOfMonth() == localDate.with(TemporalAdjusters.firstDayOfMonth()).getDayOfMonth()) {
            q1().setText(op9.d(startTime, "yyyyMMM"));
            return;
        }
        if (localDate.getYear() != LocalDate.now().getYear()) {
            if (localDate.getMonth() == localDate2.getMonth()) {
                q1().setText(op9.d(startTime, "yyyyMMM"));
                return;
            }
            String strD = op9.d(startTime, "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            String strD2 = op9.d(endTime, "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
            q1().setText(getResources().getString(com.heytap.health.stress.R$string.health_stress_format_date, strD, strD2));
            return;
        }
        if (localDate.getMonth() == localDate2.getMonth()) {
            q1().setText(op9.d(startTime, "yyyyMMM"));
            return;
        }
        String strD3 = op9.d(startTime, "MMMd");
        Intrinsics.checkNotNullExpressionValue(strD3, "localeDateFormat(...)");
        String strD4 = op9.d(endTime, "MMMd");
        Intrinsics.checkNotNullExpressionValue(strD4, "localeDateFormat(...)");
        q1().setText(getResources().getString(com.heytap.health.stress.R$string.health_stress_format_date, strD3, strD4));
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        W0().getObservableChartData().observe(this, this.setChartDataObserver);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        t1().setText(com.heytap.health.stress.R$string.health_stress_range1);
        c1().h(com.heytap.health.stress.R$string.health_stress_average, "- -");
        c1().j(com.heytap.health.stress.R$string.health_stress_max, "- -");
        c1().k(com.heytap.health.stress.R$string.health_stress_assess, "- -");
        n1().setTitle(com.heytap.health.stress.R$string.health_stress_percent);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void m3() {
        rnl.c(getTAG(), "month startFetchData");
        F0(Z0(), 4, getMStartTime(), getMEndTime(), getMStartTime(), L0());
        S2(getMDefaultStartTime());
        P2(getMDefaultEndTime());
        P3();
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void q3(@Nullable List<? extends StressDataStat> statList) {
        Intrinsics.checkNotNull(statList);
        if (statList.isEmpty()) {
            h3();
            return;
        }
        StressDataStat stressDataStat = statList.get(0);
        if (bpl.e(stressDataStat)) {
            h3();
            return;
        }
        n1().setData(stressDataStat);
        c1().h(com.heytap.health.stress.R$string.health_stress_average, String.valueOf(stressDataStat.getAverageStress()));
        c1().j(com.heytap.health.stress.R$string.health_stress_max, String.valueOf(stressDataStat.getMaxStress()));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(stressDataStat.getMinStress()), Integer.valueOf(stressDataStat.getMaxStress())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        t1().setVisibility(0);
        s1().setText(str);
        s1().setVisibility(0);
        r1().setText("");
        r1().setVisibility(8);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void s3(@Nullable StressBean stressBean) throws Resources.NotFoundException {
        d3(true);
        Intrinsics.checkNotNull(stressBean);
        if (!stressBean.isShowEmptyChart()) {
            d3(false);
        }
        X0().clear();
        List<eil> listX0 = X0();
        List<eil> stressCandleDataList = stressBean.getStressCandleDataList();
        Intrinsics.checkNotNullExpressionValue(stressCandleDataList, "getStressCandleDataList(...)");
        listX0.addAll(stressCandleDataList);
        W0().setXAxisMinimum(W0().getXAxisTimeUnit().timeStampToUnitDouble(getMStartTime()));
        W0().setXAxisMaximum(W0().getXAxisTimeUnit().timeStampToUnitDouble(getMEndTime()));
        W0().setVisibleXRange(30.0f, 30.0f);
        W0().setStressCandleData(stressBean.getStressCandleDataList());
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void v1() {
        W0().setStyle(HeartRateBarChart.Style.MONTH);
        W0().setXAxisTimeUnit(TimeUnit.DAY);
        W0().setBarWidth(0.5f);
        W0().setRadius(2.0f);
        W0().setYAxisValues(new float[]{0.0f, 30.0f, 60.0f, 80.0f, 100.0f});
        W0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.bnl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StressHistoryMonthFragment.F3(i, d);
            }
        });
        W0().setYAxisMinimum(0.0f);
        W0().setYAxisMaximum(100.0f);
        W0().setShowYAxisStartLine(true);
        W0().setShowYAxisEndLine(true);
        W0().getXAxis().setGranularity(1.0f);
        W0().setBarColor(requireActivity().getColor(R$color.health_stress_relax));
        W0().setBarGradientColor(null);
        W0().setForceCandleHeightBiggerThanWidth(false);
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{oth.a(getContext(), 3.0f), oth.a(getContext(), 3.0f)}, 0.0f);
        W0().getAxisRight().setGridDashedLine(dashPathEffect);
        W0().setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        W0().setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        W0().setUseDefaultLabelPosition(true);
        W0().getAxisRight().setYOffset(10.0f);
        W0().getAxisRight().setXOffset(6.4f);
        W0().setLeftOffset(0.0f);
        W0().setRightOffset(36.0f);
        W0().setExtraTopOffset(78.0f);
        W0().setBarMinHeight(oth.a(jf8.a(), 2.0f));
        XAxis xAxis = W0().getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(R.color.transparent);
        xAxis.setLabelCount(5, true);
        xAxis.setDrawGridLines(true);
        xAxis.setGridDashedLine(dashPathEffect);
        xAxis.setGridLineWidth(0.6f);
        W0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.cnl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StressHistoryMonthFragment.M3(this.a, i, d);
            }
        });
        W0().setOnTouchListener((ChartTouchListener) new StressChartTouchListener(this, W0(), W0().getViewPortHandler().getMatrixTouch(), 3.0f, 1));
        CommonMarkerView commonMarkerView = new CommonMarkerView(requireActivity(), new c());
        W0().setOnChartGestureListener(new a());
        W0().setMarker(commonMarkerView);
        W0().setOnChartValueSelectedListener(new b());
        W0().post(new Runnable() { // from class: com.oplus.aiunit.vision.dnl
            @Override // java.lang.Runnable
            public final void run() {
                StressHistoryMonthFragment.O3(this.i);
            }
        });
        W0().setVisibility(4);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void x2() {
        long lowestVisibleValueX = (long) ((W0().getLowestVisibleValueX() + W0().getBarWidth()) * W0().getXAxisTimeUnit().getUnit());
        long highestVisibleValueX = (long) ((W0().getHighestVisibleValueX() + W0().getBarWidth()) * W0().getXAxisTimeUnit().getUnit());
        l3("month current startTime:", lowestVisibleValueX);
        l3("month current endTime: ", highestVisibleValueX);
        long jE3 = E3(lowestVisibleValueX, 1);
        l3("month next startTime", jE3);
        S2(jE3);
        P2(M0(jE3));
        W0().moveToDataX(W0().getXAxisTimeUnit().timeStampToUnitDouble(jE3) - W0().getBarWidth());
        P3();
        V3(getMLastStartTime(), getMLastEndTime());
        t3(M0(System.currentTimeMillis()));
        A0();
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void z2() {
        long lowestVisibleValueX = (long) ((W0().getLowestVisibleValueX() + W0().getBarWidth()) * W0().getXAxisTimeUnit().getUnit());
        l3("month current startTime:", lowestVisibleValueX);
        long jE3 = i55.i(lowestVisibleValueX) != 1 ? E3(lowestVisibleValueX, 0) : E3(lowestVisibleValueX, -1);
        l3("month previous startTime", jE3);
        S2(jE3);
        P2(M0(jE3));
        W0().moveToDataX(W0().getXAxisTimeUnit().timeStampToUnitDouble(jE3) - W0().getBarWidth());
        P3();
        V3(getMLastStartTime(), getMLastEndTime());
        t3(M0(System.currentTimeMillis()));
        A0();
    }
}
