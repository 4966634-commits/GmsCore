package com.heytap.sports.record.details.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.OvulationTestRecord;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.oplus.aiunit.vision.cy8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0014J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\n¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/record/details/ui/SportHealthLineChart;", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "setMarkColor", "maskColor", "setMaskHigh", OvulationTestRecord.Result.HIGH, "", "setMaskLow", "low", "setInMaskColor", "color", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportHealthLineChart extends HealthLineChart {
    public SportHealthLineChart(@Nullable Context context) {
        super(context);
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart, com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new cy8(this, this.mAnimator, this.mViewPortHandler);
    }

    public final void setInMaskColor(int color) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof cy8) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.sports.record.details.ui.HealthLineChartRender");
            ((cy8) dataRenderer).b(color);
        }
    }

    public final void setMarkColor(int maskColor) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof cy8) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.sports.record.details.ui.HealthLineChartRender");
            ((cy8) dataRenderer).c(maskColor);
        }
    }

    public final void setMaskHigh(float high) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof cy8) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.sports.record.details.ui.HealthLineChartRender");
            ((cy8) dataRenderer).d(high);
        }
    }

    public final void setMaskLow(float low) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof cy8) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.sports.record.details.ui.HealthLineChartRender");
            ((cy8) dataRenderer).e(low);
        }
    }

    public SportHealthLineChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SportHealthLineChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
