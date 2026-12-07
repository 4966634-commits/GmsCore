package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.util.AttributeSet;
import androidx.camera.video.AudioStats;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class HealthTimeXLineChart extends HealthLineChart {
    private final String TAG;
    protected double xStart;

    public HealthTimeXLineChart(Context context) {
        this(context, null);
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void config() {
        super.config();
        XAxis xAxis = getXAxis();
        xAxis.setAvoidFirstLastClipping(false);
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HealthTimeXLineChart.1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                int i = 0;
                while (true) {
                    float[] fArr = axisBase.mEntries;
                    if (i >= fArr.length) {
                        i = -1;
                        break;
                    }
                    if (f == fArr[i]) {
                        break;
                    }
                    i++;
                }
                HealthTimeXLineChart healthTimeXLineChart = HealthTimeXLineChart.this;
                AxisValueFormatter axisValueFormatter = healthTimeXLineChart.xAxisValueFormatter;
                return axisValueFormatter != null ? axisValueFormatter.getAxisLabel(i, f + healthTimeXLineChart.xStart) : super.getAxisLabel((float) (f + healthTimeXLineChart.xStart), axisBase);
            }
        });
    }

    public float getBottomOffset() {
        float yOffset = r0.mLabelRotatedHeight + this.mXAxis.getYOffset();
        float minOffset = getMinOffset();
        f2b.o("HealthTimeXLineChart", yOffset + "/" + minOffset);
        return Math.max(yOffset, minOffset);
    }

    public float getDataX(double d) {
        return (float) (d - this.xStart);
    }

    public double getHighestVisibleValueX() {
        return getHighestVisibleX() + this.xStart;
    }

    public double getLowestVisibleValueX() {
        return getLowestVisibleX() + this.xStart;
    }

    public double getXAxisOffset() {
        return this.xStart;
    }

    public double getxStart() {
        return this.xStart;
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart, com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
    }

    public void moveToDataX(double d) {
        super.moveViewToX((float) (d - this.xStart));
    }

    public void moveToDataXAnimated(double d, float f, YAxis.AxisDependency axisDependency, long j) {
        super.moveViewToAnimated((float) (d - this.xStart), f, axisDependency, j);
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void setData(List<? extends TimeStampedData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (TimeStampedData timeStampedData : list) {
            arrayList.add(new Entry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart), timeStampedData.getY(), timeStampedData));
        }
        setEntryList(arrayList);
    }

    public void setTimeXAxisMaximum(double d) {
        getXAxis().setAxisMaximum((float) (d - this.xStart));
        postInvalidate();
    }

    public void setTimeXAxisMinimum(double d) {
        this.xStart = d - AudioStats.AUDIO_AMPLITUDE_NONE;
        getXAxis().setAxisMinimum(0.0f);
        postInvalidate();
    }

    public void setxStart(double d) {
        this.xStart = d;
    }

    public HealthTimeXLineChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void moveToDataX(double d, float f, YAxis.AxisDependency axisDependency) {
        super.moveViewTo((float) (d - this.xStart), f, axisDependency);
    }

    public HealthTimeXLineChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "HealthTimeXLineChart";
        this.xStart = AudioStats.AUDIO_AMPLITUDE_NONE;
        config();
    }
}
