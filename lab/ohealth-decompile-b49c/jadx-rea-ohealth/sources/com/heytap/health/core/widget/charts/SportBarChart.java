package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import androidx.health.connect.client.records.OvulationTestRecord;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.data.HealthLimitLine;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener2;
import com.heytap.health.core.widget.charts.renderer.SportYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.bwa;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u00018B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J0\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0002J\u001e\u0010&\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u000e\u0010'\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010(\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010)\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010*\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-J2\u0010.\u001a\u00020\u001a2\f\u0010/\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00105\u001a\u000203J\u001e\u00106\u001a\u0002072\f\u0010/\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00102\u001a\u000203H\u0002R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u00069"}, d2 = {"Lcom/heytap/health/core/widget/charts/SportBarChart;", "Lcom/heytap/health/core/widget/charts/HealthBarChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "limitLineColor", "limitLineTextColor", "limitLineWidth", "", "markerPositionArray", "", "markerXOffset", "markerPosition", "Lcom/heytap/health/core/widget/charts/SportBarChart$MarkerPosition;", "getMarkerPosition", "()Lcom/heytap/health/core/widget/charts/SportBarChart$MarkerPosition;", "setMarkerPosition", "(Lcom/heytap/health/core/widget/charts/SportBarChart$MarkerPosition;)V", "init", "", OvulationTestRecord.Result.HIGH, "Lcom/github/mikephil/charting/highlight/Highlight;", "addHealthLimitLine", "limit", "label", "", "enableDashedLine", "", "drawValue", "limitLabelPosition2", "Lcom/heytap/health/core/widget/charts/data/HealthLimitLine$LimitLabelPosition2;", "addLimitLine", "setLimitLineColor", "setLimitLineTextColor", "setLimitLineWidth", "setMarkerXOffset", "setLimitClippingRectRange", "limitClippingRectRange", "Lcom/heytap/health/core/widget/charts/renderer/SportYAxisRenderer$LimitClippingRectRange;", "setEntryList", "entryList", "", "Lcom/heytap/health/core/widget/charts/data/HealthSingleBarEntry;", "dependency", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "entryList2", "dependency2", "buildDataSet", "Lcom/github/mikephil/charting/data/BarDataSet;", "MarkerPosition", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SportBarChart extends HealthBarChart {
    private int limitLineColor;
    private int limitLineTextColor;
    private float limitLineWidth;

    @NotNull
    private MarkerPosition markerPosition;

    @NotNull
    private float[] markerPositionArray;
    private float markerXOffset;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/core/widget/charts/SportBarChart$MarkerPosition;", "", "<init>", "(Ljava/lang/String;I)V", "TOP", "BOTTOM", "DEFAULT", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MarkerPosition {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MarkerPosition[] $VALUES;
        public static final MarkerPosition TOP = new MarkerPosition("TOP", 0);
        public static final MarkerPosition BOTTOM = new MarkerPosition("BOTTOM", 1);
        public static final MarkerPosition DEFAULT = new MarkerPosition("DEFAULT", 2);

        private static final /* synthetic */ MarkerPosition[] $values() {
            return new MarkerPosition[]{TOP, BOTTOM, DEFAULT};
        }

        static {
            MarkerPosition[] markerPositionArr$values = $values();
            $VALUES = markerPositionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(markerPositionArr$values);
        }

        private MarkerPosition(String str, int i) {
        }

        @NotNull
        public static EnumEntries<MarkerPosition> getEntries() {
            return $ENTRIES;
        }

        public static MarkerPosition valueOf(String str) {
            return (MarkerPosition) Enum.valueOf(MarkerPosition.class, str);
        }

        public static MarkerPosition[] values() {
            return (MarkerPosition[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MarkerPosition.values().length];
            try {
                iArr[MarkerPosition.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MarkerPosition.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportBarChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.limitLineWidth = 0.7f;
        this.markerPositionArray = new float[]{0.0f, 1.0f};
        this.markerPosition = MarkerPosition.DEFAULT;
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

    private final BarDataSet buildDataSet(List<? extends HealthSingleBarEntry> entryList, YAxis.AxisDependency dependency) {
        BarDataSet barDataSet = new BarDataSet(new ArrayList(entryList), "health bar data set");
        barDataSet.setAxisDependency(dependency);
        barDataSet.setColor(this.barColor);
        GradientColor gradientColor = this.barGradientColor;
        if (gradientColor != null) {
            barDataSet.setGradientColors(CollectionsKt.listOf(gradientColor));
        }
        barDataSet.setHighLightAlpha(0);
        barDataSet.setColor(this.barColor);
        barDataSet.setDrawValues(false);
        barDataSet.setDrawIcons(false);
        return barDataSet;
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

    @NotNull
    public final MarkerPosition getMarkerPosition() {
        return this.markerPosition;
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart, com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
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

    public final void setEntryList(@NotNull List<? extends HealthSingleBarEntry> entryList, @NotNull YAxis.AxisDependency dependency, @NotNull List<? extends HealthSingleBarEntry> entryList2, @NotNull YAxis.AxisDependency dependency2) {
        Intrinsics.checkNotNullParameter(entryList, "entryList");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        Intrinsics.checkNotNullParameter(entryList2, "entryList2");
        Intrinsics.checkNotNullParameter(dependency2, "dependency2");
        if (bwa.a(entryList) && bwa.a(entryList2)) {
            clear();
            return;
        }
        BarDataSet barDataSetBuildDataSet = buildDataSet(entryList, dependency);
        BarDataSet barDataSetBuildDataSet2 = buildDataSet(entryList2, dependency2);
        barDataSetBuildDataSet.setHighlightEnabled(true);
        barDataSetBuildDataSet2.setHighlightEnabled(false);
        BarData barData = new BarData(barDataSetBuildDataSet, barDataSetBuildDataSet2);
        barData.setBarWidth(((HealthBarChart) this).barWidth);
        setData(barData);
        postInvalidate();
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

    public final void setMarkerPosition(@NotNull MarkerPosition markerPosition) {
        Intrinsics.checkNotNullParameter(markerPosition, "<set-?>");
        this.markerPosition = markerPosition;
    }

    public final void setMarkerXOffset(float markerXOffset) {
        this.markerXOffset = Utils.convertDpToPixel(markerXOffset);
    }

    @Override // com.github.mikephil.charting.charts.Chart
    @NotNull
    public float[] getMarkerPosition(@NotNull Highlight high) {
        Intrinsics.checkNotNullParameter(high, "high");
        this.markerPositionArray[0] = high.getDrawX() + this.markerXOffset;
        int i = WhenMappings.$EnumSwitchMapping$0[this.markerPosition.ordinal()];
        if (i == 1) {
            this.markerPositionArray[1] = this.mViewPortHandler.contentTop();
        } else if (i != 2) {
            this.markerPositionArray[1] = high.getDrawY();
        } else {
            this.markerPositionArray[1] = this.mViewPortHandler.contentBottom();
        }
        return this.markerPositionArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportBarChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.limitLineWidth = 0.7f;
        this.markerPositionArray = new float[]{0.0f, 1.0f};
        this.markerPosition = MarkerPosition.DEFAULT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportBarChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.limitLineWidth = 0.7f;
        this.markerPositionArray = new float[]{0.0f, 1.0f};
        this.markerPosition = MarkerPosition.DEFAULT;
    }
}
