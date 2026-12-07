package com.heytap.sports.ui.statistics.ui;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.sports.R$string;
import com.heytap.sports.ui.statistics.bean.StepChartType;
import com.heytap.sports.ui.statistics.ui.StepRecordWeekFragment;
import com.heytap.sports.ui.statistics.utils.StepChartMarkerView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.yyk;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* loaded from: classes7.dex */
public class StepRecordWeekFragment extends StepRecordBaseFragment {
    public static final String F = "StepRecordWeekFragment";
    public long D;
    public long E;

    public class a extends MarkerViewValueFormatter {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            if (!(entry.getData() instanceof TimeStampedData)) {
                return null;
            }
            return ((int) ((TimeStampedData) entry.getData()).getY()) + " " + StepRecordWeekFragment.this.getString(R$string.sports_step_chart_marker_content);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            if (entry.getData() instanceof TimeStampedData) {
                return op9.d(((TimeStampedData) entry.getData()).getTimestamp(), "yyyMMMdd");
            }
            return null;
        }
    }

    public class b extends SimpleChartGestureListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(@NonNull ChartScrollState chartScrollState) {
            if (chartScrollState == ChartScrollState.IDLE) {
                StepRecordWeekFragment stepRecordWeekFragment = StepRecordWeekFragment.this;
                stepRecordWeekFragment.D = (long) (stepRecordWeekFragment.p.getLowestVisibleValueX() * StepRecordWeekFragment.this.p.getXAxisTimeUnit().getUnit());
                StepRecordWeekFragment stepRecordWeekFragment2 = StepRecordWeekFragment.this;
                stepRecordWeekFragment2.E = (long) (stepRecordWeekFragment2.p.getHighestVisibleValueX() * StepRecordWeekFragment.this.p.getXAxisTimeUnit().getUnit());
                f2b.o(StepRecordWeekFragment.F, "startTime : " + StepRecordWeekFragment.this.D + ",endTime : " + StepRecordWeekFragment.this.E);
                f2b.c(StepRecordWeekFragment.F, "lowX : " + StepRecordWeekFragment.this.p.getLowestVisibleX() + ",high : " + StepRecordWeekFragment.this.p.getHighestVisibleX());
                StepRecordWeekFragment.this.p.highlightMaxData();
                StepRecordWeekFragment.this.r0();
                StepRecordWeekFragment stepRecordWeekFragment3 = StepRecordWeekFragment.this;
                MutableLiveData<List<SportDataStat>> mutableLiveDataN = stepRecordWeekFragment3.n.n(stepRecordWeekFragment3.D, StepRecordWeekFragment.this.E);
                StepRecordWeekFragment stepRecordWeekFragment4 = StepRecordWeekFragment.this;
                mutableLiveDataN.observe(stepRecordWeekFragment4, stepRecordWeekFragment4.w);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StepRecordWeekFragment stepRecordWeekFragment = StepRecordWeekFragment.this;
            stepRecordWeekFragment.D = (long) (stepRecordWeekFragment.p.getLowestVisibleValueX() * StepRecordWeekFragment.this.p.getXAxisTimeUnit().getUnit());
            StepRecordWeekFragment stepRecordWeekFragment2 = StepRecordWeekFragment.this;
            stepRecordWeekFragment2.E = (long) (stepRecordWeekFragment2.p.getHighestVisibleValueX() * StepRecordWeekFragment.this.p.getXAxisTimeUnit().getUnit());
            StepRecordWeekFragment.this.p.highlightMaxData();
            StepRecordWeekFragment.this.r0();
        }
    }

    public StepRecordWeekFragment() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        this.D = LocalDateTime.ofEpochSecond(jCurrentTimeMillis, 0, zoneOffset).minusDays(6L).toInstant(zoneOffset).toEpochMilli();
        this.E = System.currentTimeMillis();
    }

    public static StepRecordWeekFragment G0() {
        return new StepRecordWeekFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String H0(int i, double d) {
        long unit = (long) (d * this.p.getXAxisTimeUnit().getUnit());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(unit));
        return i == 0 ? op9.d(unit, "MMMdd") : String.valueOf(calendar.get(5));
    }

    public static /* synthetic */ String x0(int i, double d) {
        return Math.round(d / 1000.0d) + "k";
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        this.n.p(4, 0L, System.currentTimeMillis()).observe(this, this.v);
        this.n.n(this.D, this.E).observe(this, this.w);
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public StepChartType n0() {
        return StepChartType.WEEK;
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void o0() {
        this.p.setXAxisLabelCount(7);
        this.p.setBarWidth(0.19723865f);
        this.p.setRadius(10.0f);
        this.p.setXAxisTimeUnit(TimeUnit.DAY);
        this.p.getXAxis().setGranularity(1.0f);
        this.p.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.tdl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return this.a.H0(i, d);
            }
        });
        this.p.setYAxisMinimum(0.0f);
        this.p.setYAxisLabelCount(4);
        this.p.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.udl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepRecordWeekFragment.x0(i, d);
            }
        });
        this.p.setMarker(new StepChartMarkerView(this.p.getContext(), new a()));
        this.p.setExtraTopOffset(54.0f);
        this.p.setOnChartGestureListener(new b());
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void p0(List<TimeStampedData> list) {
        String str = F;
        f2b.o(str, "get week day data success");
        if (list.isEmpty()) {
            f2b.o(str, "week day data list is empty");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            ZoneOffset zoneOffset = ZoneOffset.UTC;
            list.add(new TimeStampedData(LocalDateTime.ofEpochSecond(jCurrentTimeMillis, 0, zoneOffset).minusDays(6L).toInstant(zoneOffset).toEpochMilli(), 0.0f));
        }
        List<TimeStampedData> listM0 = StepRecordBaseFragment.m0(list, 7);
        HealthTimeXBarChart healthTimeXBarChart = this.p;
        healthTimeXBarChart.setXStart(healthTimeXBarChart.getXAxisTimeUnit().timeStampToUnitDouble(listM0.get(0).getTimestamp()));
        this.p.setBarData(listM0);
        this.p.setVisibleXRange(0.0f, 6.0f);
        this.p.setXAxisMinimum(0.0f);
        this.p.setXAxisMaximum(listM0.size() - 1);
        HealthTimeXBarChart healthTimeXBarChart2 = this.p;
        healthTimeXBarChart2.moveViewToX(healthTimeXBarChart2.getXAxisMaximum());
        this.p.addViewportJob(new c());
        t0(listM0);
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void q0(List<SportDataStat> list) {
        String str = F;
        f2b.o(str, "observe month step stat data");
        f2b.o(str, "list :" + list.toString());
        SportDataStat sportDataStat = list.get(0);
        long totalSteps = (long) sportDataStat.getTotalSteps();
        float totalCalories = (float) sportDataStat.getTotalCalories();
        long totalDistance = sportDataStat.getTotalDistance();
        String strValueOf = String.valueOf(sportDataStat.getStepsGoalComplete());
        this.q.setText(String.valueOf(totalSteps));
        this.r.setText(yyk.s(totalDistance));
        this.s.setText(new DecimalFormat("0").format(Math.floor(totalCalories / 1000.0f)));
        this.t.setText(strValueOf);
    }
}
