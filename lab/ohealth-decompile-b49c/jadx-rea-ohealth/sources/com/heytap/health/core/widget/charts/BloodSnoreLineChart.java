package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.renderer.BloodOxLineChartRenderer;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.bwa;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class BloodSnoreLineChart extends BloodOxLineChart {
    private List<Entry> fragmentValues;
    private List<Entry> manualValues;
    private List<Entry> values;

    public BloodSnoreLineChart(Context context) {
        super(context);
        this.values = new ArrayList();
        this.fragmentValues = new ArrayList();
        this.manualValues = new ArrayList();
    }

    private void initDataSet(LineDataSet lineDataSet, LineDataSet.Mode mode) {
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        lineDataSet.setDrawIcons(false);
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawHighlightIndicators(false);
        lineDataSet.setDrawCircleHole(false);
        float f = this.circleRadius;
        if (f > 0.0f) {
            lineDataSet.setCircleRadius(f);
        }
        lineDataSet.setCircleColor(this.lineColor);
        lineDataSet.setLineWidth(this.lineWidth);
        lineDataSet.setMode(mode);
        lineDataSet.setColor(this.lineColor);
        if (this.fillDrawable == null) {
            lineDataSet.setDrawFilled(false);
            return;
        }
        lineDataSet.setDrawFilled(true);
        lineDataSet.setFillFormatter(this);
        lineDataSet.setFillDrawable(this.fillDrawable);
    }

    private void setConvertData(List<? extends TimeStampedData> list, List<? extends TimeStampedData> list2, List<? extends TimeStampedData> list3) {
        if (bwa.a(list)) {
            return;
        }
        this.values.clear();
        float y = 100.0f;
        for (TimeStampedData timeStampedData : list) {
            this.values.add(new Entry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart) + this.xMinuteOffset), timeStampedData.getY(), timeStampedData));
            if (timeStampedData.getY() < y) {
                y = timeStampedData.getY();
            }
        }
        getAxisRight().setLabelCount(4, true);
        setYAxisLabel(y, false);
        this.fragmentValues.clear();
        if (list2 != null) {
            for (TimeStampedData timeStampedData2 : list2) {
                this.fragmentValues.add(new Entry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData2.getTimestamp()) - this.xStart) + this.xMinuteOffset), timeStampedData2.getY(), timeStampedData2));
            }
        }
        this.manualValues.clear();
        if (list3 != null) {
            for (TimeStampedData timeStampedData3 : list3) {
                this.manualValues.add(new Entry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData3.getTimestamp()) - this.xStart) + this.xMinuteOffset), timeStampedData3.getY(), timeStampedData3));
            }
        }
    }

    public void setBarWidth(float f) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxLineChartRenderer) {
            ((BloodOxLineChartRenderer) dataRenderer).setBarWidth(f);
        }
    }

    public void setData(List<? extends TimeStampedData> list, List<? extends TimeStampedData> list2) {
        if (list == null || list.isEmpty()) {
            clear();
        } else {
            new ArrayList();
            setData(list, list2, null);
        }
    }

    public void setEntryList(List<Entry> list, List<Entry> list2, List<Entry> list3) {
        ArrayList arrayList = new ArrayList();
        if (!bwa.a(list)) {
            LineDataSet lineDataSet = new LineDataSet(list, "Health line chart data set");
            initDataSet(lineDataSet, LineDataSet.Mode.HORIZONTAL_BEZIER);
            lineDataSet.setDrawCircles(list.size() == 1);
            arrayList.add(lineDataSet);
        }
        if (!bwa.a(list2)) {
            LineDataSet lineDataSet2 = new LineDataSet(list2, "Health line chart data set");
            initDataSet(lineDataSet2, LineDataSet.Mode.LINEAR);
            lineDataSet2.setDrawCircles(list.size() == 1);
            lineDataSet2.setFillColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_snore_frg_bg));
            arrayList.add(lineDataSet2);
        }
        if (!bwa.a(list3)) {
            LineDataSet lineDataSet3 = new LineDataSet(list3, "Health line chart data set");
            initDataSet(lineDataSet3, LineDataSet.Mode.CUBIC_BEZIER);
            lineDataSet3.setDrawCircles(false);
            lineDataSet3.setColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_speed_start));
            arrayList.add(lineDataSet3);
        }
        setData((BloodSnoreLineChart) new LineData(arrayList));
    }

    public BloodSnoreLineChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.values = new ArrayList();
        this.fragmentValues = new ArrayList();
        this.manualValues = new ArrayList();
    }

    public void setData(List<? extends TimeStampedData> list, List<? extends TimeStampedData> list2, List<? extends TimeStampedData> list3) {
        setConvertData(list, list2, list3);
        setEntryList(this.values, this.fragmentValues, this.manualValues);
    }

    public BloodSnoreLineChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.values = new ArrayList();
        this.fragmentValues = new ArrayList();
        this.manualValues = new ArrayList();
    }
}
