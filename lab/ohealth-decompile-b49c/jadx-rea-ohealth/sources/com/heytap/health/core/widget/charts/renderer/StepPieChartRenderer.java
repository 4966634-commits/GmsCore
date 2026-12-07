package com.heytap.health.core.widget.charts.renderer;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.interfaces.datasets.IPieDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class StepPieChartRenderer extends BasePieChartRenderer {
    private static final String TAG = "StepPieChartRenderer";

    public StepPieChartRenderer(PieChart pieChart, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(pieChart, chartAnimator, viewPortHandler);
    }

    public float[] calRealAngle(IPieDataSet iPieDataSet) {
        float[] fArr = new float[2];
        if (iPieDataSet.getEntryCount() <= 0) {
            return new float[]{0.0f, 0.0f};
        }
        float y = iPieDataSet.getEntryForIndex(0).getY() * 360.0f;
        fArr[0] = y;
        if (y < 360.0f) {
            fArr[1] = 360.0f - y;
            return fArr;
        }
        fArr[1] = 0.0f;
        return fArr;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BasePieChartRenderer
    public void drawRealDataSet(IPieDataSet iPieDataSet, RectF rectF, MPPointF mPPointF, float f, float f2, float f3) {
        int i;
        float sliceSpace = getSliceSpace(iPieDataSet);
        float f4 = calRealAngle(iPieDataSet)[0];
        float sliceAngle = getSliceAngle(sliceSpace, f, f4);
        float phaseY = (f4 - (2.0f * sliceAngle)) * this.mAnimator.getPhaseY();
        f2b.c(TAG, "== sliceAngle:$sliceAngle ===");
        f2b.c(TAG, "phaseY:" + this.mAnimator.getPhaseY() + ",startAngle:" + f3 + ",spaceAngle:" + sliceAngle + ",ringAngle:" + phaseY);
        int color = phaseY > 360.0f ? iPieDataSet.getColor(0) : iPieDataSet.getColor(1);
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mRenderPaint.setColor(color);
        drawRingBg(this.mBitmapCanvas, this.mRenderPaint, rectF, f, f2);
        if (f4 <= 0.0f) {
            f2b.g(TAG, "sliceAngle <= 0, do nothing");
            return;
        }
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        Paint paint = this.mRenderPaint;
        Context context = this.mChart.getContext();
        int i2 = R$color.lib_core_step_pie_chart_slice_bg;
        paint.setColor(context.getColor(i2));
        if (phaseY <= 360.0f) {
            i = i2;
            drawSliceAngle(this.mBitmapCanvas, this.mRenderPaint, true, mPPointF.x, mPPointF.y, f, f2, f3, sliceAngle, true, false);
        } else {
            i = i2;
        }
        float f5 = f3 + sliceAngle;
        this.mRenderPaint.setColor(iPieDataSet.getColor(0));
        drawSliceAngle(this.mBitmapCanvas, this.mRenderPaint, false, mPPointF.x, mPPointF.y, f, f2, f5, phaseY, true, true);
        this.mRenderPaint.setColor(this.mChart.getContext().getColor(i));
        drawSliceAngle(this.mBitmapCanvas, this.mRenderPaint, true, mPPointF.x, mPPointF.y, f, f2, f5 + phaseY, sliceAngle, false, true);
    }
}
