package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0015j\b\u0012\u0004\u0012\u00020\u0013`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/HeartRateSpo2LineChartRenderer;", "Lcom/heytap/health/core/widget/charts/renderer/BorderCompatibilityRenderer;", "chart", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "healthRateChartRenderer", "Lcom/heytap/health/core/widget/charts/renderer/HealthRateChartRenderer;", "getHealthRateChartRenderer", "()Lcom/heytap/health/core/widget/charts/renderer/HealthRateChartRenderer;", "bloodOxLineChartRenderer", "Lcom/heytap/health/core/widget/charts/renderer/BloodOxLineChartRenderer;", "getBloodOxLineChartRenderer", "()Lcom/heytap/health/core/widget/charts/renderer/BloodOxLineChartRenderer;", "lineDrawModel", "", "preLineDrawModels", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "drawData", "", "c", "Landroid/graphics/Canvas;", "setLineDrawModel", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartRateSpo2LineChartRenderer extends BorderCompatibilityRenderer {

    @NotNull
    private final BloodOxLineChartRenderer bloodOxLineChartRenderer;

    @NotNull
    private final HealthRateChartRenderer healthRateChartRenderer;
    private int lineDrawModel;

    @NotNull
    private final ArrayList<Integer> preLineDrawModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateSpo2LineChartRenderer(@NotNull LineDataProvider chart, @Nullable ChartAnimator chartAnimator, @Nullable ViewPortHandler viewPortHandler) {
        super(chart, chartAnimator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        this.preLineDrawModels = new ArrayList<>();
        HealthRateChartRenderer healthRateChartRenderer = new HealthRateChartRenderer(new HeartDataProvider(chart), chartAnimator, viewPortHandler);
        this.healthRateChartRenderer = healthRateChartRenderer;
        Paint paintRender = healthRateChartRenderer.getPaintRender();
        Paint.Cap cap = Paint.Cap.ROUND;
        paintRender.setStrokeCap(cap);
        BloodOxLineChartRenderer bloodOxLineChartRenderer = new BloodOxLineChartRenderer(new OxDataProvider(chart), chartAnimator, viewPortHandler);
        this.bloodOxLineChartRenderer = bloodOxLineChartRenderer;
        bloodOxLineChartRenderer.getPaintRender().setStrokeCap(cap);
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(@NotNull Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        int i = this.lineDrawModel;
        if (i == 1) {
            this.healthRateChartRenderer.setPhaseY(this.mAnimator.getPhaseY());
            this.healthRateChartRenderer.drawData(c);
        } else if (i == 2) {
            this.bloodOxLineChartRenderer.setPhaseY(this.mAnimator.getPhaseY());
            this.bloodOxLineChartRenderer.drawData(c);
        }
        if (this.preLineDrawModels.size() > 1) {
            Integer num = this.preLineDrawModels.get(1);
            Intrinsics.checkNotNullExpressionValue(num, "get(...)");
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                this.healthRateChartRenderer.setPhaseY(1 - this.mAnimator.getPhaseY());
                this.healthRateChartRenderer.drawData(c);
            } else {
                if (iIntValue != 2) {
                    return;
                }
                this.bloodOxLineChartRenderer.setPhaseY(1 - this.mAnimator.getPhaseY());
                this.bloodOxLineChartRenderer.drawData(c);
            }
        }
    }

    @NotNull
    public final BloodOxLineChartRenderer getBloodOxLineChartRenderer() {
        return this.bloodOxLineChartRenderer;
    }

    @NotNull
    public final HealthRateChartRenderer getHealthRateChartRenderer() {
        return this.healthRateChartRenderer;
    }

    public final void setLineDrawModel(int lineDrawModel) {
        Integer num;
        this.lineDrawModel = lineDrawModel;
        if (lineDrawModel != 0) {
            this.preLineDrawModels.clear();
        }
        if (this.preLineDrawModels.isEmpty() || (num = this.preLineDrawModels.get(0)) == null || num.intValue() != lineDrawModel) {
            this.preLineDrawModels.add(0, Integer.valueOf(lineDrawModel));
        }
        this.mAnimator.setPhaseY(0.0f);
        this.mAnimator.animateY(500);
    }
}
