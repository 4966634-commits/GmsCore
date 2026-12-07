package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/* loaded from: classes10.dex */
public class GradientLineChartRenderer extends HealthLineChartRenderer {
    private final Map<RectF, GradientColor> fillPathMap;
    private Map<Pair<Float, Float>, GradientColor> mDataGradientColorMap;
    private Map<Pair<Float, Float>, GradientColor> mFillColorMap;

    public GradientLineChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.fillPathMap = new HashMap();
    }

    private void drawCanvas(GradientColor gradientColor, float[] fArr) {
        if (fArr == null || fArr.length != 4) {
            return;
        }
        this.mBitmapCanvas.save();
        this.mBitmapCanvas.clipRect(fArr[0], fArr[1], fArr[2], fArr[3]);
        this.mRenderPaint.setShader(new LinearGradient(0.0f, fArr[1], 0.0f, fArr[3], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.CLAMP));
        this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
        this.mRenderPaint.setShader(null);
        this.mBitmapCanvas.restore();
    }

    private void initRenderPaintStyle(ILineDataSet iLineDataSet) {
        this.mRenderPaint.setStrokeWidth(iLineDataSet.getLineWidth());
        this.mRenderPaint.setColor(iLineDataSet.getColor());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$drawFilledPath$2(Path path, Path path2, Canvas canvas, RectF rectF, GradientColor gradientColor) {
        this.mRenderPaint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.CLAMP));
        path.addRect(rectF, Path.Direction.CW);
        path.op(path2, Path.Op.INTERSECT);
        canvas.drawPath(path, this.mRenderPaint);
        this.mRenderPaint.setShader(null);
        path.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$drawHorizontalBezier$0(Transformer transformer, Pair pair, GradientColor gradientColor) {
        float[] fArr = {0.0f, ((Float) pair.first).floatValue(), 0.0f, ((Float) pair.second).floatValue()};
        transformer.pointValuesToPixel(fArr);
        fArr[0] = this.mViewPortHandler.contentLeft();
        fArr[2] = this.mViewPortHandler.contentRight();
        this.fillPathMap.put(new RectF(fArr[0], fArr[1], fArr[2], fArr[3]), gradientColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$drawHorizontalBezier$1(Transformer transformer, Pair pair, GradientColor gradientColor) {
        float[] fArr = {0.0f, ((Float) pair.first).floatValue(), 0.0f, ((Float) pair.second).floatValue()};
        transformer.pointValuesToPixel(fArr);
        fArr[0] = this.mViewPortHandler.contentLeft();
        fArr[2] = this.mViewPortHandler.contentRight();
        drawCanvas(gradientColor, fArr);
    }

    @Override // com.heytap.health.core.widget.charts.renderer.FilledLineChartRenderer, com.github.mikephil.charting.renderer.LineRadarRenderer
    public void drawFilledPath(final Canvas canvas, final Path path, Drawable drawable) {
        if (this.mFillColorMap == null) {
            super.drawFilledPath(canvas, path, drawable);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        final Path path2 = new Path();
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        this.fillPathMap.forEach(new BiConsumer() { // from class: com.oplus.aiunit.vision.fj8
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.i.lambda$drawFilledPath$2(path2, path, canvas, (RectF) obj, (GradientColor) obj2);
            }
        });
        canvas.restoreToCount(iSave);
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer, com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(ILineDataSet iLineDataSet) {
        final Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.phaseY = this.mAnimator.getPhaseY();
        this.yAxisMin = this.mChart.getAxis(iLineDataSet.getAxisDependency()).mAxisMinimum;
        initRenderPaintStyle(iLineDataSet);
        this.mXBounds.set(this.mChart, iLineDataSet);
        initBound(iLineDataSet, this.mXBounds);
        this.cubicPath.reset();
        this.cubicPathForFill.reset();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            Entry entryForIndex = iLineDataSet.getEntryForIndex(xBounds.min);
            float animatedBottom = AnimatorUtil.getAnimatedBottom(this.phaseY, this.yAxisMin, entryForIndex.getY());
            this.cubicPath.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(animatedBottom, false));
            this.cubicPathForFill.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(animatedBottom, false));
            int i = this.mXBounds.min + 1;
            Entry entry = entryForIndex;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                if (i > xBounds2.range + xBounds2.min) {
                    break;
                }
                Entry entryForIndex2 = iLineDataSet.getEntryForIndex(i);
                float animatedBottom2 = AnimatorUtil.getAnimatedBottom(this.phaseY, this.yAxisMin, entryForIndex2.getY());
                float animatedBottom3 = AnimatorUtil.getAnimatedBottom(this.phaseY, this.yAxisMin, entry.getY());
                float x = entry.getX() + ((entryForIndex2.getX() - entry.getX()) / 2.0f);
                if (judgeXCutInterval(entry.getX(), entryForIndex2.getX())) {
                    disconnectLine(this.mBitmapCanvas, transformer, entry, entryForIndex2, this.yAxisMin);
                } else {
                    this.cubicPath.cubicTo(isBoundary(x, true), isBoundary(animatedBottom3, false), isBoundary(x, true), isBoundary(animatedBottom2, false), isBoundary(entryForIndex2.getX(), true), isBoundary(animatedBottom2, false));
                    this.cubicPathForFill.cubicTo(isBoundary(x, true), isBoundary(animatedBottom3, false), isBoundary(x, true), isBoundary(animatedBottom2, false), isBoundary(entryForIndex2.getX(), true), isBoundary(animatedBottom2, false));
                }
                i++;
                entry = entryForIndex2;
            }
            this.fillPathMap.clear();
            this.mFillColorMap.forEach(new BiConsumer() { // from class: com.oplus.aiunit.vision.gj8
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.i.lambda$drawHorizontalBezier$0(transformer, (Pair) obj, (GradientColor) obj2);
                }
            });
            if (iLineDataSet.isDrawFilledEnabled()) {
                this.cubicFillPath.reset();
                this.cubicFillPath.addPath(this.cubicPathForFill);
                drawCubicFill(this.mBitmapCanvas, iLineDataSet, this.cubicFillPath, transformer, this.mXBounds);
                transformer = transformer;
            }
            transformer.pathValueToPixel(this.cubicPath);
            this.mDataGradientColorMap.forEach(new BiConsumer() { // from class: com.oplus.aiunit.vision.hj8
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.i.lambda$drawHorizontalBezier$1(transformer, (Pair) obj, (GradientColor) obj2);
                }
            });
            this.mRenderPaint.setPathEffect(null);
        }
    }

    public void setFillPathMap(Map<Pair<Float, Float>, GradientColor> map) {
        this.mFillColorMap = map;
    }

    public void setGradientColorMap(Map<Pair<Float, Float>, GradientColor> map) {
        this.mDataGradientColorMap = map;
    }
}
