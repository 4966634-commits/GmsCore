package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import androidx.core.internal.view.SupportMenu;
import com.heytap.health.core.widget.charts.BloodSnoreLineChart;
import com.heytap.health.core.widget.charts.SnoreDbLineChart;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.OnLowestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes11.dex */
public class t0j {
    public t0j(Context context) {
    }

    public static /* synthetic */ void a(BloodSnoreLineChart bloodSnoreLineChart, float f) {
        if (bloodSnoreLineChart.getData() != 0) {
            bloodSnoreLineChart.setYAxisLabel(f);
        }
        bloodSnoreLineChart.notifyDataSetChanged();
        bloodSnoreLineChart.invalidate();
    }

    public static /* synthetic */ String b(int i, double d) {
        return String.format(Locale.getDefault(), "%.0f", Double.valueOf(d)) + "%";
    }

    public void f(final SnoreDbLineChart snoreDbLineChart) {
        snoreDbLineChart.setNoDataText("");
        snoreDbLineChart.setXAxisTimeUnit(TimeUnit.MINUTE);
        snoreDbLineChart.setXCutInterval(120.0f);
        snoreDbLineChart.getXAxis().setYOffset(0.0f);
        snoreDbLineChart.setTouchEnabled(false);
        snoreDbLineChart.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(snoreDbLineChart.getContext(), 3.33f), UIUtil.dip(snoreDbLineChart.getContext(), 3.33f)}, 0.0f));
        snoreDbLineChart.customOffsetsEnabled(true, true, true, false);
        snoreDbLineChart.setOffsets(0.0f, 6.0f, 35.0f, 0.0f);
        snoreDbLineChart.setSelected(false);
        snoreDbLineChart.setHighlightPerTapEnabled(true);
        snoreDbLineChart.setForceGranularity(true);
        snoreDbLineChart.getXAxis().setGranularity(120.0f);
        snoreDbLineChart.setYAxisMinimum(50.0f);
        snoreDbLineChart.setYAxisMaximum(100.0f);
        snoreDbLineChart.setShowYAxisStartLine(true);
        snoreDbLineChart.getAxisRight().setLabelCount(3, true);
        snoreDbLineChart.setGridLineStartPos(BaseYAxisRenderer.LinePosition.WITH_X, 0.0f);
        snoreDbLineChart.setCandleWidth(2.0f);
        snoreDbLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.r0j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return String.format(Locale.getDefault(), "%.0f", Double.valueOf(d));
            }
        });
        snoreDbLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.s0j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return DateFormat.format("HH", new Date((long) ((d - r0.getXMinuteOffset()) * snoreDbLineChart.getXAxisTimeUnit().getUnit()))).toString();
            }
        });
    }

    public void g(final BloodSnoreLineChart bloodSnoreLineChart) {
        bloodSnoreLineChart.setNoDataText("");
        bloodSnoreLineChart.setBorderCompatibility(false);
        bloodSnoreLineChart.setCircleRadius(bloodSnoreLineChart.getLineWidth());
        bloodSnoreLineChart.setDragEnabled(false);
        bloodSnoreLineChart.setTouchEnabled(false);
        bloodSnoreLineChart.setXCutInterval(120.0f);
        bloodSnoreLineChart.setForceGranularity(true);
        bloodSnoreLineChart.setAvoidLastClipping();
        bloodSnoreLineChart.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(bloodSnoreLineChart.getContext(), 3.33f), UIUtil.dip(bloodSnoreLineChart.getContext(), 3.33f)}, 0.0f));
        bloodSnoreLineChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(bloodSnoreLineChart.getContext(), 3.33f), UIUtil.dip(bloodSnoreLineChart.getContext(), 3.33f)}, 0.0f));
        bloodSnoreLineChart.customOffsetsEnabled(true, true, true, true);
        bloodSnoreLineChart.setOffsets(0.0f, 6.0f, 35.0f, 6.0f);
        bloodSnoreLineChart.setYAxisValues(new float[]{85.0f, 90.0f, 95.0f, 100.0f});
        bloodSnoreLineChart.getAxisRight().setLabelCount(4, true);
        bloodSnoreLineChart.setCustomYMin(false);
        bloodSnoreLineChart.setHighlightPerTapEnabled(true);
        bloodSnoreLineChart.setXAxisTimeUnit(TimeUnit.MINUTE);
        bloodSnoreLineChart.getXAxis().setGranularity(120.0f);
        bloodSnoreLineChart.setLineColor(SupportMenu.CATEGORY_MASK);
        bloodSnoreLineChart.setShowYAxisStartLine(true, false);
        bloodSnoreLineChart.setOnLowestVisibleIndexChangeListener(new OnLowestVisibleIndexChangeListener() { // from class: com.oplus.aiunit.vision.o0j
            @Override // com.heytap.health.core.widget.charts.listener.OnLowestVisibleIndexChangeListener
            public final void onLowestVisibleChange(float f) {
                t0j.a(bloodSnoreLineChart, f);
            }
        });
        bloodSnoreLineChart.setBarWidth(4.0f);
        bloodSnoreLineChart.setGridLineStartPos(BaseYAxisRenderer.LinePosition.WITH_X, 0.0f);
        bloodSnoreLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.p0j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return t0j.b(i, d);
            }
        });
        bloodSnoreLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.q0j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return DateFormat.format("HH", new Date((long) ((d - r0.getXMinuteOffset()) * bloodSnoreLineChart.getXAxisTimeUnit().getUnit()))).toString();
            }
        });
    }
}
