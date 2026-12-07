package com.heytap.health.core.widget.charts.components.markerview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.utils.MPPointF;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class BaseMarkerView extends MarkerView {
    protected float alpha;
    protected int indicatorLineColor;
    protected float indicatorLineWidth;
    private Paint paint;
    private float posX;
    private float posY;
    private boolean showIndicatorLine;
    private float valueMarkerOffset;

    public BaseMarkerView(Context context, int i) {
        super(context, i);
        this.showIndicatorLine = true;
        this.indicatorLineColor = -16711936;
        this.valueMarkerOffset = 0.0f;
        this.posX = 0.0f;
        this.posY = 0.0f;
        this.paint = new Paint();
        this.alpha = 1.0f;
        this.indicatorLineWidth = UIUtil.dip(context, 0.7f);
    }

    public void animateAlpha(Canvas canvas, float f, float f2, float f3) {
        f2b.c("BaseMarkerView", "animateAlpha alpha:" + f);
        this.alpha = f;
        this.posY = f3;
        this.posX = f2;
        if (getChildCount() < 1) {
            return;
        }
        getBackground().setAlpha(getAlphaInt(f));
        getChildAt(0).setAlpha(getAlphaInt(f));
        draw(canvas, f2, f3);
    }

    @Override // com.github.mikephil.charting.components.MarkerView, com.github.mikephil.charting.components.IMarker
    public void draw(Canvas canvas, float f, float f2) {
        this.posX = f;
        this.posY = f2;
        if (this.showIndicatorLine) {
            drawIndicatorLine(canvas, f, f2);
        }
        MPPointF offsetForDrawingAtPoint = getOffsetForDrawingAtPoint(f, f2);
        int iSave = canvas.save();
        if (offsetForDrawingAtPoint != null) {
            if (getChartView() == null) {
                canvas.translate(f + offsetForDrawingAtPoint.x, f2 + offsetForDrawingAtPoint.y);
            } else {
                float f3 = offsetForDrawingAtPoint.x;
                float f4 = f + f3;
                float f5 = this.valueMarkerOffset;
                if (f4 < f5) {
                    canvas.translate(f5, f2 + offsetForDrawingAtPoint.y);
                } else if (f3 + f > (getChartView().getWidth() - this.valueMarkerOffset) - getWidth()) {
                    canvas.translate((getChartView().getWidth() - this.valueMarkerOffset) - getWidth(), f2 + offsetForDrawingAtPoint.y);
                } else {
                    canvas.translate(f + offsetForDrawingAtPoint.x, f2 + offsetForDrawingAtPoint.y);
                }
            }
        }
        draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void drawIndicatorLine(Canvas canvas, float f, float f2) {
        int iSave = canvas.save();
        this.paint.setFlags(1);
        this.paint.setColor(this.indicatorLineColor);
        this.paint.setAlpha(getAlphaInt(this.alpha));
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.indicatorLineWidth);
        Path path = new Path();
        path.moveTo(f, f2);
        MPPointF offsetForDrawingAtPoint = getOffsetForDrawingAtPoint(f, f2);
        if (offsetForDrawingAtPoint != null) {
            path.lineTo(f, f2 + offsetForDrawingAtPoint.y + getHeight());
        }
        canvas.drawPath(path, this.paint);
        canvas.restoreToCount(iSave);
    }

    public int getAlphaInt(float f) {
        if (f > 1.0f || f < 0.0f) {
            return 255;
        }
        return (int) (f * 255.0f);
    }

    public int getIndicatorLineColor() {
        return this.indicatorLineColor;
    }

    public float getIndicatorLineWidth() {
        return this.indicatorLineWidth;
    }

    public boolean isShowIndicatorLine() {
        return this.showIndicatorLine;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void setIndicatorLineColor(int i) {
        this.indicatorLineColor = i;
    }

    public void setIndicatorLineWidth(float f) {
        this.indicatorLineWidth = f;
    }

    public void setShowIndicatorLine(boolean z) {
        this.showIndicatorLine = z;
    }

    public void setValueMarkerOffset(float f) {
        this.valueMarkerOffset = f;
    }
}
