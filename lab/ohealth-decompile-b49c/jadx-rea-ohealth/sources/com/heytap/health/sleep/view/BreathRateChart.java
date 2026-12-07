package com.heytap.health.sleep.view;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.health.core.widget.charts.HealthCandleStickChart;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.data.HealthCandleDataSet;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.ui.R$color;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.q02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u000e2\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/sleep/view/BreathRateChart;", "Lcom/heytap/health/core/widget/charts/HeartRateBarChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "maxValue", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(F)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleEntry;", "dataList", "setData", "(Ljava/util/List;)V", "Lcom/heytap/health/core/widget/charts/data/HealthCandleEntry;", "entryList", "setEntryList", "Lcom/github/mikephil/charting/data/CandleDataSet;", "dataSet", "setDataSetCommonAttr", "(Lcom/github/mikephil/charting/data/CandleDataSet;)V", CmcdData.STREAMING_FORMAT_HLS, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class BreathRateChart extends HeartRateBarChart {
    public BreathRateChart(@Nullable Context context) {
        super(context);
        h();
    }

    private final void i(float maxValue) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer");
        HealthYAxisRenderer healthYAxisRenderer = (HealthYAxisRenderer) yAxisRenderer;
        getAxisRight().setAxisMinimum(0.0f);
        getAxisRight().setLabelCount(4, true);
        if (maxValue <= 20.0f) {
            getAxisRight().setLabelCount(5, true);
            getAxisRight().setAxisMaximum(20.0f);
            healthYAxisRenderer.setYAxisValues(new float[]{0.0f, 5.0f, 10.0f, 15.0f, 20.0f});
        } else if (maxValue <= 30.0f) {
            getAxisRight().setAxisMaximum(30.0f);
            healthYAxisRenderer.setYAxisValues(new float[]{0.0f, 10.0f, 20.0f, 30.0f});
        } else if (maxValue <= 45.0f) {
            getAxisRight().setAxisMaximum(45.0f);
            healthYAxisRenderer.setYAxisValues(new float[]{0.0f, 15.0f, 30.0f, 45.0f});
        } else if (maxValue <= 60.0f) {
            getAxisRight().setAxisMaximum(60.0f);
            healthYAxisRenderer.setYAxisValues(new float[]{0.0f, 20.0f, 40.0f, 60.0f});
        }
    }

    public final void h() {
        super.config();
        setOnTouchListener((ChartTouchListener) new q02(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setExtraTopOffset(54.0f);
        setExtraLeftOffset(0.0f);
        setExtraRightOffset(0.0f);
        setExtraBottomOffset(0.0f);
        this.xAxisTimeUnit = TimeUnit.HALF_AN_HOUR;
        ((HealthCandleStickChart) this).barWidth = 0.2f;
        setRadius(5.0f);
        setYAxisMinimum(0.0f);
        setYAxisMaximum(60.0f);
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
        setShowYAxisEndLine(true);
        setBarColor(getContext().getColor(com.heytap.health.sleep.R$color.health_sleep_FF266BF5));
        setBarGradientColor(null);
        setForceCandleHeightBiggerThanWidth(true);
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
        customOffsetsEnabled(true, false, true, true);
        setOffsets(16.0f, 0.0f, 35.0f, 8.0f);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.DEFAULT;
        setGridLineEndPos(linePosition, 0.0f);
        setGridLineStartPos(linePosition, 0.0f);
    }

    public final void setData(@Nullable List<? extends TimeStampedCandleEntry> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        float f = 0.0f;
        for (TimeStampedCandleEntry timeStampedCandleEntry : dataList) {
            float fCoerceAtMost = RangesKt.coerceAtMost(timeStampedCandleEntry.getLow(), timeStampedCandleEntry.getHigh());
            float fCoerceAtLeast = RangesKt.coerceAtLeast(timeStampedCandleEntry.getLow(), timeStampedCandleEntry.getHigh());
            arrayList.add(new HealthCandleEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedCandleEntry.getTimestamp()) - this.xStart), fCoerceAtMost, fCoerceAtLeast, timeStampedCandleEntry));
            if (fCoerceAtLeast > f) {
                f = fCoerceAtLeast;
            }
        }
        i(f);
        setEntryList(arrayList);
    }

    @Override // com.heytap.health.core.widget.charts.HeartRateBarChart
    public void setDataSetCommonAttr(@NotNull CandleDataSet dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        dataSet.setDrawIcons(false);
        dataSet.setDrawValues(false);
        dataSet.setDrawHighlightIndicators(false);
        dataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        dataSet.setShowCandleBar(false);
        dataSet.setShadowColorSameAsCandle(true);
        dataSet.setBarSpace(1 - ((HealthCandleStickChart) this).barWidth);
        Paint.Style style = Paint.Style.FILL;
        dataSet.setIncreasingPaintStyle(style);
        dataSet.setDecreasingPaintStyle(style);
    }

    @Override // com.heytap.health.core.widget.charts.HeartRateBarChart
    public void setEntryList(@Nullable List<? extends HealthCandleEntry> entryList) {
        if (entryList == null || entryList.isEmpty()) {
            clear();
            return;
        }
        HealthCandleDataSet healthCandleDataSet = new HealthCandleDataSet(new ArrayList(entryList), "Breath Rate");
        setDataSetCommonAttr(healthCandleDataSet);
        CandleData candleData = new CandleData(healthCandleDataSet);
        healthCandleDataSet.setColor(this.barColor);
        healthCandleDataSet.setIncreasingColor(this.barColor);
        setData((BreathRateChart) candleData);
        invalidate();
    }

    public BreathRateChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        h();
    }

    public BreathRateChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        h();
    }
}
