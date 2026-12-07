package com.heytap.health.core.widget.charts.attr;

import com.heytap.health.core.widget.charts.HealthBarChart;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/core/widget/charts/attr/HomeCardBarChartAttr;", "", "<init>", "()V", "applyCommonAttr", "", "barChart", "Lcom/heytap/health/core/widget/charts/HealthBarChart;", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HomeCardBarChartAttr {
    public final void applyCommonAttr(@Nullable HealthBarChart barChart) {
        if (barChart != null) {
            barChart.setBarWidth(0.5f);
            barChart.setXAxisMinimum(0.0f);
            barChart.setXAxisMaximum(24.0f);
            barChart.getXAxis().setGranularity(1.0f);
            barChart.getXAxis().setEnabled(false);
            barChart.getAxisRight().setEnabled(false);
            barChart.getAxisLeft().setEnabled(false);
            barChart.setDrawAllBarShadow(true);
            barChart.setYAxisMinimum(0.0f);
        }
    }
}
