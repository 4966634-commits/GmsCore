package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.BaseEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* loaded from: classes10.dex */
public class FilledLineChartRenderer extends LineChartRenderer {
    protected static final int MAX = 2;
    protected static final int MIN = 1;
    protected static final int NONE = 0;
    protected boolean allEnabled;
    protected float bottomBounds;
    protected boolean bottomEnabled;
    protected float leftBounds;
    protected boolean leftEnabled;
    protected float rightBounds;
    protected boolean rightEnabled;
    protected float topBounds;
    protected boolean topEnabled;
    private YFlag yFlag;

    public enum YFlag {
        NONE,
        MIN,
        MAX
    }

    public FilledLineChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.leftEnabled = false;
        this.rightEnabled = false;
        this.topEnabled = false;
        this.bottomEnabled = false;
        this.allEnabled = false;
        this.leftBounds = 0.0f;
        this.rightBounds = 0.0f;
        this.topBounds = 0.0f;
        this.bottomBounds = 0.0f;
        this.yFlag = YFlag.MAX;
    }

    private boolean clipPathSupported() {
        return Utils.getSDKInt() >= 18;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    public float calVisibleYMax(ILineDataSet iLineDataSet, BarLineScatterCandleBubbleRenderer.XBounds xBounds) {
        float y = iLineDataSet.getEntryForIndex(xBounds.min).getY();
        for (int i = xBounds.min; i <= xBounds.min + xBounds.range; i++) {
            if (iLineDataSet.getEntryForIndex(i).getY() > y) {
                y = iLineDataSet.getEntryForIndex(i).getY();
            }
        }
        return y;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    public float calVisibleYMin(ILineDataSet iLineDataSet, BarLineScatterCandleBubbleRenderer.XBounds xBounds) {
        float y = iLineDataSet.getEntryForIndex(xBounds.min).getY();
        for (int i = xBounds.min; i <= xBounds.min + xBounds.range; i++) {
            if (iLineDataSet.getEntryForIndex(i).getY() < y) {
                y = iLineDataSet.getEntryForIndex(i).getY();
            }
        }
        return y;
    }

    public void customFillBoundsEnabled(boolean z, boolean z2, boolean z3, boolean z4) {
        this.leftEnabled = z;
        this.topEnabled = z2;
        this.bottomEnabled = z4;
        this.rightEnabled = z3;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawCubicFill(Canvas canvas, ILineDataSet iLineDataSet, Path path, Transformer transformer, BarLineScatterCandleBubbleRenderer.XBounds xBounds) {
        float fillLinePosition = iLineDataSet.getFillFormatter().getFillLinePosition(iLineDataSet, this.mChart);
        path.lineTo(iLineDataSet.getEntryForIndex(xBounds.min + xBounds.range).getX(), fillLinePosition);
        path.lineTo(iLineDataSet.getEntryForIndex(xBounds.min).getX(), fillLinePosition);
        path.close();
        transformer.pathValueToPixel(path);
        Drawable fillDrawable = iLineDataSet.getFillDrawable();
        if (fillDrawable != null) {
            setDrawableForFillPath(canvas, path, transformer, fillDrawable, iLineDataSet, xBounds);
        } else {
            drawFilledPath(canvas, path, iLineDataSet.getFillColor(), iLineDataSet.getFillAlpha());
        }
    }

    @Override // com.github.mikephil.charting.renderer.LineRadarRenderer
    public void drawFilledPath(Canvas canvas, Path path, Drawable drawable) {
        if (!clipPathSupported()) {
            throw new RuntimeException("Fill-drawables not (yet) supported below API level 18, this code was run on API level " + Utils.getSDKInt() + ".");
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        setDrawableBounds(drawable);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        LineData lineData = this.mChart.getLineData();
        for (Highlight highlight : highlightArr) {
            ILineDataSet iLineDataSet = (ILineDataSet) lineData.getDataSetByIndex(highlight.getDataSetIndex());
            if (iLineDataSet != null && iLineDataSet.isHighlightEnabled()) {
                ?? entryForXValue = iLineDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                if (isInBoundsX(entryForXValue, iLineDataSet)) {
                    MPPointD pixelForValues = this.mChart.getTransformer(iLineDataSet.getAxisDependency()).getPixelForValues(entryForXValue.getX(), entryForXValue.getY() * Math.min(this.mAnimator.getPhaseY(), 1.0f));
                    highlight.setDraw((float) pixelForValues.x, (float) pixelForValues.y);
                    drawHighlightLines(canvas, (float) pixelForValues.x, (float) pixelForValues.y, iLineDataSet);
                }
            }
        }
    }

    public void drawHorLineForTest(Canvas canvas, float f, int i) {
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStrokeWidth(5.0f);
        canvas.drawLine(this.mViewPortHandler.contentLeft(), f, this.mViewPortHandler.contentRight(), f, paint);
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawLinearFill(Canvas canvas, ILineDataSet iLineDataSet, Transformer transformer, BarLineScatterCandleBubbleRenderer.XBounds xBounds) {
        BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = xBounds;
        Path path = this.mGenerateFilledPathBuffer;
        int i = xBounds2.min;
        int i2 = xBounds2.range + i;
        int i3 = 0;
        while (true) {
            int i4 = i + (i3 * 128);
            int iMin = Math.min(i4 + 128, i2);
            if (i4 <= iMin) {
                generateFilledPath(iLineDataSet, i4, iMin, path);
                transformer.pathValueToPixel(path);
                Drawable fillDrawable = iLineDataSet.getFillDrawable();
                if (fillDrawable != null) {
                    setDrawableForFillPath(canvas, path, transformer, fillDrawable, iLineDataSet, xBounds2);
                } else {
                    drawFilledPath(canvas, path, iLineDataSet.getFillColor(), iLineDataSet.getFillAlpha());
                }
            }
            i3++;
            if (i4 > iMin) {
                return;
            } else {
                xBounds2 = xBounds;
            }
        }
    }

    public void drawVerLineForTest(Canvas canvas, float f, int i) {
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStrokeWidth(5.0f);
        canvas.drawLine(f, this.mViewPortHandler.contentBottom(), f, this.mViewPortHandler.contentTop(), paint);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    public void generateFilledPath(ILineDataSet iLineDataSet, int i, int i2, Path path) {
        float fillLinePosition = iLineDataSet.getFillFormatter().getFillLinePosition(iLineDataSet, this.mChart);
        float fMin = Math.min(this.mAnimator.getPhaseY(), 1.0f);
        boolean z = iLineDataSet.getMode() == LineDataSet.Mode.STEPPED;
        path.reset();
        ?? entryForIndex = iLineDataSet.getEntryForIndex(i);
        path.moveTo(entryForIndex.getX(), fillLinePosition);
        path.lineTo(entryForIndex.getX(), entryForIndex.getY() * fMin);
        int i3 = i + 1;
        Entry entry = null;
        BaseEntry baseEntry = entryForIndex;
        while (i3 <= i2) {
            ?? entryForIndex2 = iLineDataSet.getEntryForIndex(i3);
            if (z) {
                path.lineTo(entryForIndex2.getX(), baseEntry.getY() * fMin);
            }
            path.lineTo(entryForIndex2.getX(), entryForIndex2.getY() * fMin);
            i3++;
            baseEntry = entryForIndex2;
            entry = entryForIndex2;
        }
        if (entry != null) {
            path.lineTo(entry.getX(), fillLinePosition);
        }
        path.close();
    }

    public float getVisibleYMaxInPx(ILineDataSet iLineDataSet, BarLineScatterCandleBubbleRenderer.XBounds xBounds, Transformer transformer) {
        float[] fArr = {0.0f, calVisibleYMax(iLineDataSet, xBounds)};
        transformer.pointValuesToPixel(fArr);
        return fArr[1];
    }

    public float getVisibleYMinInPx(ILineDataSet iLineDataSet, BarLineScatterCandleBubbleRenderer.XBounds xBounds, Transformer transformer) {
        float[] fArr = {0.0f, calVisibleYMin(iLineDataSet, xBounds)};
        transformer.pointValuesToPixel(fArr);
        return fArr[1];
    }

    public void setAllEnabled(boolean z) {
        this.allEnabled = z;
        this.leftEnabled = z;
        this.topEnabled = z;
        this.bottomEnabled = z;
        this.rightEnabled = z;
    }

    public void setBottomBounds(float f) {
        this.bottomBounds = f;
    }

    public void setBottomEnabled(boolean z) {
        this.bottomEnabled = z;
    }

    public void setBounds(float f, float f2, float f3, float f4) {
        this.leftBounds = f;
        this.rightBounds = f3;
        this.topBounds = f2;
        this.bottomBounds = f4;
    }

    public void setDrawableBounds(Drawable drawable) {
        float fContentLeft = this.mViewPortHandler.contentLeft();
        float fContentRight = this.mViewPortHandler.contentRight();
        float fContentTop = this.mViewPortHandler.contentTop();
        float fContentBottom = this.mViewPortHandler.contentBottom();
        if (this.allEnabled) {
            drawable.setBounds((int) this.leftBounds, (int) this.topBounds, (int) this.rightBounds, (int) this.bottomBounds);
            return;
        }
        if (this.leftEnabled) {
            fContentLeft = this.leftBounds;
        }
        if (this.rightEnabled) {
            fContentRight = this.rightBounds;
        }
        if (this.topEnabled) {
            fContentTop = this.topBounds;
        }
        if (this.bottomEnabled) {
            fContentBottom = this.bottomBounds;
        }
        drawable.setBounds((int) fContentLeft, (int) fContentTop, (int) fContentRight, (int) fContentBottom);
    }

    public void setDrawableForFillPath(Canvas canvas, Path path, Transformer transformer, Drawable drawable, ILineDataSet iLineDataSet, BarLineScatterCandleBubbleRenderer.XBounds xBounds) {
        YFlag yFlag = this.yFlag;
        if (yFlag == YFlag.MAX) {
            float visibleYMaxInPx = getVisibleYMaxInPx(iLineDataSet, xBounds, transformer);
            setTopEnabled(true);
            setTopBounds(visibleYMaxInPx);
        } else if (yFlag == YFlag.MIN) {
            float visibleYMinInPx = getVisibleYMinInPx(iLineDataSet, xBounds, transformer);
            setTopEnabled(true);
            setTopBounds(visibleYMinInPx);
        }
        drawFilledPath(canvas, path, drawable);
    }

    public void setLeftBounds(float f) {
        this.leftBounds = f;
    }

    public void setLeftEnabled(boolean z) {
        this.leftEnabled = z;
    }

    public void setRightBounds(float f) {
        this.rightBounds = f;
    }

    public void setRightEnabled(boolean z) {
        this.rightEnabled = z;
    }

    public void setTopBounds(float f) {
        this.topBounds = f;
    }

    public void setTopEnabled(boolean z) {
        this.topEnabled = z;
    }

    public void setYFlag(YFlag yFlag) {
        this.yFlag = yFlag;
    }
}
