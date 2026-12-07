package com.heytap.health.core.widget.charts.job;

import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.utils.ObjectPool;

/* loaded from: classes10.dex */
public abstract class VerticalPortJob extends ObjectPool.Poolable implements Runnable {
    protected final String TAG = "VerticalPortJob";
    protected Chart mChart;
    protected float[] targetYAxisValues;

    public VerticalPortJob(Chart chart, float[] fArr) {
        this.mChart = chart;
        this.targetYAxisValues = fArr;
    }
}
