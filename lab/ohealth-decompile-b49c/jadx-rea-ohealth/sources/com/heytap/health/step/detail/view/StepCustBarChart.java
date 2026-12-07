package com.heytap.health.step.detail.view;

import android.content.Context;
import android.util.AttributeSet;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;

/* loaded from: classes11.dex */
public class StepCustBarChart extends HealthTimeXBarChart {
    public final String i;

    public StepCustBarChart(Context context) {
        super(context);
        this.i = "StepCustBarChart";
    }

    public StepCustBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = "StepCustBarChart";
    }

    public StepCustBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = "StepCustBarChart";
    }
}
