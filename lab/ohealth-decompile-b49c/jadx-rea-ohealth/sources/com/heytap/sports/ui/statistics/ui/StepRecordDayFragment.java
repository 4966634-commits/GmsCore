package com.heytap.sports.ui.statistics.ui;

import android.view.View;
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
import com.heytap.sports.ui.statistics.ui.StepRecordDayFragment;
import com.heytap.sports.ui.statistics.utils.StepChartMarkerView;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.yyk;
import java.text.DecimalFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* loaded from: classes7.dex */
public class StepRecordDayFragment extends StepRecordBaseFragment {
    public static final String M = "StepRecordDayFragment";
    public long D = h55.r(System.currentTimeMillis());
    public long E = h55.l(System.currentTimeMillis());
    public final int F = 200000;
    public final int G = 400000;
    public final int H = 800000;
    public final int I = 6;
    public final int L = 2400;

    public class a extends MarkerViewValueFormatter {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            if (!(entry.getData() instanceof TimeStampedData)) {
                return null;
            }
            return bra.o("#", (int) ((TimeStampedData) entry.getData()).getY()) + " " + StepRecordDayFragment.this.getString(R$string.sports_step_chart_marker_content);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            if (!(entry.getData() instanceof TimeStampedData)) {
                return null;
            }
            TimeStampedData timeStampedData = (TimeStampedData) entry.getData();
            return op9.d(timeStampedData.getTimestamp(), "MMMdd HH") + "-" + op9.d(timeStampedData.getTimestamp() + 3600000, "HH");
        }
    }

    public class b extends SimpleChartGestureListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(@NonNull ChartScrollState chartScrollState) {
            if (chartScrollState == ChartScrollState.IDLE) {
                StepRecordDayFragment stepRecordDayFragment = StepRecordDayFragment.this;
                stepRecordDayFragment.D = (long) (stepRecordDayFragment.p.getLowestVisibleValueX() * StepRecordDayFragment.this.p.getXAxisTimeUnit().getUnit());
                StepRecordDayFragment stepRecordDayFragment2 = StepRecordDayFragment.this;
                stepRecordDayFragment2.E = (long) (stepRecordDayFragment2.p.getHighestVisibleValueX() * StepRecordDayFragment.this.p.getXAxisTimeUnit().getUnit());
                f2b.o(StepRecordDayFragment.M, "startTime : " + StepRecordDayFragment.this.D + ",endTime : " + StepRecordDayFragment.this.E);
                StepRecordDayFragment.this.p.highlightMaxData(false);
                LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli((long) (((double) (((int) (StepRecordDayFragment.this.p.getLowestVisibleValueX() + StepRecordDayFragment.this.p.getHighestVisibleValueX())) / 2)) * StepRecordDayFragment.this.p.getXAxisTimeUnit().getUnit())), ZoneId.systemDefault());
                long epochMilli = localDateTimeOfInstant.toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = localDateTimeOfInstant.toLocalDate().plusDays(1L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
                f2b.c(StepRecordDayFragment.M, "currentDayStartTime : " + epochMilli + ",currentDayEndTime : " + epochMilli2);
                f2b.c(StepRecordDayFragment.M, "dayTime : " + i55.a(epochMilli, "yyyy-MM-dd-HH-mm") + ",endTime : " + i55.a(epochMilli2, "yyyy-MM-dd-HH-mm"));
                MutableLiveData<List<SportDataStat>> mutableLiveDataN = StepRecordDayFragment.this.n.n(epochMilli, epochMilli2);
                StepRecordDayFragment stepRecordDayFragment3 = StepRecordDayFragment.this;
                mutableLiveDataN.observe(stepRecordDayFragment3, stepRecordDayFragment3.w);
                StepRecordDayFragment.this.r0();
            }
        }
    }

    public static StepRecordDayFragment H0() {
        return new StepRecordDayFragment();
    }

    public static /* synthetic */ String x0(int i, double d) {
        if (d < 2000.0d) {
            return bra.o("#", (int) d);
        }
        return Math.round(d / 1000.0d) + "k";
    }

    public final /* synthetic */ String I0(int i, double d) {
        long unit = (long) (d * this.p.getXAxisTimeUnit().getUnit());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(unit));
        if (i == 0) {
            return op9.d(unit, "dd HH");
        }
        String strValueOf = String.valueOf(calendar.get(11));
        return (i == this.p.getXAxis().getLabelCount() + (-1) && "0".equals(strValueOf)) ? "24" : strValueOf;
    }

    public final /* synthetic */ void L0() {
        this.D = (long) (this.p.getLowestVisibleValueX() * this.p.getXAxisTimeUnit().getUnit());
        this.E = (long) (this.p.getHighestVisibleValueX() * this.p.getXAxisTimeUnit().getUnit());
        f2b.o(M, "view job , startTime : " + this.D + ",endTime : " + this.E);
        this.p.highlightMaxData(false);
        r0();
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        this.n.o(0L, System.currentTimeMillis()).observe(this, this.v);
        this.n.n(this.D, this.E).observe(this, this.w);
        f2b.c(M, "currentDayStartTime : " + this.D + ",currentDayEndTime : " + this.E);
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        super.initView(view);
        this.o.b(this.i);
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public StepChartType n0() {
        return StepChartType.DAY;
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void o0() {
        this.p.setXAxisTimeUnit(TimeUnit.HOUR);
        this.p.setRadius(4.0f);
        this.p.setBarWidth(0.31496063f);
        this.p.setXAxisLabelCount(9);
        this.p.getXAxis().setGranularity(1.0f);
        this.p.setVisibleXRange(0.0f, 24.0f);
        this.p.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.odl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return this.a.I0(i, d);
            }
        });
        this.p.setYAxisMinimum(0.0f);
        this.p.setYAxisLabelCount(4);
        this.p.setYAxisMaximum(200000.0f);
        this.p.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.pdl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepRecordDayFragment.x0(i, d);
            }
        });
        this.p.setMarker(new StepChartMarkerView(this.p.getContext(), new a()));
        this.p.setExtraTopOffset(54.0f);
        this.p.setOnChartGestureListener(new b());
        this.p.enableLastBarNotDraw();
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void p0(List<TimeStampedData> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        f2b.c(M, "list : " + list.size());
        HealthTimeXBarChart healthTimeXBarChart = this.p;
        healthTimeXBarChart.setXStart(healthTimeXBarChart.getXAxisTimeUnit().timeStampToUnitDouble(list.get(0).getTimestamp()));
        this.p.setBarData(list);
        this.p.setXAxisMinimum(0.0f);
        this.p.setXAxisMaximum(list.size() - 1);
        this.p.setVisibleXRange(0.0f, 24.0f);
        HealthTimeXBarChart healthTimeXBarChart2 = this.p;
        healthTimeXBarChart2.moveViewToX(healthTimeXBarChart2.getXAxisMaximum());
        this.p.addViewportJob(new Runnable() { // from class: com.oplus.aiunit.vision.qdl
            @Override // java.lang.Runnable
            public final void run() {
                this.i.L0();
            }
        });
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void q0(List<SportDataStat> list) {
        String str = M;
        f2b.c(str, "step day stat data : " + list.toString());
        SportDataStat sportDataStat = list.get(0);
        f2b.c(str, "step day sportDataStat data : " + sportDataStat.toString());
        long totalSteps = (long) sportDataStat.getTotalSteps();
        long totalDistance = (long) sportDataStat.getTotalDistance();
        long totalCalories = sportDataStat.getTotalCalories();
        f2b.c(str, "total step : " + totalSteps + ", current day step goal : " + this.z);
        this.q.setText(String.valueOf(totalSteps));
        this.s.setText(new DecimalFormat("0").format(Math.floor(((double) totalCalories) / 1000.0d)));
        this.r.setText(yyk.s(totalDistance));
        if (this.D >= h55.r(System.currentTimeMillis())) {
            f2b.o(str, "current day step is 0");
            int i = this.z;
            if (i == 0) {
                f2b.o(str, "current day step is 0");
                f = 0.0f;
            } else {
                f = totalSteps < ((long) i) ? 100.0f * (totalSteps / i) : 100.0f;
                f2b.o(str, "current day step is percent = " + f);
            }
        } else {
            int currentDayStepsGoal = sportDataStat.getCurrentDayStepsGoal();
            if (currentDayStepsGoal < 2000) {
                f2b.o(str, "current day stepGoal < 2000");
                f = 0.0f;
            } else if (totalSteps < currentDayStepsGoal) {
                f = 100.0f * (totalSteps / currentDayStepsGoal);
            }
        }
        this.t.setText(new DecimalFormat("0").format(f));
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void u0(String str) throws NumberFormatException {
        super.u0(str);
        this.n.n(this.D, this.E).observe(this, this.w);
    }
}
