package com.heytap.health.stress.ui;

import android.R;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.view.View;
import androidx.camera.video.AudioStats;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.stress.R$color;
import com.heytap.health.stress.R$string;
import com.heytap.health.stress.bean.StressBean;
import com.heytap.health.stress.ui.StressHistoryYearFragment;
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
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.TemporalField;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00072\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\tR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/heytap/health/stress/ui/StressHistoryYearFragment;", "Lcom/heytap/health/stress/ui/StressHistoryBaseFragment;", "<init>", "()V", "", "startTime", "endTime", "", "Y3", "(JJ)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "m3", "v1", "Lcom/heytap/health/stress/bean/StressBean;", "stressBean", "s3", "(Lcom/heytap/health/stress/bean/StressBean;)V", "", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "statList", "q3", "(Ljava/util/List;)V", "z2", "x2", "Ljava/time/LocalDate;", "date", "B2", "(Ljava/time/LocalDate;)V", "time", "", "F3", "(J)F", "Q3", "Landroidx/lifecycle/Observer;", "", "h0", "Landroidx/lifecycle/Observer;", "setChartDataObserver", "E3", "()J", "statStartTime", "I0", "()Ljava/time/LocalDate;", "chartCurrentStartTime", "Lcom/heytap/health/stress/util/ChartType;", "L0", "()Lcom/heytap/health/stress/util/ChartType;", "chartType", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StressHistoryYearFragment extends StressHistoryBaseFragment {

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public final Observer<Boolean> setChartDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.lnl
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryYearFragment.V3(this.i, ((Boolean) obj).booleanValue());
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/stress/ui/StressHistoryYearFragment$a", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            rnl.c(StressHistoryYearFragment.this.getTAG(), "year onScrollStateChanged: " + state.name());
            if (state == ChartScrollState.IDLE) {
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(StressHistoryYearFragment.this.X0().get(Math.round((float) (StressHistoryYearFragment.this.W0().getLowestVisibleValueX() + StressHistoryYearFragment.this.W0().getBarWidth()))).getTimestamp()), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), ZoneId.systemDefault()).plusYears(1L).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                rnl.c(StressHistoryYearFragment.this.getTAG(), "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)));
                if (StressHistoryYearFragment.this.getMLastStartTime() == epochMilli && StressHistoryYearFragment.this.getMLastEndTime() == epochMilli2) {
                    return;
                }
                StressHistoryYearFragment.this.Q3(epochMilli, epochMilli2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/stress/ui/StressHistoryYearFragment$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            StressHistoryYearFragment.this.g3(null);
            StressHistoryYearFragment.this.u3();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            StressHistoryYearFragment.this.g3(e);
            StressHistoryYearFragment.this.u3();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/stress/ui/StressHistoryYearFragment$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            String strD = op9.d(((eil) data).getTimestamp(), "yyyyMM");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            return strD;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String M3(int i, double d) {
        return i == 0 ? "" : c3d.h((int) d);
    }

    public static final String O3(StressHistoryYearFragment stressHistoryYearFragment, int i, double d) {
        int i2 = (int) d;
        if (i2 < 0 || stressHistoryYearFragment.X0().size() <= i2) {
            return "";
        }
        long timestamp = stressHistoryYearFragment.X0().get(i2).getTimestamp();
        return i == 0 ? op9.d(timestamp, "MMM") : String.valueOf(LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().getMonthValue());
    }

    public static final void P3(StressHistoryYearFragment stressHistoryYearFragment) {
        if (stressHistoryYearFragment.W0().getRendererXAxis() instanceof HealthXAxisRenderer) {
            float width = stressHistoryYearFragment.W0().getWidth() - oth.a(stressHistoryYearFragment.getContext(), 34.0f);
            XAxisRenderer rendererXAxis = stressHistoryYearFragment.W0().getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer");
            ((HealthXAxisRenderer) rendererXAxis).setGridLinePos(new float[]{0.0f, width / 2, width});
        }
    }

    public static final void V3(StressHistoryYearFragment stressHistoryYearFragment, boolean z) {
        if (z) {
            rnl.a(stressHistoryYearFragment.getTAG(), "set data success");
            stressHistoryYearFragment.t2(stressHistoryYearFragment.F3(stressHistoryYearFragment.getMDefaultStartTime()));
        }
    }

    private final void Y3(long startTime, long endTime) {
        if (i55.q(startTime) == i55.q(endTime)) {
            q1().setText(op9.d(startTime, "yyyy"));
        } else {
            q1().setText(getResources().getString(R$string.health_stress_format_date, op9.d(startTime, "yyyyMMM"), op9.d(endTime, "yyyyMMM")));
        }
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void B2(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        rnl.c(getTAG(), "Stress History Year");
        long epochMilli = date.with((TemporalField) ChronoField.DAY_OF_YEAR, 1L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long jS0 = S0(epochMilli);
        if (jS0 > getMEndTime()) {
            jS0 = getMEndTime();
            epochMilli = E3();
        }
        W0().getBarWidth();
        W0().moveToDataX(F3(date.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()));
        Q3(epochMilli, jS0);
        A0();
    }

    public long E3() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(getMEndTime()), ZoneId.systemDefault()).toLocalDate().minusMonths(11L).with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final float F3(long time) {
        long jT0 = T0(time);
        int size = X0().size();
        for (int i = 0; i < size; i++) {
            if (X0().get(i).getTimestamp() >= jT0) {
                return (i - 1) + W0().getBarWidth();
            }
        }
        return 0.0f;
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    @NotNull
    public LocalDate I0() {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(X0().get(MathKt.roundToInt((float) (W0().getLowestVisibleValueX() + W0().getBarWidth()))).getTimestamp()), ZoneId.systemDefault()).with(TemporalAdjusters.firstDayOfYear()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    @NotNull
    public ChartType L0() {
        return ChartType.YEAR;
    }

    public final void Q3(long startTime, long endTime) {
        S2(startTime);
        P2(endTime);
        B0(k1(), startTime, endTime);
        D0(V0(), startTime, endTime);
        Y3(startTime, endTime);
        t3(getMEndTime());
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
        t1().setText(R$string.health_stress_range1);
        c1().h(R$string.health_stress_average, "- -");
        c1().j(R$string.health_stress_max, "- -");
        c1().k(R$string.health_stress_assess, "- -");
        n1().setTitle(R$string.health_stress_percent);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void m3() {
        rnl.c(getTAG(), "year startFetchData");
        F0(Z0(), 6, getMStartTime(), getMEndTime(), getMStartTime(), L0());
        Q3(getMDefaultStartTime(), getMDefaultEndTime());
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
        c1().h(R$string.health_stress_average, String.valueOf(stressDataStat.getAverageStress()));
        c1().j(R$string.health_stress_max, String.valueOf(stressDataStat.getMaxStress()));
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
        Intrinsics.checkNotNull(stressBean);
        d3(stressBean.isShowEmptyChart());
        if (stressBean.getStressCandleDataList().isEmpty()) {
            return;
        }
        X0().clear();
        List<eil> listX0 = X0();
        List<eil> stressCandleDataList = stressBean.getStressCandleDataList();
        Intrinsics.checkNotNullExpressionValue(stressCandleDataList, "getStressCandleDataList(...)");
        listX0.addAll(stressCandleDataList);
        W0().setXAxisMinimum(AudioStats.AUDIO_AMPLITUDE_NONE);
        W0().setXAxisMaximum(stressBean.getStressCandleDataList().size() - 1);
        W0().setVisibleXRange(11.0f, 11.0f);
        W0().setStressCandleData(stressBean.getStressCandleDataList());
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void v1() {
        W0().setStyle(HeartRateBarChart.Style.YEAR);
        W0().setBarWidth(0.5f);
        W0().setRadius(2.0f);
        W0().setXAxisLabelCount(12);
        W0().setYAxisValues(new float[]{0.0f, 30.0f, 60.0f, 80.0f, 100.0f});
        W0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.mnl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StressHistoryYearFragment.M3(i, d);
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
        W0().getAxisRight().setXOffset(6.5f);
        W0().setLeftOffset(0.0f);
        W0().setRightOffset(40.0f);
        W0().setExtraTopOffset(78.0f);
        W0().setBarMinHeight(oth.a(jf8.a(), 2.0f));
        XAxis xAxis = W0().getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(R.color.transparent);
        xAxis.setGranularity(1.0f);
        xAxis.setDrawGridLines(true);
        xAxis.setGridDashedLine(dashPathEffect);
        xAxis.setGridLineWidth(0.6f);
        W0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.nnl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StressHistoryYearFragment.O3(this.a, i, d);
            }
        });
        W0().setOnTouchListener((ChartTouchListener) new StressChartTouchListener(this, W0(), W0().getViewPortHandler().getMatrixTouch(), 3.0f, 2));
        CommonMarkerView commonMarkerView = new CommonMarkerView(requireActivity(), new c());
        W0().setOnChartGestureListener(new a());
        W0().setMarker(commonMarkerView);
        W0().setOnChartValueSelectedListener(new b());
        W0().post(new Runnable() { // from class: com.oplus.aiunit.vision.onl
            @Override // java.lang.Runnable
            public final void run() {
                StressHistoryYearFragment.P3(this.i);
            }
        });
        W0().setVisibility(4);
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void x2() {
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(X0().get(MathKt.roundToInt((float) (W0().getLowestVisibleValueX() + (W0().getBarWidth() / 2)))).getTimestamp()), ZoneId.systemDefault()).toLocalDate().plusYears(1L).with((TemporalField) ChronoField.DAY_OF_YEAR, 1L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long jS0 = S0(epochMilli);
        W0().getBarWidth();
        W0().moveToDataX(F3(epochMilli));
        Q3(epochMilli, jS0);
        A0();
    }

    @Override // com.heytap.health.stress.ui.StressHistoryBaseFragment
    public void z2() {
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(X0().get(MathKt.roundToInt((float) (W0().getLowestVisibleValueX() + W0().getBarWidth()))).getTimestamp()), ZoneId.systemDefault()).toLocalDate().plusYears(-1L).with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long jS0 = S0(epochMilli);
        W0().getBarWidth();
        W0().moveToDataX(F3(epochMilli));
        Q3(epochMilli, jS0);
        A0();
    }
}
