package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Paint;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J(\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u0012J\u000e\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0012J\u0016\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001cJ\u000e\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u001cJ\u0010\u0010)\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/GluCombinedChartRenderer;", "Lcom/github/mikephil/charting/renderer/CombinedChartRenderer;", "chart", "Lcom/github/mikephil/charting/charts/CombinedChart;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/charts/CombinedChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "gluLineChartRenderer", "Lcom/heytap/health/core/widget/charts/renderer/GluLineChartRenderer;", "gluCandleChartRenderer", "Lcom/heytap/health/core/widget/charts/renderer/GluCandleChartRenderer;", "createRenderers", "", "setDrawMode", "lineMode", "", "candleMode", "setGradientColor", "completeGradientColor", "Lcom/github/mikephil/charting/model/GradientColor;", "heightGradientColor", "normalGradientColor", "lowGradientColor", "setBarWidth", "barWidth", "", "setMaskColor", "maskColor", "", "setSectionDraw", "sectionDraw", "setNeedChangeMonthBar", "needChangeMonthBar", "setThreshold", "heightNumber", "lowNumber", "setXCutInterval", "xCutInterval", "setBarChartCompleteGradientColor", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GluCombinedChartRenderer extends CombinedChartRenderer {

    @Nullable
    private GluCandleChartRenderer gluCandleChartRenderer;

    @Nullable
    private GluLineChartRenderer gluLineChartRenderer;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CombinedChart.DrawOrder.values().length];
            try {
                iArr[CombinedChart.DrawOrder.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CombinedChart.DrawOrder.CANDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GluCombinedChartRenderer(@NotNull CombinedChart chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        this.gluLineChartRenderer = new GluLineChartRenderer(chart, mAnimator, mViewPortHandler);
        ChartAnimator mAnimator2 = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator2, "mAnimator");
        ViewPortHandler mViewPortHandler2 = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler2, "mViewPortHandler");
        this.gluCandleChartRenderer = new GluCandleChartRenderer(chart, mAnimator2, mViewPortHandler2);
        GluLineChartRenderer gluLineChartRenderer = this.gluLineChartRenderer;
        Intrinsics.checkNotNull(gluLineChartRenderer);
        gluLineChartRenderer.getPaintRender().setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        GluLineChartRenderer gluLineChartRenderer;
        GluCandleChartRenderer gluCandleChartRenderer;
        super.createRenderers();
        this.mRenderers.clear();
        CombinedChart combinedChart = (CombinedChart) this.mChart.get();
        if (combinedChart != null) {
            CombinedChart.DrawOrder[] drawOrder = combinedChart.getDrawOrder();
            int length = drawOrder.length;
            for (int i = 0; i < length; i++) {
                CombinedChart.DrawOrder drawOrder2 = drawOrder[i];
                int i2 = drawOrder2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[drawOrder2.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2 && combinedChart.getCandleData() != null && (gluCandleChartRenderer = this.gluCandleChartRenderer) != null) {
                        this.mRenderers.add(gluCandleChartRenderer);
                    }
                } else if (combinedChart.getLineData() != null && (gluLineChartRenderer = this.gluLineChartRenderer) != null) {
                    this.mRenderers.add(gluLineChartRenderer);
                }
            }
        }
    }

    public final void setBarChartCompleteGradientColor(@Nullable GradientColor completeGradientColor) {
        GluCandleChartRenderer gluCandleChartRenderer = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer != null) {
            gluCandleChartRenderer.setCompleteGradientColor(completeGradientColor);
        }
    }

    public final void setBarWidth(float barWidth) {
        GluCandleChartRenderer gluCandleChartRenderer = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer != null) {
            gluCandleChartRenderer.setBarWidth(barWidth);
        }
    }

    public final void setDrawMode(boolean lineMode, boolean candleMode) {
        GluLineChartRenderer gluLineChartRenderer = this.gluLineChartRenderer;
        if (gluLineChartRenderer != null) {
            gluLineChartRenderer.setLineMode(lineMode);
        }
        GluCandleChartRenderer gluCandleChartRenderer = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer != null) {
            gluCandleChartRenderer.setCandleMode(candleMode);
        }
    }

    public final void setGradientColor(@Nullable GradientColor completeGradientColor, @NotNull GradientColor heightGradientColor, @NotNull GradientColor normalGradientColor, @NotNull GradientColor lowGradientColor) {
        Intrinsics.checkNotNullParameter(heightGradientColor, "heightGradientColor");
        Intrinsics.checkNotNullParameter(normalGradientColor, "normalGradientColor");
        Intrinsics.checkNotNullParameter(lowGradientColor, "lowGradientColor");
        GluLineChartRenderer gluLineChartRenderer = this.gluLineChartRenderer;
        if (gluLineChartRenderer != null) {
            gluLineChartRenderer.setCompleteGradientColor(completeGradientColor);
        }
        GluLineChartRenderer gluLineChartRenderer2 = this.gluLineChartRenderer;
        if (gluLineChartRenderer2 != null) {
            gluLineChartRenderer2.setHeightGradientColor(heightGradientColor);
        }
        GluLineChartRenderer gluLineChartRenderer3 = this.gluLineChartRenderer;
        if (gluLineChartRenderer3 != null) {
            gluLineChartRenderer3.setNormalGradientColor(normalGradientColor);
        }
        GluLineChartRenderer gluLineChartRenderer4 = this.gluLineChartRenderer;
        if (gluLineChartRenderer4 != null) {
            gluLineChartRenderer4.setLowGradientColor(lowGradientColor);
        }
        GluCandleChartRenderer gluCandleChartRenderer = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer != null) {
            gluCandleChartRenderer.setCompleteGradientColor(completeGradientColor);
        }
        GluCandleChartRenderer gluCandleChartRenderer2 = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer2 != null) {
            gluCandleChartRenderer2.setHeightGradientColor(heightGradientColor);
        }
        GluCandleChartRenderer gluCandleChartRenderer3 = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer3 != null) {
            gluCandleChartRenderer3.setNormalGradientColor(normalGradientColor);
        }
        GluCandleChartRenderer gluCandleChartRenderer4 = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer4 != null) {
            gluCandleChartRenderer4.setLowGradientColor(lowGradientColor);
        }
    }

    public final void setMaskColor(int maskColor) {
        GluLineChartRenderer gluLineChartRenderer = this.gluLineChartRenderer;
        if (gluLineChartRenderer != null) {
            gluLineChartRenderer.setMaskColor(maskColor);
        }
        GluCandleChartRenderer gluCandleChartRenderer = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer != null) {
            gluCandleChartRenderer.setMaskColor(maskColor);
        }
    }

    public final void setNeedChangeMonthBar(boolean needChangeMonthBar) {
        GluCandleChartRenderer gluCandleChartRenderer = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer != null) {
            gluCandleChartRenderer.needChangeMonthBar = needChangeMonthBar;
        }
    }

    public final void setSectionDraw(boolean sectionDraw) {
        GluLineChartRenderer gluLineChartRenderer = this.gluLineChartRenderer;
        if (gluLineChartRenderer != null) {
            gluLineChartRenderer.setSectionDraw(sectionDraw);
        }
        GluCandleChartRenderer gluCandleChartRenderer = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer != null) {
            gluCandleChartRenderer.setSectionDraw(sectionDraw);
        }
    }

    public final void setThreshold(float heightNumber, float lowNumber) {
        GluLineChartRenderer gluLineChartRenderer = this.gluLineChartRenderer;
        if (gluLineChartRenderer != null) {
            gluLineChartRenderer.setHeightNumber(heightNumber);
        }
        GluCandleChartRenderer gluCandleChartRenderer = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer != null) {
            gluCandleChartRenderer.setHeightNumber(heightNumber);
        }
        GluLineChartRenderer gluLineChartRenderer2 = this.gluLineChartRenderer;
        if (gluLineChartRenderer2 != null) {
            gluLineChartRenderer2.setLowNumber(lowNumber);
        }
        GluCandleChartRenderer gluCandleChartRenderer2 = this.gluCandleChartRenderer;
        if (gluCandleChartRenderer2 != null) {
            gluCandleChartRenderer2.setLowNumber(lowNumber);
        }
    }

    public final void setXCutInterval(float xCutInterval) {
        GluLineChartRenderer gluLineChartRenderer = this.gluLineChartRenderer;
        if (gluLineChartRenderer != null) {
            gluLineChartRenderer.xCutInterval = xCutInterval;
        }
    }
}
