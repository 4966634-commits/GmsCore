package com.heytap.sports.ui.statistics.ui;

import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.lifecycle.MutableLiveData;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.sports.R$string;
import com.heytap.sports.ui.statistics.bean.StepChartType;
import com.heytap.sports.ui.statistics.ui.StepRecordYearFragment;
import com.heytap.sports.ui.statistics.utils.StepChartMarkerView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.yyk;
import java.text.DecimalFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class StepRecordYearFragment extends StepRecordBaseFragment {
    public static final String F = "StepRecordYearFragment";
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
            return ((int) ((TimeStampedData) entry.getData()).getY()) + " " + StepRecordYearFragment.this.getString(R$string.sports_step_chart_marker_content);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            if (entry.getData() instanceof TimeStampedData) {
                return op9.d(LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) entry.getData()).getTimestamp()), ZoneId.systemDefault()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), "yyyMMM");
            }
            return null;
        }
    }

    public class b extends SimpleChartGestureListener {
        public final /* synthetic */ List a;

        public b(List list) {
            this.a = list;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(@NonNull ChartScrollState chartScrollState) {
            if (chartScrollState == ChartScrollState.IDLE) {
                int lowestVisibleX = (int) (StepRecordYearFragment.this.p.getLowestVisibleX() + 1.0f);
                int highestVisibleX = (int) StepRecordYearFragment.this.p.getHighestVisibleX();
                if (lowestVisibleX < this.a.size()) {
                    StepRecordYearFragment.this.D = ((TimeStampedData) this.a.get(lowestVisibleX)).getTimestamp();
                }
                if (highestVisibleX < this.a.size()) {
                    StepRecordYearFragment.this.E = ((TimeStampedData) this.a.get(highestVisibleX)).getTimestamp();
                }
                StepRecordYearFragment.this.p.highlightMaxData();
                StepRecordYearFragment.this.r0();
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(StepRecordYearFragment.this.D), ZoneId.systemDefault()).toLocalDate().withDayOfMonth(1).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() + 1;
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(StepRecordYearFragment.this.E), ZoneId.systemDefault()).plusMonths(1L).withDayOfMonth(1).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
                f2b.c(StepRecordYearFragment.F, "yearTime : " + i55.a(epochMilli, "yyyy-MM-dd-HH-mm") + ",currentYearEndTime : " + i55.a(epochMilli2, "yyyy-MM-dd-HH-mm"));
                MutableLiveData<List<SportDataStat>> mutableLiveDataN = StepRecordYearFragment.this.n.n(epochMilli, epochMilli2);
                StepRecordYearFragment stepRecordYearFragment = StepRecordYearFragment.this;
                mutableLiveDataN.observe(stepRecordYearFragment, stepRecordYearFragment.w);
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ List i;

        public c(List list) {
            this.i = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            int lowestVisibleX = (int) StepRecordYearFragment.this.p.getLowestVisibleX();
            int highestVisibleX = (int) StepRecordYearFragment.this.p.getHighestVisibleX();
            if (lowestVisibleX < this.i.size()) {
                StepRecordYearFragment.this.D = ((TimeStampedData) this.i.get(lowestVisibleX)).getTimestamp();
            }
            if (highestVisibleX < this.i.size()) {
                StepRecordYearFragment.this.E = ((TimeStampedData) this.i.get(highestVisibleX)).getTimestamp();
            }
            StepRecordYearFragment.this.p.highlightMaxData();
            StepRecordYearFragment.this.r0();
        }
    }

    public StepRecordYearFragment() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        this.D = LocalDateTime.ofEpochSecond(jCurrentTimeMillis, 0, zoneOffset).toLocalDate().minusMonths(11L).withDayOfMonth(1).atStartOfDay().toInstant(zoneOffset).toEpochMilli() + 1;
        this.E = System.currentTimeMillis();
    }

    private List<HealthSingleBarEntry> G0(List<TimeStampedData> list) {
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < list.size(); i++) {
            TimeStampedData timeStampedData = list.get(i);
            linkedList.add(new HealthSingleBarEntry(i, timeStampedData.getY(), timeStampedData, timeStampedData.getColor(), timeStampedData.getGradientColor()));
        }
        return linkedList;
    }

    public static StepRecordYearFragment H0() {
        return new StepRecordYearFragment();
    }

    public static /* synthetic */ String x0(List list, int i, double d) {
        int i2;
        String str = F;
        f2b.o(str, "visibleIndex :" + i + ", value : " + d);
        if (d % 1.0d != AudioStats.AUDIO_AMPLITUDE_NONE || (i2 = (int) d) < 0 || i2 >= list.size()) {
            return "";
        }
        long timestamp = ((TimeStampedData) list.get(i2)).getTimestamp();
        f2b.o(str, "time : " + timestamp);
        return i == 0 ? op9.d(timestamp, "MMM") : String.valueOf(LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).getMonthValue());
    }

    public static /* synthetic */ String y0(int i, double d) {
        return Math.round(d / 1000.0d) + "k";
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        this.n.p(6, 0L, System.currentTimeMillis()).observe(this, this.v);
        this.n.n(this.D, this.E).observe(this, this.w);
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public StepChartType n0() {
        return StepChartType.YEAR;
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void o0() {
        this.p.setYAxisMinimum(0.0f);
        this.p.setYAxisLabelCount(4);
        this.p.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.vdl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepRecordYearFragment.y0(i, d);
            }
        });
        this.p.setXAxisLabelCount(12);
        this.p.getXAxis().setGranularity(1.0f);
        this.p.setVisibleXRange(0.0f, 11.0f);
        this.p.setMarker(new StepChartMarkerView(this.p.getContext(), new a()));
        this.p.setExtraTopOffset(54.0f);
        this.p.setBarWidth(0.36630037f);
        this.p.setRadius(10.0f);
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void p0(List<TimeStampedData> list) {
        if (list.isEmpty()) {
            f2b.o(F, "year step data list is empty");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            ZoneOffset zoneOffset = ZoneOffset.UTC;
            list.add(new TimeStampedData(LocalDateTime.ofEpochSecond(jCurrentTimeMillis, 0, zoneOffset).toLocalDate().minusMonths(11L).withDayOfMonth(1).atStartOfDay().toInstant(zoneOffset).toEpochMilli() + 1, 0.0f));
        }
        final List<TimeStampedData> listR = this.n.r(list);
        List<HealthSingleBarEntry> listG0 = G0(listR);
        this.p.setEntryList(listG0);
        this.p.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.wdl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepRecordYearFragment.x0(listR, i, d);
            }
        });
        this.p.setXAxisLabelCount(12);
        this.p.setXAxisMinimum(0.0f);
        this.p.setXAxisMaximum(listR.size() - 1);
        this.p.setVisibleXRange(11.0f, 11.0f);
        this.p.setOnChartGestureListener(new b(listR));
        this.p.moveToIndex(listG0.size() - 1);
        t0(listR);
        this.p.addViewportJob(new c(listR));
    }

    @Override // com.heytap.sports.ui.statistics.ui.StepRecordBaseFragment
    public void q0(List<SportDataStat> list) {
        f2b.o(F, "observe year step stat data");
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
