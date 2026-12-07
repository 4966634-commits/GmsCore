package com.heytap.health.sleep.view;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.health.core.widget.charts.HealthTimeXLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.ui.R$color;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/sleep/view/SnoreEnvNoiseChart;", "Lcom/heytap/health/core/widget/charts/HealthTimeXLineChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "c", "()V", "", "maxValue", "d", "(F)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "dataList", "setData", "(Ljava/util/List;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreEnvNoiseChart extends HealthTimeXLineChart {
    public SnoreEnvNoiseChart(@Nullable Context context) {
        super(context);
        c();
    }

    private final void c() {
        super.config();
        setExtraTopOffset(54.0f);
        setExtraLeftOffset(0.0f);
        setExtraRightOffset(0.0f);
        setExtraBottomOffset(0.0f);
        this.xAxisTimeUnit = TimeUnit.MINUTE;
        setYAxisMinimum(0.0f);
        setYAxisMaximum(75.0f);
        getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        getXAxis().setLabelCount(2, true);
        getXAxis().setDrawLabels(false);
        getXAxis().setDrawGridLines(true);
        getXAxis().setGranularity(60.0f);
        getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        getAxisRight().setDrawLabels(true);
        getAxisRight().setLabelCount(4, true);
        getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        getAxisRight().setDrawGridLines(true);
        getAxisRight().setTextColor(getContext().getColor(R$color.fit_colorAccent));
        setShowYAxisStartLine(true);
        if (ml0.o(getContext())) {
            XAxis xAxis = getXAxis();
            Context context = getContext();
            int i = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label_night;
            xAxis.setTextColor(ContextCompat.getColor(context, i));
            getAxisRight().setTextColor(ContextCompat.getColor(getContext(), i));
            XAxis xAxis2 = getXAxis();
            Context context2 = getContext();
            int i2 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line_night;
            xAxis2.setGridColor(ContextCompat.getColor(context2, i2));
            getAxisRight().setGridColor(ContextCompat.getColor(getContext(), i2));
        } else {
            XAxis xAxis3 = getXAxis();
            Context context3 = getContext();
            int i3 = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label;
            xAxis3.setTextColor(ContextCompat.getColor(context3, i3));
            getAxisRight().setTextColor(ContextCompat.getColor(getContext(), i3));
            XAxis xAxis4 = getXAxis();
            Context context4 = getContext();
            int i4 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line;
            xAxis4.setGridColor(ContextCompat.getColor(context4, i4));
            getAxisRight().setGridColor(ContextCompat.getColor(getContext(), i4));
        }
        this.lineColor = ContextCompat.getColor(getContext(), com.heytap.health.sleep.R$color.health_sleep_D8266BF5);
        this.fillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.health_sleep_chart_env_noise_fill);
        customOffsetsEnabled(true, false, true, true);
        setOffsets(16.0f, 0.0f, 35.0f, 8.0f);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.DEFAULT;
        setGridLineEndPos(linePosition, 0.0f);
        setGridLineStartPos(linePosition, 0.0f);
    }

    private final void d(float maxValue) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer");
        HealthYAxisRenderer healthYAxisRenderer = (HealthYAxisRenderer) yAxisRenderer;
        getAxisRight().setAxisMinimum(0.0f);
        if (maxValue <= 75.0f) {
            getAxisRight().setLabelCount(4, true);
            getAxisRight().setAxisMaximum(75.0f);
            healthYAxisRenderer.setYAxisValues(new float[]{0.0f, 25.0f, 50.0f, 75.0f});
            return;
        }
        if (maxValue <= 100.0f) {
            getAxisRight().setLabelCount(5, true);
            getAxisRight().setAxisMaximum(100.0f);
            healthYAxisRenderer.setYAxisValues(new float[]{0.0f, 25.0f, 50.0f, 75.0f, 100.0f});
        } else if (maxValue <= 125.0f) {
            getAxisRight().setLabelCount(6, true);
            getAxisRight().setAxisMaximum(125.0f);
            healthYAxisRenderer.setYAxisValues(new float[]{0.0f, 25.0f, 50.0f, 75.0f, 100.0f, 125.0f});
        } else if (maxValue <= 150.0f) {
            getAxisRight().setLabelCount(7, true);
            getAxisRight().setAxisMaximum(150.0f);
            healthYAxisRenderer.setYAxisValues(new float[]{0.0f, 25.0f, 50.0f, 75.0f, 100.0f, 125.0f, 150.0f});
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXLineChart, com.heytap.health.core.widget.charts.HealthLineChart
    public void setData(@Nullable List<? extends TimeStampedData> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        float y = 0.0f;
        for (TimeStampedData timeStampedData : dataList) {
            if (timeStampedData.getY() > y) {
                y = timeStampedData.getY();
            }
            arrayList.add(new Entry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart), timeStampedData.getY(), timeStampedData));
        }
        d(y);
        setEntryList(arrayList);
    }

    public SnoreEnvNoiseChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    public SnoreEnvNoiseChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }
}
