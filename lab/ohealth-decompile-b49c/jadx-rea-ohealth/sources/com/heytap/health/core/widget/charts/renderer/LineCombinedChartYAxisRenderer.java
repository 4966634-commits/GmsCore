package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Path;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* loaded from: classes10.dex */
public class LineCombinedChartYAxisRenderer extends BaseYAxisRenderer {
    private boolean drawTopGridLine;
    private boolean drawZeroGridLine;

    @Deprecated
    public LineCombinedChartYAxisRenderer(ViewPortHandler viewPortHandler, YAxis yAxis, Transformer transformer) {
        super(viewPortHandler, yAxis, transformer);
        this.drawZeroGridLine = false;
        this.drawTopGridLine = true;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer, com.github.mikephil.charting.renderer.YAxisRenderer
    public void drawYLabels(Canvas canvas, float f, float[] fArr, float f2) {
        int i = !this.mYAxis.isDrawBottomYLabelEntryEnabled() ? 1 : 0;
        int i2 = this.mYAxis.isDrawTopYLabelEntryEnabled() ? this.mYAxis.mEntryCount : this.mYAxis.mEntryCount - 1;
        initOffsets(i2 - i, f2);
        float fCalcTextHeight = Utils.calcTextHeight(this.mAxisLabelPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        while (i < i2) {
            if ((this.drawZeroGridLine || i != 0) && (this.drawTopGridLine || i != i2 - 1)) {
                int i3 = (i * 2) + 1;
                float f3 = fArr[i3] + f2;
                if (!judgeLabelCoincideWithLimit(f3 - fCalcTextHeight, f3)) {
                    String formattedLabel = this.mYAxis.getFormattedLabel(i);
                    this.mAxisLabelPaint.setAntiAlias(true);
                    canvas.drawText(formattedLabel, f, fArr[i3] + this.yAxisValueOffset[i], this.mAxisLabelPaint);
                }
            }
            i++;
        }
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer, com.github.mikephil.charting.renderer.YAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderGridLines(Canvas canvas) {
        setUpLinePos();
        if (this.mYAxis.isEnabled()) {
            if (this.mYAxis.isDrawGridLinesEnabled()) {
                float[] transformedPositions = getTransformedPositions();
                setGridLinePaint();
                Path path = this.mRenderGridLinesPath;
                path.reset();
                for (int i = 0; i < transformedPositions.length; i += 2) {
                    if ((this.drawZeroGridLine || i != 0) && ((this.drawTopGridLine || i != transformedPositions.length - 2) && !judgeAxisValueInLimit(this.mYAxis.mEntries[i / 2]))) {
                        canvas.drawPath(linePath(path, i, transformedPositions), this.mGridPaint);
                        path.reset();
                    }
                }
            }
            if (this.mYAxis.isDrawZeroLineEnabled()) {
                drawZeroLine(canvas);
            }
        }
    }

    public void setDrawZeroGridLine(boolean z) {
        this.drawZeroGridLine = z;
    }

    public LineCombinedChartYAxisRenderer(BarLineChartBase barLineChartBase, ViewPortHandler viewPortHandler, YAxis yAxis, Transformer transformer) {
        super(barLineChartBase, viewPortHandler, yAxis, transformer);
        this.drawZeroGridLine = false;
        this.drawTopGridLine = true;
    }
}
