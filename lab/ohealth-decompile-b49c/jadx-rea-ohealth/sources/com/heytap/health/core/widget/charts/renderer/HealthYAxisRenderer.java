package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class HealthYAxisRenderer extends BaseYAxisRenderer {
    private static final String TAG = "HealthYAxisRenderer";
    protected boolean drawTopGridLine;
    private boolean drawZeroGridLine;
    protected boolean drawZeroYLabel;
    protected boolean yLabelsIndent;

    public HealthYAxisRenderer(ViewPortHandler viewPortHandler, YAxis yAxis, Transformer transformer) {
        super(viewPortHandler, yAxis, transformer);
        this.drawZeroGridLine = false;
        this.drawZeroYLabel = false;
        this.drawTopGridLine = true;
        this.yLabelsIndent = false;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer
    public float countLabelMaxWidth(Paint paint) {
        YAxis yAxis;
        float f = 0.0f;
        int i = 0;
        while (true) {
            yAxis = this.mYAxis;
            if (i >= yAxis.mEntryCount) {
                break;
            }
            if (this.drawZeroYLabel || i != 0) {
                String formattedLabel = yAxis.getFormattedLabel(i);
                if (formattedLabel == null || formattedLabel.equals("")) {
                    f = -1.0f;
                } else {
                    float fMeasureText = paint.measureText(formattedLabel);
                    if (fMeasureText > f) {
                        f = fMeasureText;
                    }
                }
            }
            i++;
        }
        Iterator<LimitLine> it = yAxis.getLimitLines().iterator();
        while (it.hasNext()) {
            String label = it.next().getLabel();
            if (label == null || label.equals("")) {
                f = -1.0f;
            } else {
                float fMeasureText2 = paint.measureText(label);
                if (fMeasureText2 > f) {
                    f = fMeasureText2;
                }
            }
        }
        return f;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer, com.github.mikephil.charting.renderer.YAxisRenderer
    public void drawYLabels(Canvas canvas, float f, float[] fArr, float f2) {
        float f3;
        int i = !this.mYAxis.isDrawBottomYLabelEntryEnabled() ? 1 : 0;
        int i2 = this.mYAxis.isDrawTopYLabelEntryEnabled() ? this.mYAxis.mEntryCount : this.mYAxis.mEntryCount - 1;
        float fCalcTextHeight = Utils.calcTextHeight(this.mAxisLabelPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        while (i < i2) {
            if ((this.drawZeroYLabel || i != 0) && (this.drawTopGridLine || i != i2 - 1)) {
                if (this.yLabelsIndent) {
                    String formattedLabel = this.mYAxis.getFormattedLabel(i);
                    this.mAxisLabelPaint.setAntiAlias(true);
                    if (i != 0 || f2 <= 0.0f) {
                        f3 = (i == i2 + (-1) ? fArr[(i * 2) + 1] : fArr[(i * 2) + 1]) + f2;
                    } else {
                        f3 = fArr[1] - (f2 / 2.0f);
                    }
                    if (!judgeLabelCoincideWithLimit(f3 - fCalcTextHeight, f3)) {
                        canvas.drawText(formattedLabel, f, f3, this.mAxisLabelPaint);
                    }
                } else {
                    int i3 = (i * 2) + 1;
                    float f4 = fArr[i3] + f2;
                    if (!judgeLabelCoincideWithLimit(f4 - fCalcTextHeight, f4)) {
                        String formattedLabel2 = this.mYAxis.getFormattedLabel(i);
                        this.mAxisLabelPaint.setAntiAlias(true);
                        canvas.drawText(formattedLabel2, f, fArr[i3] + f2, this.mAxisLabelPaint);
                    }
                }
            }
            i++;
        }
    }

    public boolean isDrawZeroGridLine() {
        return this.drawZeroGridLine;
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

    public void setDrawTopGridLine(boolean z) {
        this.drawTopGridLine = z;
    }

    public void setDrawZeroGridLine(boolean z) {
        this.drawZeroGridLine = z;
        this.drawZeroYLabel = z;
    }

    public void setDrawZeroYLabel(boolean z) {
        this.drawZeroYLabel = z;
    }

    public void setGridLineWidthByPercent(float f) {
        setLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, f);
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer
    public void setLimitLabelStyleSameAsAxis(boolean z) {
        super.setLimitLabelStyleSameAsAxis(z);
    }

    public void setYLabelsIndent(boolean z) {
        this.yLabelsIndent = z;
    }

    public HealthYAxisRenderer(BarLineChartBase barLineChartBase, ViewPortHandler viewPortHandler, YAxis yAxis, Transformer transformer) {
        super(barLineChartBase, viewPortHandler, yAxis, transformer);
        this.drawZeroGridLine = false;
        this.drawZeroYLabel = false;
        this.drawTopGridLine = true;
        this.yLabelsIndent = false;
    }
}
