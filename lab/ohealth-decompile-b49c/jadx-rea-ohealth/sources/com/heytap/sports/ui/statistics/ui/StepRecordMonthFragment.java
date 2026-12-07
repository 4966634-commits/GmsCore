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
import com.heytap.sports.ui.statistics.ui.StepRecordMonthFragment;
import com.heytap.sports.ui.statistics.utils.StepChartMarkerView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.yyk;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* loaded from: classes7.dex */
public class StepRecordMonthFragment extends StepRecordBaseFragment {
    public static final String F = "StepRecordMonthFragment";
    public long D = LocalDateTime.now().minusDays(30).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    public long E = System.currentTimeMillis();

    public class a extends MarkerViewValueFormatter {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            if (!(entry.getData() instanceof TimeStampedData)) {
                return null;
            }
            return ((int) ((TimeStampedData) entry.getData()).getY()) + " " + StepRecordMonthFragment.this.getString(R$string.sports_step_chart_marker_content);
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
                StepRecordMonthFragment stepRecordMonthFragment = StepRecordMonthFragment.this;
                stepRecordMonthFragment.D = (long) (stepRecordMonthFragment.p.getLowestVisibleValueX() * StepRecordMonthFragment.this.p.getXAxisTimeUnit().getUnit());
                StepRecordMonthFragment stepRecordMonthFragment2 = StepRecordMonthFragment.this;
                stepRecordMonthFragment2.E = (long) (stepRecordMonthFragment2.p.getHighestVisibleValueX() * StepRecordMonthFragment.this.p.getXAxisTimeUnit().getUnit());
                f2b.c(StepRecordMonthFragment.F, "2 startTime : " + StepRecordMonthFragment.this.D + ",endTime : " + StepRecordMonthFragment.this.E);
                StepRecordMonthFragment.this.p.highlightMaxData();
                StepRecordMonthFragment.this.r0();
                StepRecordMonthFragment stepRecordMonthFragment3 = StepRecordMonthFragment.this;
                MutableLiveData<List<SportDataStat>> mutableLiveDataN = stepRecordMonthFragment3.n.n(stepRecordMonthFragment3.D, StepRecordMonthFragment.this.E);
                StepRecordMonthFragment stepRecordMonthFragment4 = StepRecordMonthFragment.this;
                mutableLiveDataN.observe(stepRecordMonthFragment4, stepRecordMonthFragment4.w);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StepRecordMonthFragment stepRecordMonthFragment = StepRecordMonthFragment.this;
            stepRecordMonthFragment.D = (long) (stepRecordMonthFragment.p.getLowestVisibleValueX() * StepRecordMonthFragment.this.p.getXAxisTimeUnit().getUnit());
            StepRecordMonthFragment stepRecordMonthFragment2 = StepRecordMonthFragment.this;
            stepRecordMonthFragment2.E = (long) (stepRecordMonthFragment2.p.getHighestVisibleValueX() * StepRecordMonthFragment.this.p.getXAxisTimeUnit().getUnit());
            StepRecordMonthFragment.this.p.highlightMaxData();
            StepRecordMonthFragment.this.r0();
        }
    }

    public static StepRecordMonthFragment G0() {
        return new StepRecordMonthFragment();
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
        f2b.c(F, "1 startTime : " + this.D + ",endTime : " + this.E);
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public StepChartType n0() {
        return StepChartType.MONTH;
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void o0() {
        this.p.setXAxisTimeUnit(TimeUnit.DAY);
        this.p.enableFormatXLabelFromLowX();
        this.p.setXAxisLabelCount(30);
        this.p.getXAxis().setGranularity(3.0f);
        this.p.setBarWidth(0.4f);
        this.p.setRadius(4.0f);
        this.p.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.rdl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return this.a.H0(i, d);
            }
        });
        this.p.setYAxisMinimum(0.0f);
        this.p.setYAxisLabelCount(4);
        this.p.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.sdl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepRecordMonthFragment.x0(i, d);
            }
        });
        this.p.setMarker(new StepChartMarkerView(this.p.getContext(), new a()));
        this.p.setExtraTopOffset(54.0f);
        this.p.setOnChartGestureListener(new b());
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void p0(List<TimeStampedData> list) {
        if (list.isEmpty()) {
            f2b.o(F, "month consumption data list is empty");
            list.add(new TimeStampedData(LocalDateTime.now().minusDays(30L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), 0.0f));
        }
        List<TimeStampedData> listM0 = StepRecordBaseFragment.m0(list, 31);
        HealthTimeXBarChart healthTimeXBarChart = this.p;
        healthTimeXBarChart.setXStart(healthTimeXBarChart.getXAxisTimeUnit().timeStampToUnitDouble(listM0.get(0).getTimestamp()));
        this.p.setBarData(listM0);
        this.p.setVisibleXRange(1.0f, 30.0f);
        this.p.setXAxisMinimum(0.0f);
        this.p.setXAxisMaximum(listM0.size() - 1);
        HealthTimeXBarChart healthTimeXBarChart2 = this.p;
        healthTimeXBarChart2.moveViewToX(healthTimeXBarChart2.getXAxisMaximum());
        this.p.addViewportJob(new c());
        t0(listM0);
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void q0(List<SportDataStat> list) {
        f2b.o(F, "observe month step stat data");
        SportDataStat sportDataStat = list.get(0);
        long totalSteps = sportDataStat.getTotalSteps();
        float totalCalories = sportDataStat.getTotalCalories();
        long totalDistance = sportDataStat.getTotalDistance();
        String strValueOf = String.valueOf(sportDataStat.getStepsGoalComplete());
        this.q.setText(String.valueOf(totalSteps));
        this.r.setText(yyk.s(totalDistance));
        this.s.setText(new DecimalFormat("0").format(Math.floor(totalCalories / 1000.0f)));
        this.t.setText(strValueOf);
    }
}
