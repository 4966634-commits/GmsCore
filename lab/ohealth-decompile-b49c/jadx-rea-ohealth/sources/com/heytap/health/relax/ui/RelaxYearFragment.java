package com.heytap.health.relax.ui;

import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.lifecycle.Observer;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.relax.bean.RelaxBarData;
import com.heytap.health.relax.bean.RelaxBean;
import com.heytap.health.relax.util.ChartType;
import com.heytap.health.relax.util.RelaxChartTouchListener;
import com.heytap.health.relax.view.RelaxBarChart;
import com.oplus.aiunit.vision.gtg;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pug;
import com.oplus.aiunit.vision.rtg;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes11.dex */
public class RelaxYearFragment extends RelaxBaseFragment {
    public final Observer<Boolean> G = new Observer() { // from class: com.oplus.aiunit.vision.rug
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.B0((Boolean) obj);
        }
    };

    public class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(@NonNull ChartScrollState chartScrollState) {
            RelaxYearFragment relaxYearFragment = RelaxYearFragment.this;
            if (!relaxYearFragment.D && chartScrollState == ChartScrollState.IDLE) {
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(RelaxYearFragment.this.r.get(Math.round((float) (relaxYearFragment.s.getLowestVisibleValueX() + RelaxYearFragment.this.s.getBarWidth()))).getTimestamp()), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), ZoneId.systemDefault()).plusYears(1L).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                rtg.c("RelaxBaseFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)));
                RelaxYearFragment relaxYearFragment2 = RelaxYearFragment.this;
                if (relaxYearFragment2.B == epochMilli && relaxYearFragment2.C == epochMilli2) {
                    return;
                }
                relaxYearFragment2.B = epochMilli;
                relaxYearFragment2.C = epochMilli2;
                float fM = relaxYearFragment2.s.m(epochMilli, epochMilli2);
                RelaxBarChart relaxBarChart = RelaxYearFragment.this.s;
                relaxBarChart.l(relaxBarChart.h(fM), true);
                RelaxYearFragment relaxYearFragment3 = RelaxYearFragment.this;
                relaxYearFragment3.o.C(relaxYearFragment3.q, 6, epochMilli, epochMilli2);
            }
        }
    }

    public class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            RelaxBarData relaxBarData = (RelaxBarData) entry.getData();
            if (relaxBarData == null) {
                return null;
            }
            return gtg.b(relaxBarData.getTotalDuration()).toString();
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            RelaxBarData relaxBarData = (RelaxBarData) entry.getData();
            if (relaxBarData == null) {
                return null;
            }
            return op9.d(relaxBarData.getTimestamp(), "yyyyMM");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String A0(int i, double d) {
        int i2 = (int) d;
        if (i2 < 0 || this.r.size() <= i2) {
            return "";
        }
        long timestamp = this.r.get(i2).getTimestamp();
        return i == 0 ? op9.d(timestamp, "MMM") : String.valueOf(LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().getMonthValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(Boolean bool) {
        if (bool.booleanValue()) {
            rtg.a("RelaxBaseFragment", "set data success");
            long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.A), ZoneId.systemDefault()).plusMonths(1L).toLocalDate().withDayOfMonth(1).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
            this.A = epochMilli;
            float fM = this.s.m(this.y, epochMilli);
            RelaxBarChart relaxBarChart = this.s;
            relaxBarChart.l(relaxBarChart.h(fM), true);
            r0(this.s.getXAxisTimeUnit().timeStampToUnitDouble(this.A));
        }
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        this.s.getUpdateChartLiveData().observe(this, this.G);
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public long m0() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(this.A), ZoneId.systemDefault()).toLocalDate().minusMonths(11L).with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public void n0() {
        this.s.setStyle(RelaxBarChart.Style.YEAR);
        this.s.setBarWidth(0.36630037f);
        this.s.setRadius(5.0f);
        this.s.setXAxisLabelCount(12);
        this.s.setYAxisValueFormatter(new pug());
        this.s.setShowYAxisStartLine(true);
        this.s.setShowYAxisEndLine(true);
        this.s.getXAxis().setGranularity(1.0f);
        this.s.setExtraTopOffset(54.0f);
        this.s.setBarGradientColor(null);
        this.s.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.qug
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return this.a.A0(i, d);
            }
        });
        RelaxBarChart relaxBarChart = this.s;
        RelaxBarChart relaxBarChart2 = this.s;
        relaxBarChart.setOnTouchListener((ChartTouchListener) new RelaxChartTouchListener(this, relaxBarChart2, relaxBarChart2.getViewPortHandler().getMatrixTouch(), 3.0f, 2));
        this.s.setOnChartGestureListener(new a());
        this.s.setMarker(new CommonMarkerView(requireActivity(), new b()));
        this.s.setHighlightPerTapEnabled(true);
        this.s.setHighlightPerDragEnabled(false);
        this.s.setVisibility(4);
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public void s0() {
        this.o.D(this.p, 6, this.z, this.A, this.y, y0());
        this.o.C(this.q, 7, this.y, this.A);
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public void u0(RelaxBean relaxBean) {
        this.D = true;
        if (!relaxBean.isShowEmptyChart()) {
            this.D = false;
        }
        this.r.clear();
        this.r.addAll(relaxBean.getDataList());
        this.s.setTimeXAxisMinimum(AudioStats.AUDIO_AMPLITUDE_NONE);
        this.s.setTimeXAxisMaximum(relaxBean.getDataList().size() - 1);
        this.s.setVisibleXRange(11.0f, 11.0f);
        this.s.setRelaxBarData(relaxBean.getDataList());
    }

    public ChartType y0() {
        return ChartType.YEAR;
    }
}
