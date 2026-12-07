package com.heytap.health.core.widget.charts;

import android.graphics.RectF;
import android.view.View;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* loaded from: classes10.dex */
public final class RtlTransformer extends Transformer {
    private final View mChartView;

    public RtlTransformer(ViewPortHandler viewPortHandler, View view) {
        super(viewPortHandler);
        this.mChartView = view;
    }

    public static void centerViewPort(ViewPortHandler viewPortHandler, Transformer transformer, View view, float f, float f2) {
        float[] fArr = {f, f2};
        transformer.pointValuesToPixel(fArr);
        centerViewPortPixels(viewPortHandler, view, fArr);
    }

    public static Runnable centerViewPortJob(final ViewPortHandler viewPortHandler, final Transformer transformer, final View view, final float f, final float f2) {
        return new Runnable() { // from class: com.heytap.health.core.widget.charts.RtlTransformer.1
            @Override // java.lang.Runnable
            public void run() {
                RtlTransformer.centerViewPort(viewPortHandler, transformer, view, f, f2);
            }
        };
    }

    public static void centerViewPortPixels(ViewPortHandler viewPortHandler, View view, float[] fArr) {
        if (isRtl(view)) {
            fArr[0] = fArr[0] - viewPortHandler.contentWidth();
        }
        viewPortHandler.centerViewPort(fArr, view);
    }

    public static boolean hasReachedEnd(ViewPortHandler viewPortHandler, Object obj, float f) {
        return isRtl(obj) ? !viewPortHandler.isInBoundsLeft(f) : !viewPortHandler.isInBoundsRight(f);
    }

    public static float highestVisibleX(Transformer transformer, ViewPortHandler viewPortHandler, float f) {
        MPPointD valuesByTouchPoint = transformer.getValuesByTouchPoint(viewPortHandler.contentLeft(), viewPortHandler.contentBottom());
        MPPointD valuesByTouchPoint2 = transformer.getValuesByTouchPoint(viewPortHandler.contentRight(), viewPortHandler.contentBottom());
        float fMax = (float) Math.max(valuesByTouchPoint.x, valuesByTouchPoint2.x);
        MPPointD.recycleInstance(valuesByTouchPoint);
        MPPointD.recycleInstance(valuesByTouchPoint2);
        return Math.min(f, fMax);
    }

    public static boolean isInBoundsStart(ViewPortHandler viewPortHandler, Object obj, float f) {
        return isRtl(obj) ? viewPortHandler.isInBoundsRight(f) : viewPortHandler.isInBoundsLeft(f);
    }

    public static boolean isRtl(View view) {
        if (view == null) {
            return false;
        }
        if (view.getLayoutDirection() == 1) {
            return true;
        }
        return view.getWidth() <= 0 && view.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static float lowestVisibleX(Transformer transformer, ViewPortHandler viewPortHandler, float f) {
        MPPointD valuesByTouchPoint = transformer.getValuesByTouchPoint(viewPortHandler.contentLeft(), viewPortHandler.contentBottom());
        MPPointD valuesByTouchPoint2 = transformer.getValuesByTouchPoint(viewPortHandler.contentRight(), viewPortHandler.contentBottom());
        float fMin = (float) Math.min(valuesByTouchPoint.x, valuesByTouchPoint2.x);
        MPPointD.recycleInstance(valuesByTouchPoint);
        MPPointD.recycleInstance(valuesByTouchPoint2);
        return Math.max(f, fMin);
    }

    public static void mirrorRectBufferX(Object obj, float f, float f2, float[] fArr) {
        if (!isRtl(obj) || fArr == null) {
            return;
        }
        float f3 = f + f2;
        for (int i = 0; i + 3 < fArr.length; i += 4) {
            fArr[i] = f3 - fArr[i];
            int i2 = i + 2;
            float f4 = f3 - fArr[i2];
            fArr[i2] = f4;
            float f5 = fArr[i];
            if (f5 > f4) {
                fArr[i] = f4;
                fArr[i2] = f5;
            }
        }
    }

    public static void normalizeRect(RectF rectF) {
        if (rectF != null) {
            float f = rectF.left;
            float f2 = rectF.right;
            if (f > f2) {
                rectF.left = f2;
                rectF.right = f;
            }
        }
    }

    public static void normalizeRectBuffer(float[] fArr) {
        if (fArr == null) {
            return;
        }
        for (int i = 0; i + 3 < fArr.length; i += 4) {
            float f = fArr[i];
            int i2 = i + 2;
            float f2 = fArr[i2];
            if (f > f2) {
                fArr[i] = f2;
                fArr[i2] = f;
            }
        }
    }

    public static void restrainViewPort(View view, ViewPortHandler viewPortHandler, boolean z, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (isRtl(view)) {
            f3 = f;
            f = f3;
            f7 = f5;
            f5 = f7;
        }
        if (z) {
            viewPortHandler.restrainViewPort(f, f2, f3, f4);
        } else {
            viewPortHandler.restrainViewPort(Math.max(f5, f), Math.max(f6, f2), Math.max(f7, f3), Math.max(f8, f4));
        }
    }

    public static YAxis.AxisDependency visualDependency(YAxis.AxisDependency axisDependency, View view) {
        if (axisDependency == null || !isRtl(view)) {
            return axisDependency;
        }
        YAxis.AxisDependency axisDependency2 = YAxis.AxisDependency.LEFT;
        return axisDependency == axisDependency2 ? YAxis.AxisDependency.RIGHT : axisDependency2;
    }

    public View getChartView() {
        return this.mChartView;
    }

    @Override // com.github.mikephil.charting.utils.Transformer
    public void prepareMatrixValuePx(float f, float f2, float f3, float f4) {
        float fContentWidth = this.mViewPortHandler.contentWidth() / f2;
        float fContentHeight = this.mViewPortHandler.contentHeight() / f3;
        if (Float.isInfinite(fContentWidth)) {
            fContentWidth = 0.0f;
        }
        if (Float.isInfinite(fContentHeight)) {
            fContentHeight = 0.0f;
        }
        this.mMatrixValueToPx.reset();
        this.mMatrixValueToPx.postTranslate(-f, -f4);
        if (this.mChartView.getLayoutDirection() != 1) {
            this.mMatrixValueToPx.postScale(fContentWidth, -fContentHeight);
        } else {
            this.mMatrixValueToPx.postScale(-fContentWidth, -fContentHeight);
            this.mMatrixValueToPx.postTranslate(this.mViewPortHandler.contentWidth(), 0.0f);
        }
    }

    public static boolean isRtl(Object obj) {
        return (obj instanceof View) && isRtl((View) obj);
    }

    public static void normalizeRectBuffer(float[] fArr, int i) {
        if (fArr == null || i + 3 >= fArr.length) {
            return;
        }
        float f = fArr[i];
        int i2 = i + 2;
        float f2 = fArr[i2];
        if (f > f2) {
            fArr[i] = f2;
            fArr[i2] = f;
        }
    }
}
