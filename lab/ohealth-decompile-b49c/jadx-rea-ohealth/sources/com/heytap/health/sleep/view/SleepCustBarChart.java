package com.heytap.health.sleep.view;

import android.content.Context;
import android.util.AttributeSet;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.heytap.health.core.widget.charts.SleepBarChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.SleepBarData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.util.List;

/* loaded from: classes11.dex */
public class SleepCustBarChart extends SleepBarChart {
    public final String i;
    public int j;
    public final long k;

    public SleepCustBarChart(Context context) {
        super(context);
        this.i = "SleepCustBarChart";
        this.j = -1;
        this.k = 10800000L;
    }

    public void animateReset() {
        ((CustomChartAnimator) this.mAnimator).resetChartYAxisToZeroState();
    }

    public void g(float f) {
        setYAxisValues(f <= 2.16E7f ? new float[]{0.0f, 2.0f, 4.0f, 6.0f} : f <= 3.24E7f ? new float[]{0.0f, 3.0f, 6.0f, 9.0f} : f <= 4.32E7f ? new float[]{0.0f, 4.0f, 8.0f, 12.0f} : new float[]{0.0f, 8.0f, 16.0f, 24.0f}, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h(long j, long j2, boolean z) {
        BarDataSet barDataSet;
        f2b.c("SleepCustBarChart", "getVisibleXMaxBarIndex startTime" + i55.a(j, "yyyy-MM-dd HH:mm:ss") + " endTime" + i55.a(j2, "yyyy-MM-dd HH:mm:ss"));
        if (j < j2 && ((BarData) getData()).getDataSets() != null && ((BarData) getData()).getDataSets().size() > 0) {
            if (!(((BarData) getData()).getDataSets().get(0) instanceof BarDataSet) || (barDataSet = (BarDataSet) ((BarData) getData()).getDataSets().get(0)) == null || barDataSet.getEntryCount() <= 0 || !(((BarEntry) barDataSet.getEntryForIndex(0)).getData() instanceof SleepBarData)) {
                return;
            }
            long showMaxY = 0;
            int i = 0;
            long maxY = 0;
            for (int i2 = 0; i2 < barDataSet.getEntryCount(); i2++) {
                SleepBarData sleepBarData = (SleepBarData) ((BarEntry) barDataSet.getEntryForIndex(i2)).getData();
                if (sleepBarData.getTimestamp() >= j && sleepBarData.getTimestamp() <= j2) {
                    if (sleepBarData.getShowMaxY() >= showMaxY) {
                        showMaxY = sleepBarData.getShowMaxY();
                        i = i2;
                    }
                    if (sleepBarData.getMaxY() >= maxY) {
                        maxY = sleepBarData.getMaxY();
                    }
                }
            }
            if (z) {
                setSelected(i);
            }
            g(maxY);
        }
    }

    @Override // com.heytap.health.core.widget.charts.SleepBarChart
    public void setChartData(List<SleepBarData> list) {
        this.mAnimator.setPhaseY(0.0f);
        super.setChartData(list);
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void setSelected(int i) {
        this.j = i;
        super.setSelected(i);
    }

    public SleepCustBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = "SleepCustBarChart";
        this.j = -1;
        this.k = 10800000L;
    }

    public SleepCustBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = "SleepCustBarChart";
        this.j = -1;
        this.k = 10800000L;
    }
}
