package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.util.AttributeSet;
import androidx.camera.video.AudioStats;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class HealthTimeXBarChart extends HealthBarChart {
    public ViewPortHandler mVHandler;
    protected double xStart;

    public HealthTimeXBarChart(Context context) {
        this(context, null, 0);
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        getXAxis().setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HealthTimeXBarChart.1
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
                HealthTimeXBarChart healthTimeXBarChart = HealthTimeXBarChart.this;
                AxisValueFormatter axisValueFormatter = healthTimeXBarChart.xAxisValueFormatter;
                return axisValueFormatter != null ? axisValueFormatter.getAxisLabel(i, f + healthTimeXBarChart.xStart) : super.getAxisLabel((float) (f + healthTimeXBarChart.xStart), axisBase);
            }
        });
        customOffsetsEnabled(true, false, true, false);
        setOffsets(24.0f, 0.0f, 35.0f, 0.0f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
    }

    public float date2XAxisOffset(LocalDateTime localDateTime) {
        return (((int) (this.xAxisTimeUnit.timeStampToUnitDouble(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) - this.xStart)) - (getBarWidth() / 2.0f)) - this.extraXAxisSpace;
    }

    public float getDataX(double d) {
        return (float) (d - this.xStart);
    }

    public List<HealthSingleBarEntry> getEntryList(List<TimeStampedData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TimeStampedData timeStampedData = list.get(i);
            if (this.xAxisTimeUnit == TimeUnit.ORIGINAL) {
                arrayList.add(new HealthSingleBarEntry((float) (i - this.xStart), timeStampedData.getY(), timeStampedData, timeStampedData.getColor(), timeStampedData.getGradientColor()));
            } else {
                arrayList.add(new HealthSingleBarEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart), timeStampedData.getY(), timeStampedData, timeStampedData.getColor(), timeStampedData.getGradientColor()));
            }
        }
        return arrayList;
    }

    public double getHighestVisibleValueX() {
        return getHighestVisibleX() + this.xStart;
    }

    public LocalDateTime getLowestVisiableDate() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((((int) getLowestVisibleValueX()) + 1) * getXAxisTimeUnit().getUnit())), ZoneId.systemDefault());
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

    public void ifOnlyOnePillar(Boolean bool) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).ifOnlyOnePillar(bool.booleanValue());
        }
    }

    public void moveToDataX(double d) {
        super.moveViewToX((float) (d - this.xStart));
    }

    public void moveToDataXAnimated(double d, float f, YAxis.AxisDependency axisDependency, long j) {
        super.moveViewToAnimated((float) (d - this.xStart), f, axisDependency, j);
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void setBarData(List<TimeStampedData> list) {
        setEntryList(getEntryList(list));
    }

    public void setTimeXAxisMaximum(double d) {
        getXAxis().setAxisMaximum(((float) (d - this.xStart)) + (getBarWidth() / 2.0f) + this.extraXAxisSpace);
        postInvalidate();
    }

    public void setTimeXAxisMinimum(double d) {
        this.xStart = d - AudioStats.AUDIO_AMPLITUDE_NONE;
        getXAxis().setAxisMinimum((0.0f - (getBarWidth() / 2.0f)) - this.extraXAxisSpace);
        postInvalidate();
    }

    public void setXStart(double d) {
        this.xStart = d;
    }

    public HealthTimeXBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void moveToDataX(double d, float f, YAxis.AxisDependency axisDependency) {
        super.moveViewTo((float) (d - this.xStart), f, axisDependency);
    }

    public HealthTimeXBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.xStart = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mVHandler = this.mViewPortHandler;
    }
}
