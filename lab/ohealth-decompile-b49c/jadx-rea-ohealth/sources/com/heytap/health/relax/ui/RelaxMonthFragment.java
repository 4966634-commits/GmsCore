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
import java.util.Date;

/* loaded from: classes11.dex */
public class RelaxMonthFragment extends RelaxBaseFragment {
    public final String G = "RelaxMonthFragment";
    public final Observer<Boolean> H = new Observer() { // from class: com.oplus.aiunit.vision.ttg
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
            RelaxMonthFragment relaxMonthFragment = RelaxMonthFragment.this;
            if (!relaxMonthFragment.D && chartScrollState == ChartScrollState.IDLE) {
                long lowestVisibleValueX = (long) ((relaxMonthFragment.s.getLowestVisibleValueX() + RelaxMonthFragment.this.s.getBarWidth()) * RelaxMonthFragment.this.s.getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (RelaxMonthFragment.this.s.getHighestVisibleValueX() * RelaxMonthFragment.this.s.getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                rtg.c("RelaxMonthFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)));
                RelaxMonthFragment relaxMonthFragment2 = RelaxMonthFragment.this;
                if (relaxMonthFragment2.B == epochMilli && relaxMonthFragment2.C == epochMilli2) {
                    return;
                }
                relaxMonthFragment2.B = epochMilli;
                relaxMonthFragment2.C = epochMilli2;
                float fM = relaxMonthFragment2.s.m(epochMilli, epochMilli2);
                RelaxBarChart relaxBarChart = RelaxMonthFragment.this.s;
                relaxBarChart.l(relaxBarChart.h(fM), true);
                RelaxMonthFragment relaxMonthFragment3 = RelaxMonthFragment.this;
                relaxMonthFragment3.o.C(relaxMonthFragment3.q, 6, epochMilli, epochMilli2);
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

    public final /* synthetic */ String A0(int i, double d) {
        long unit = (long) (d * this.s.getXAxisTimeUnit().getUnit());
        return i == 0 ? op9.d(unit, "MMMd") : op9.b(unit, System.currentTimeMillis()) ? getString(R$string.lib_base_chart_today) : DateFormat.format("d", new Date(unit)).toString();
    }

    public final /* synthetic */ void B0(Boolean bool) {
        if (bool.booleanValue()) {
            rtg.a("RelaxMonthFragment", "set data success");
            float fM = this.s.m(this.y, this.A);
            RelaxBarChart relaxBarChart = this.s;
            relaxBarChart.l(relaxBarChart.h(fM), true);
            r0(this.s.getXAxisTimeUnit().timeStampToUnitDouble(this.A));
        }
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        this.s.getUpdateChartLiveData().observe(this, this.H);
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public long m0() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(this.A), ZoneId.systemDefault()).toLocalDate().minusDays(30L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public void n0() {
        this.s.setStyle(RelaxBarChart.Style.MONTH);
        this.s.setXAxisTimeUnit(TimeUnit.DAY);
        this.s.setBarWidth(0.4f);
        this.s.setRadius(4.0f);
        this.s.getXAxis().setLabelCount(11, true);
        this.s.setYAxisValueFormatter(new pug());
        this.s.setShowYAxisStartLine(true);
        this.s.setShowYAxisEndLine(true);
        this.s.getXAxis().setGranularity(1.0f);
        this.s.setExtraTopOffset(54.0f);
        this.s.enableFormatXLabelFromLowX();
        this.s.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.utg
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return this.a.A0(i, d);
            }
        });
        RelaxBarChart relaxBarChart = this.s;
        RelaxBarChart relaxBarChart2 = this.s;
        relaxBarChart.setOnTouchListener((ChartTouchListener) new RelaxChartTouchListener(this, relaxBarChart2, relaxBarChart2.getViewPortHandler().getMatrixTouch(), 3.0f, 1));
        this.s.setOnChartGestureListener(new a());
        this.s.setMarker(new CommonMarkerView(requireActivity(), new b()));
        this.s.setHighlightPerTapEnabled(true);
        this.s.setHighlightPerDragEnabled(false);
        this.s.setVisibility(4);
    }

    @Override // com.heytap.health.relax.ui.RelaxBaseFragment
    public void s0() {
        this.o.D(this.p, 4, this.z, this.A, this.y, y0());
        this.o.C(this.q, 6, this.y, this.A);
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
        this.s.setVisibleXRange(30.0f, 30.0f);
        this.s.setRelaxBarData(relaxBean.getDataList());
    }

    public ChartType y0() {
        return ChartType.MONTH;
    }
}
