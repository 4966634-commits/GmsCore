package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0014¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/SignsYAxisRenderer;", "Lcom/heytap/health/core/widget/charts/renderer/BaseYAxisRenderer;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "yAxis", "Lcom/github/mikephil/charting/components/YAxis;", "transformer", "Lcom/github/mikephil/charting/utils/Transformer;", "<init>", "(Lcom/github/mikephil/charting/utils/ViewPortHandler;Lcom/github/mikephil/charting/components/YAxis;Lcom/github/mikephil/charting/utils/Transformer;)V", "renderAxisLine", "", "c", "Landroid/graphics/Canvas;", "drawYLabels", "fixedPosition", "", "positions", "", TypedValues.CycleType.S_WAVE_OFFSET, "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SignsYAxisRenderer extends BaseYAxisRenderer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignsYAxisRenderer(@NotNull ViewPortHandler viewPortHandler, @NotNull YAxis yAxis, @NotNull Transformer transformer) {
        super(viewPortHandler, yAxis, transformer);
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        Intrinsics.checkNotNullParameter(yAxis, "yAxis");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer, com.github.mikephil.charting.renderer.YAxisRenderer
    public void drawYLabels(@NotNull Canvas c, float fixedPosition, @NotNull float[] positions, float offset) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(positions, "positions");
        int i = !this.mYAxis.isDrawBottomYLabelEntryEnabled() ? 1 : 0;
        int i2 = this.mYAxis.isDrawTopYLabelEntryEnabled() ? this.mYAxis.mEntryCount : this.mYAxis.mEntryCount - 1;
        initOffsets(i2 - i, offset);
        float fCalcTextHeight = Utils.calcTextHeight(this.mAxisLabelPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        while (i < i2) {
            int i3 = (i * 2) + 1;
            float f = positions[i3] + this.yAxisValueOffset[i];
            if (!judgeLabelCoincideWithLimit(f - fCalcTextHeight, f)) {
                String formattedLabel = this.mYAxis.getFormattedLabel(i);
                this.mAxisLabelPaint.setAntiAlias(true);
                c.drawText(formattedLabel, fixedPosition, positions[i3] + this.yAxisValueOffset[i], this.mAxisLabelPaint);
            }
            i++;
        }
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer, com.github.mikephil.charting.renderer.YAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderAxisLine(@Nullable Canvas c) {
        this.mAxisLinePaint.setColor(this.mYAxis.getAxisLineColor());
        this.mAxisLinePaint.setStrokeWidth(this.mYAxis.getAxisLineWidth());
        this.mAxisLinePaint.setPathEffect(this.mYAxis.getAxisLineDashPathEffect());
        if (visualAxisDependency() == YAxis.AxisDependency.LEFT) {
            Intrinsics.checkNotNull(c);
            c.drawLine(this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentBottom(), this.mAxisLinePaint);
        } else {
            Intrinsics.checkNotNull(c);
            c.drawLine(this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom(), this.mAxisLinePaint);
        }
    }
}
