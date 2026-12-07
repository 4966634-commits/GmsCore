package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.data.HealthLimitLine;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener2;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer2;
import com.heytap.health.core.widget.charts.renderer.SportYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\u0018\u0000 :2\u00020\u0001:\u0001:B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0010\u001a\u00020\u0011H\u0014J.\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J0\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001e\u0010 \u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cJ>\u0010!\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\nJ\u0016\u0010!\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020%J\u001e\u0010*\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000fJ\u000e\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u001cJ\u0006\u0010-\u001a\u00020\u0011J\u000e\u0010.\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010/\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\nJ\u000e\u00100\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u000203J\u0010\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u000206H\u0016J\u0006\u00107\u001a\u00020\u0011J\u000e\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u001cR\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/heytap/health/core/widget/charts/SportLineChart;", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "limitLineColor", "limitLineTextColor", "limitLineWidth", "", "init", "", "setYAxisLimitLine", "limit", "label", "", "limit2", "label2", "divideTime", "", "addHealthLimitLine", "enableDashedLine", "", "drawValue", "limitLabelPosition2", "Lcom/heytap/health/core/widget/charts/data/HealthLimitLine$LimitLabelPosition2;", "addLimitLine", "sectionDraw", "heightNumber", "lowNumber", "heightGradientColor", "Lcom/github/mikephil/charting/model/GradientColor;", "normalGradientColor", "lowGradientColor", "maskColor", "completeGradientColor", "setMaskColor", "setDrawBessel", "drawBessel", "setUseDefaultLabelPosition", "setLimitLineColor", "setLimitLineTextColor", "setLimitLineWidth", "setLimitClippingRectRange", "limitClippingRectRange", "Lcom/heytap/health/core/widget/charts/renderer/SportYAxisRenderer$LimitClippingRectRange;", "setYAxisValues", "yAxisValues", "", "noDrawFirstEndLastYLabel", "isDrawFirstAndLastYLabel", "isDraw", "Companion", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SportLineChart extends HealthLineChart {

    @NotNull
    private static final String TAG = "SportLineChart";
    private int limitLineColor;
    private int limitLineTextColor;
    private float limitLineWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportLineChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.limitLineWidth = 0.7f;
    }

    private final void addHealthLimitLine(float limit, String label, boolean enableDashedLine, float drawValue, HealthLimitLine.LimitLabelPosition2 limitLabelPosition2) {
        HealthLimitLine healthLimitLine = new HealthLimitLine(limit, label);
        healthLimitLine.setLineColor(this.limitLineColor);
        healthLimitLine.setLineWidth(this.limitLineWidth);
        healthLimitLine.setTextColor(this.limitLineTextColor);
        if (enableDashedLine) {
            healthLimitLine.enableDashedLine(UIUtil.dip(getContext(), 2.67f), UIUtil.dip(getContext(), 2.67f), 0.0f);
        }
        healthLimitLine.setDrawValue(drawValue);
        healthLimitLine.setLimitLabelPosition2(limitLabelPosition2);
        getAxisRight().addLimitLine(healthLimitLine);
        getAxisLeft().addLimitLine(healthLimitLine);
    }

    public final void addLimitLine(float limit, @NotNull String label, boolean enableDashedLine) {
        Intrinsics.checkNotNullParameter(label, "label");
        LimitLine limitLine = new LimitLine(limit, label);
        limitLine.setLineColor(this.limitLineColor);
        limitLine.setLineWidth(this.limitLineWidth);
        limitLine.setTextColor(this.limitLineTextColor);
        if (enableDashedLine) {
            limitLine.enableDashedLine(UIUtil.dip(getContext(), 2.67f), UIUtil.dip(getContext(), 2.67f), 0.0f);
        }
        getAxisRight().addLimitLine(limitLine);
        getAxisLeft().addLimitLine(limitLine);
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart, com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.lineWidth = 0.2f;
        this.mRenderer = new HealthLineChartRenderer2(this, this.mAnimator, this.mViewPortHandler);
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        YAxis mAxisLeft = this.mAxisLeft;
        Intrinsics.checkNotNullExpressionValue(mAxisLeft, "mAxisLeft");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        Intrinsics.checkNotNullExpressionValue(mLeftAxisTransformer, "mLeftAxisTransformer");
        this.mAxisRendererLeft = new SportYAxisRenderer(mViewPortHandler, mAxisLeft, mLeftAxisTransformer);
        ViewPortHandler mViewPortHandler2 = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler2, "mViewPortHandler");
        YAxis mAxisRight = this.mAxisRight;
        Intrinsics.checkNotNullExpressionValue(mAxisRight, "mAxisRight");
        Transformer mRightAxisTransformer = this.mRightAxisTransformer;
        Intrinsics.checkNotNullExpressionValue(mRightAxisTransformer, "mRightAxisTransformer");
        this.mAxisRendererRight = new SportYAxisRenderer(mViewPortHandler2, mAxisRight, mRightAxisTransformer);
        Context context = getContext();
        int i = R$color.lib_core_charts_sleep_awake_start;
        this.limitLineColor = ContextCompat.getColor(context, i);
        this.limitLineTextColor = ContextCompat.getColor(getContext(), i);
        this.limitLineWidth = 1.0f;
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener2(this, getViewPortHandler().getMatrixTouch(), 3.0f));
    }

    public final void isDrawFirstAndLastYLabel(boolean isDraw) {
        if (getRendererRightYAxis() instanceof SportYAxisRenderer) {
            YAxisRenderer rendererRightYAxis = getRendererRightYAxis();
            Intrinsics.checkNotNull(rendererRightYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.SportYAxisRenderer");
            ((SportYAxisRenderer) rendererRightYAxis).setNoDrawFirstEndLastYLabel(!isDraw);
        }
    }

    public final void noDrawFirstEndLastYLabel() {
        if (getRendererRightYAxis() instanceof SportYAxisRenderer) {
            YAxisRenderer rendererRightYAxis = getRendererRightYAxis();
            Intrinsics.checkNotNull(rendererRightYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.SportYAxisRenderer");
            ((SportYAxisRenderer) rendererRightYAxis).setNoDrawFirstEndLastYLabel(true);
        }
    }

    public final void sectionDraw(boolean sectionDraw, float heightNumber, float lowNumber, @NotNull GradientColor heightGradientColor, @NotNull GradientColor normalGradientColor, @NotNull GradientColor lowGradientColor, int maskColor) {
        Intrinsics.checkNotNullParameter(heightGradientColor, "heightGradientColor");
        Intrinsics.checkNotNullParameter(normalGradientColor, "normalGradientColor");
        Intrinsics.checkNotNullParameter(lowGradientColor, "lowGradientColor");
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthLineChartRenderer2) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer2");
            HealthLineChartRenderer2 healthLineChartRenderer2 = (HealthLineChartRenderer2) dataRenderer;
            healthLineChartRenderer2.setSectionDraw(sectionDraw);
            healthLineChartRenderer2.setHeightNumber(heightNumber);
            healthLineChartRenderer2.setLowNumber(lowNumber);
            healthLineChartRenderer2.setHeightGradientColor(heightGradientColor);
            healthLineChartRenderer2.setNormalGradientColor(normalGradientColor);
            healthLineChartRenderer2.setLowGradientColor(lowGradientColor);
            healthLineChartRenderer2.setMaskColor(maskColor);
        }
    }

    public final void setDrawBessel(boolean drawBessel) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthLineChartRenderer2) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer2");
            ((HealthLineChartRenderer2) dataRenderer).setDrawBessel(drawBessel);
        }
    }

    public final void setLimitClippingRectRange(@NotNull SportYAxisRenderer.LimitClippingRectRange limitClippingRectRange) {
        Intrinsics.checkNotNullParameter(limitClippingRectRange, "limitClippingRectRange");
        if (getRendererRightYAxis() instanceof SportYAxisRenderer) {
            YAxisRenderer rendererRightYAxis = getRendererRightYAxis();
            Intrinsics.checkNotNull(rendererRightYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.SportYAxisRenderer");
            ((SportYAxisRenderer) rendererRightYAxis).setLimitClippingRectRange(limitClippingRectRange);
        }
        if (getRendererLeftYAxis() instanceof SportYAxisRenderer) {
            YAxisRenderer rendererLeftYAxis = getRendererLeftYAxis();
            Intrinsics.checkNotNull(rendererLeftYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.SportYAxisRenderer");
            ((SportYAxisRenderer) rendererLeftYAxis).setLimitClippingRectRange(limitClippingRectRange);
        }
    }

    public final void setLimitLineColor(int limitLineColor) {
        this.limitLineColor = limitLineColor;
    }

    public final void setLimitLineTextColor(int limitLineTextColor) {
        this.limitLineTextColor = limitLineTextColor;
    }

    public final void setLimitLineWidth(float limitLineWidth) {
        this.limitLineWidth = limitLineWidth;
    }

    public final void setMaskColor(int maskColor, float heightNumber, float lowNumber) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthLineChartRenderer2) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer2");
            HealthLineChartRenderer2 healthLineChartRenderer2 = (HealthLineChartRenderer2) dataRenderer;
            healthLineChartRenderer2.setMaskColor(maskColor);
            healthLineChartRenderer2.setHeightNumber(heightNumber);
            healthLineChartRenderer2.setLowNumber(lowNumber);
        }
    }

    public final void setUseDefaultLabelPosition() {
        if (getRendererRightYAxis() instanceof BaseYAxisRenderer) {
            YAxisRenderer rendererRightYAxis = getRendererRightYAxis();
            Intrinsics.checkNotNull(rendererRightYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer");
            ((BaseYAxisRenderer) rendererRightYAxis).setUseDefaultLabelPosition(true);
        }
        if (getRendererLeftYAxis() instanceof BaseYAxisRenderer) {
            YAxisRenderer rendererLeftYAxis = getRendererLeftYAxis();
            Intrinsics.checkNotNull(rendererLeftYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer");
            ((BaseYAxisRenderer) rendererLeftYAxis).setUseDefaultLabelPosition(true);
        }
    }

    public final void setYAxisLimitLine(float limit, @NotNull String label, float limit2, @NotNull String label2, long divideTime) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(label2, "label2");
        float unit = (float) (divideTime / this.xAxisTimeUnit.getUnit());
        f2b.o(TAG, "setYAxisLimitLine limit:" + limit + " ,label:" + label + " ,limit2:" + limit2 + " ,label2:" + label2 + " ,divideTime:" + divideTime + " ,divideValue:" + unit);
        addHealthLimitLine(limit, label, true, unit, HealthLimitLine.LimitLabelPosition2.LEFT);
        addHealthLimitLine(limit2, label2, false, unit, HealthLimitLine.LimitLabelPosition2.RIGHT);
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart, com.heytap.health.core.widget.charts.ControllableOffsetLineChart
    public void setYAxisValues(@NotNull float[] yAxisValues) {
        Intrinsics.checkNotNullParameter(yAxisValues, "yAxisValues");
        if (getRendererRightYAxis() instanceof BaseYAxisRenderer) {
            YAxisRenderer rendererRightYAxis = getRendererRightYAxis();
            Intrinsics.checkNotNull(rendererRightYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer");
            ((BaseYAxisRenderer) rendererRightYAxis).setYAxisValues(yAxisValues);
        }
        if (getRendererLeftYAxis() instanceof BaseYAxisRenderer) {
            YAxisRenderer rendererLeftYAxis = getRendererLeftYAxis();
            Intrinsics.checkNotNull(rendererLeftYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer");
            ((BaseYAxisRenderer) rendererLeftYAxis).setYAxisValues(yAxisValues);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportLineChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.limitLineWidth = 0.7f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportLineChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.limitLineWidth = 0.7f;
    }

    public final void sectionDraw(boolean sectionDraw, @NotNull GradientColor completeGradientColor) {
        Intrinsics.checkNotNullParameter(completeGradientColor, "completeGradientColor");
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthLineChartRenderer2) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer2");
            HealthLineChartRenderer2 healthLineChartRenderer2 = (HealthLineChartRenderer2) dataRenderer;
            healthLineChartRenderer2.setSectionDraw(sectionDraw);
            healthLineChartRenderer2.setCompleteGradientColor(completeGradientColor);
        }
    }
}
