package com.heytap.health.relax.ui;

import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.base.R$string;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeUnit;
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

/* loaded from: classes11.dex */
public class RelaxWeekFragment extends RelaxBaseFragment {
    public final Observer<Boolean> G = new Observer() { // from class: com.oplus.aiunit.vision.nug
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
            RelaxWeekFragment relaxWeekFragment = RelaxWeekFragment.this;
            if (!relaxWeekFragment.D && chartScrollState == ChartScrollState.IDLE) {
                long lowestVisibleValueX = (long) ((relaxWeekFragment.s.getLowestVisibleValueX() + RelaxWeekFragment.this.s.getBarWidth()) * RelaxWeekFragment.this.s.getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (RelaxWeekFragment.this.s.getHighestVisibleValueX() * RelaxWeekFragment.this.s.getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                rtg.c("RelaxBaseFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)));
                RelaxWeekFragment relaxWeekFragment2 = RelaxWeekFragment.this;
                if (relaxWeekFragment2.B == epochMilli && relaxWeekFragment2.C == epochMilli2) {
                    return;
                }
                relaxWeekFragment2.B = epochMilli;
                relaxWeekFragment2.C = epochMilli2;
                float fM = relaxWeekFragment2.s.m(epochMilli, epochMilli2);
                RelaxBarChart relaxBarChart = RelaxWeekFragment.this.s;
                relaxBarChart.l(relaxBarChart.h(fM), true);
                RelaxWeekFragment relaxWeekFragment3 = RelaxWeekFragment.this;
                relaxWeekFragment3.o.C(relaxWeekFragment3.q, 5, epochMilli, epochMilli2);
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
            return op9.d(relaxBarData.getTimestamp(), "yyyyMMMd");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String A0(int i, double d) {
        long unit = (long) (d * this.s.getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? getString(R$string.lib_base_chart_today) : op9.a(requireActivity(), unit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(Boolean bool) {
        if (bool.booleanValue()) {
            rtg.a("RelaxBaseFragment", "set data success");
            float fM = this.s.m(this.y, this.A);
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
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(this.A), ZoneId.systemDefault()).toLocalDate().minusDays(6L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public void n0() {
        this.s.setStyle(RelaxBarChart.Style.WEEK);
        this.s.setXAxisTimeUnit(TimeUnit.DAY);
        this.s.setBarWidth(0.2f);
        this.s.setRadius(5.0f);
        this.s.setXAxisLabelCount(7);
        this.s.setYAxisValueFormatter(new pug());
        this.s.setShowYAxisStartLine(true);
        this.s.setShowYAxisEndLine(true);
        this.s.getXAxis().setGranularity(1.0f);
        this.s.setExtraTopOffset(54.0f);
        this.s.setHighlightFullBarEnabled(true);
        this.s.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.oug
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return this.a.A0(i, d);
            }
        });
        RelaxBarChart relaxBarChart = this.s;
        RelaxBarChart relaxBarChart2 = this.s;
        relaxBarChart.setOnTouchListener((ChartTouchListener) new RelaxChartTouchListener(this, relaxBarChart2, relaxBarChart2.getViewPortHandler().getMatrixTouch(), 3.0f, 0));
        this.s.setOnChartGestureListener(new a());
        this.s.setMarker(new CommonMarkerView(requireActivity(), new b()));
        this.s.setHighlightPerTapEnabled(true);
        this.s.setHighlightPerDragEnabled(false);
        this.s.setVisibility(4);
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public void s0() {
        this.o.D(this.p, 4, this.z, this.A, this.y, y0());
        this.o.C(this.q, 5, this.y, this.A);
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public void u0(RelaxBean relaxBean) {
        this.D = true;
        if (!relaxBean.isShowEmptyChart()) {
            this.D = false;
        }
        this.r.clear();
        this.r.addAll(relaxBean.getDataList());
        RelaxBarChart relaxBarChart = this.s;
        relaxBarChart.setTimeXAxisMinimum(relaxBarChart.getXAxisTimeUnit().timeStampToUnitDouble(relaxBean.getChartStartTime()));
        RelaxBarChart relaxBarChart2 = this.s;
        relaxBarChart2.setTimeXAxisMaximum(relaxBarChart2.getXAxisTimeUnit().timeStampToUnitDouble(this.A));
        RelaxBarChart relaxBarChart3 = this.s;
        relaxBarChart3.moveToDataX(relaxBarChart3.getXAxisTimeUnit().timeStampToUnitDouble(this.A));
        this.s.setVisibleXRange(6.0f, 6.0f);
        this.s.setRelaxBarData(relaxBean.getDataList());
    }

    public ChartType y0() {
        return ChartType.WEEK;
    }
}
