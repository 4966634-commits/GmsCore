package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.listener.OnHighestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.listener.OnLowestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.BloodOxLineChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.lib_chart.R$drawable;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class BloodOxLineChart extends HealthTimeXLineChart {
    private float bottomDp;
    protected boolean customYMin;
    protected float defaultYMin;
    private float distRatio;
    private float downFillEnd;
    protected float fixedYMin;
    private int limitLineTextColor;
    private float limitLineWidth;
    private float middleDp;
    private float realYMin;
    private int warnLineColor;
    protected float xMinuteOffset;

    public BloodOxLineChart(Context context) {
        super(context);
        this.limitLineWidth = 0.7f;
        this.fixedYMin = 70.0f;
        this.defaultYMin = 80.0f;
        this.downFillEnd = 80.0f;
        this.bottomDp = 38.3f;
        this.middleDp = 101.0f;
        float f = 38.3f / 101.0f;
        this.distRatio = f;
        this.realYMin = 70.0f - (f * 10.0f);
        this.customYMin = false;
        this.xMinuteOffset = 0.0f;
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXLineChart, com.heytap.health.core.widget.charts.HealthLineChart
    public void config() {
        super.config();
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.DEFAULT, 0.0f);
        setLimitLabelStyleSameAsAxis(false);
        getAxisRight().setAxisMaximum(100.0f);
        setHighlightPerTapEnabled(true);
        setHighlightPerDragEnabled(false);
    }

    public float getXMinuteOffset() {
        return this.xMinuteOffset;
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXLineChart, com.heytap.health.core.widget.charts.HealthLineChart, com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        BloodOxLineChartRenderer bloodOxLineChartRenderer = new BloodOxLineChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        this.mRenderer = bloodOxLineChartRenderer;
        bloodOxLineChartRenderer.getPaintRender().setStrokeCap(Paint.Cap.ROUND);
        if (this.mRenderer instanceof BloodOxLineChartRenderer) {
            if (!ml0.o(getContext())) {
                this.warnLineColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_warn_line_color);
                ((BloodOxLineChartRenderer) this.mRenderer).setUpDrawable(ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_blood_ox_up_fill));
                ((BloodOxLineChartRenderer) this.mRenderer).setDownDrawable(ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_blood_ox_down_fill));
                ((BloodOxLineChartRenderer) this.mRenderer).setNormalGradientColor(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_normal_start_color_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_normal_end_color_night)));
                BloodOxLineChartRenderer bloodOxLineChartRenderer2 = (BloodOxLineChartRenderer) this.mRenderer;
                Context context = getContext();
                int i = R$color.lib_core_charts_blood_ox_candle_warn_start_color_night;
                bloodOxLineChartRenderer2.setWarnGradientColor(new GradientColor(ContextCompat.getColor(context, i), ContextCompat.getColor(getContext(), i)));
                ((BloodOxLineChartRenderer) this.mRenderer).setUrgentGradientColor(new GradientColor(ContextCompat.getColor(getContext(), i), ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_warn_end_color_night)));
                this.limitLineTextColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_axis_label);
                return;
            }
            this.warnLineColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_warn_line_color_night);
            ((BloodOxLineChartRenderer) this.mRenderer).setUpDrawable(ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_blood_ox_up_fill_night));
            ((BloodOxLineChartRenderer) this.mRenderer).setDownDrawable(ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_blood_ox_down_fill_night));
            ((BloodOxLineChartRenderer) this.mRenderer).setNormalGradientColor(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_normal_start_color_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_normal_end_color_night)));
            BloodOxLineChartRenderer bloodOxLineChartRenderer3 = (BloodOxLineChartRenderer) this.mRenderer;
            Context context2 = getContext();
            int i2 = R$color.lib_core_charts_blood_ox_candle_warn_start_color_night;
            int color = ContextCompat.getColor(context2, i2);
            Context context3 = getContext();
            int i3 = R$color.lib_core_charts_blood_ox_candle_warn_end_color_night;
            bloodOxLineChartRenderer3.setWarnGradientColor(new GradientColor(color, ContextCompat.getColor(context3, i3)));
            ((BloodOxLineChartRenderer) this.mRenderer).setUrgentGradientColor(new GradientColor(ContextCompat.getColor(getContext(), i2), ContextCompat.getColor(getContext(), i3)));
            this.limitLineTextColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_axis_label_night);
        }
    }

    public void setCustomYMin(boolean z) {
        this.customYMin = z;
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXLineChart, com.heytap.health.core.widget.charts.HealthLineChart
    public void setData(List<? extends TimeStampedData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        float y = 100.0f;
        for (TimeStampedData timeStampedData : list) {
            arrayList.add(new Entry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart) + this.xMinuteOffset), timeStampedData.getY(), timeStampedData));
            if (timeStampedData.getY() < y) {
                y = timeStampedData.getY();
            }
        }
        if (!this.customYMin) {
            if (y < this.defaultYMin) {
                setYAxisLabelCount(4);
            } else {
                setYAxisLabelCount(3);
            }
        }
        setEntryList(arrayList);
    }

    public void setDottedPathEffect(PathEffect pathEffect) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxLineChartRenderer) {
            ((BloodOxLineChartRenderer) dataRenderer).setDottedPathEffect(pathEffect);
        }
    }

    public void setDownDrawable(Drawable drawable) {
        if (drawable != null) {
            DataRenderer dataRenderer = this.mRenderer;
            if (dataRenderer instanceof BloodOxLineChartRenderer) {
                ((BloodOxLineChartRenderer) dataRenderer).setDownDrawable(drawable);
            }
        }
    }

    public void setDownFillEnd(float f) {
        if (f >= this.fixedYMin) {
            DataRenderer dataRenderer = this.mRenderer;
            if (dataRenderer instanceof BloodOxLineChartRenderer) {
                ((BloodOxLineChartRenderer) dataRenderer).setUrgentNumber(f);
            }
        }
    }

    public void setDrawZeroLine(boolean z) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer).setDrawZeroGridLine(z);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer2).setDrawZeroGridLine(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void setEntryList(List<Entry> list) {
        super.setEntryList(list);
        if (getData() != 0) {
            ((LineDataSet) ((LineData) getData()).getDataSetByIndex(0)).setDrawCircles(false);
        }
    }

    public void setLimitLabelStyleSameAsAxis(boolean z) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererLeft;
        if (yAxisRenderer instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer).setLimitLabelStyleSameAsAxis(z);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererRight;
        if (yAxisRenderer2 instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer2).setLimitLabelStyleSameAsAxis(z);
        }
    }

    public void setOnHighestVisibleIndexChangeListener(OnHighestVisibleIndexChangeListener onHighestVisibleIndexChangeListener) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxLineChartRenderer) {
            ((BloodOxLineChartRenderer) dataRenderer).setOnHighestVisibleIndexChangeListener(onHighestVisibleIndexChangeListener);
        }
    }

    public void setOnLowestVisibleIndexChangeListener(OnLowestVisibleIndexChangeListener onLowestVisibleIndexChangeListener) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxLineChartRenderer) {
            ((BloodOxLineChartRenderer) dataRenderer).setOnLowestVisibleIndexChangeListener(onLowestVisibleIndexChangeListener);
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXLineChart
    public void setTimeXAxisMaximum(double d) {
        super.setTimeXAxisMaximum(d);
        getXAxis().setAxisMaximum(getXAxis().mAxisMaximum + this.xMinuteOffset);
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXLineChart
    public void setTimeXAxisMinimum(double d) {
        super.setTimeXAxisMinimum(d);
        getXAxis().setAxisMinimum(this.xMinuteOffset);
    }

    public void setUpDrawable(Drawable drawable) {
        if (drawable != null) {
            DataRenderer dataRenderer = this.mRenderer;
            if (dataRenderer instanceof BloodOxLineChartRenderer) {
                ((BloodOxLineChartRenderer) dataRenderer).setUpDrawable(drawable);
            }
        }
    }

    public void setWarnLine(float f, String str) {
        LimitLine limitLine = new LimitLine(f, str);
        limitLine.setLineColor(this.warnLineColor);
        limitLine.setLineWidth(this.limitLineWidth);
        limitLine.setTextColor(this.limitLineTextColor);
        limitLine.enableDashedLine(4.0f, 4.0f, 0.0f);
        getAxisRight().addLimitLine(limitLine);
        setWarnNumber(f);
    }

    public void setWarnNumber(float f) {
        if (f > 100.0f || f < this.fixedYMin) {
            return;
        }
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxLineChartRenderer) {
            ((BloodOxLineChartRenderer) dataRenderer).setWarnNumber(f);
        }
    }

    public void setXMinuteOffset(float f) {
        this.xMinuteOffset = f;
    }

    public void setYAxisLabel(float f) {
        setYAxisLabel(f, true);
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void setYAxisLabelCount(int i) {
        if (i == 3) {
            getAxisRight().setLabelCount(4, true);
            setYAxisMinimum(80.0f, 101.0f);
            setYAxisValues(new float[]{this.realYMin, 80.0f, 95.0f, 100.0f});
        } else {
            if (i != 4) {
                super.setYAxisLabelCount(i);
                return;
            }
            getAxisRight().setLabelCount(5, true);
            setYAxisMinimum(70.0f, 67.1f);
            setYAxisValues(new float[]{this.realYMin, 70.0f, 80.0f, 95.0f, 100.0f});
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void setYAxisMaximum(float f) {
        getAxisRight().setAxisMaximum(f);
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void setYAxisMinimum(float f) {
        getAxisRight().setAxisMinimum(f);
    }

    public void setYAxisLabel(float f, boolean z) {
        if (f >= 85.0f) {
            setYAxisMinimum(85.0f);
            setYAxisValues(new float[]{85.0f, 90.0f, 95.0f, 100.0f});
        } else {
            setYAxisMinimum(70.0f);
            setYAxisValues(new float[]{70.0f, 80.0f, 90.0f, 100.0f});
        }
        if (z) {
            notifyDataSetChanged();
            invalidate();
        }
    }

    public void setYAxisMinimum(float f, float f2) {
        this.middleDp = f2;
        float f3 = this.bottomDp / f2;
        this.distRatio = f3;
        float f4 = this.fixedYMin;
        if (f < f4) {
            f = f4;
        }
        this.realYMin = f - (f3 * 10.0f);
        getAxisRight().setAxisMinimum(this.realYMin);
    }

    public void setYAxisMinimum(float f, float f2, float f3) {
        this.bottomDp = f3;
        setYAxisMinimum(f, f2);
    }

    public BloodOxLineChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.limitLineWidth = 0.7f;
        this.fixedYMin = 70.0f;
        this.defaultYMin = 80.0f;
        this.downFillEnd = 80.0f;
        this.bottomDp = 38.3f;
        this.middleDp = 101.0f;
        float f = 38.3f / 101.0f;
        this.distRatio = f;
        this.realYMin = 70.0f - (f * 10.0f);
        this.customYMin = false;
        this.xMinuteOffset = 0.0f;
    }

    public BloodOxLineChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.limitLineWidth = 0.7f;
        this.fixedYMin = 70.0f;
        this.defaultYMin = 80.0f;
        this.downFillEnd = 80.0f;
        this.bottomDp = 38.3f;
        this.middleDp = 101.0f;
        float f = 38.3f / 101.0f;
        this.distRatio = f;
        this.realYMin = 70.0f - (f * 10.0f);
        this.customYMin = false;
        this.xMinuteOffset = 0.0f;
    }
}
