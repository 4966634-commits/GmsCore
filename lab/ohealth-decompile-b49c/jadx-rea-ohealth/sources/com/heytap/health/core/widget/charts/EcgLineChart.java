package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.health.core.widget.charts.data.EcgLineDataSet;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.EcgLineChartVisibleXRangeListener;
import com.heytap.health.core.widget.charts.renderer.EcgLineChartRenderer;
import com.heytap.health.core.widget.charts.renderer.EcgXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.FixedIntervalUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.lib_chart.R$drawable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class EcgLineChart extends LineChart {
    private int axisLineColor;
    private float axisLineWidth;
    private float bottomOffset;
    private EcgLineDataSet dataSet;
    private float ecgGain;
    private float exOffset;
    private Drawable fillDrawable;
    private FixedIntervalUtil fixedIntervalUtil;
    private int gridLineColor;
    private float gridLineWidth;
    private boolean isFirst;
    private boolean isNeedFullBackground;
    private boolean isNeedOffsets;
    private boolean isSegmented;
    private int labelCount;
    private float leftOffset;
    private int lineColor;
    private int lineColorStart;
    private int lineColorStop;
    private Paint linePaint;
    private float lineWidth;
    private EcgLineChartVisibleXRangeListener listener;
    private boolean mCustomViewPortEnabled;
    private RectF mOffsetsBuffer;
    private int middleLineColor;
    private float middleLineWidth;
    private float[] pair;
    private final Path path;
    private ArrayList<Entry> realData;
    private int referenceLineColor;
    private float referenceLineWidth;
    private float rightOffset;
    private float shareLineWidth;
    private float speed;
    private float topOffset;
    private GradientColor transparentColor;
    private boolean transparentEnabled;
    private float transparentHeight;
    private float transparentWidth;
    private XAxis xAxis;
    private AxisValueFormatter xAxisValueFormatter;
    private float xMax;
    private float xMin;
    private YAxis yAxis;

    public EcgLineChart(Context context) {
        super(context);
        this.gridLineWidth = UIUtil.dip(getContext(), 0.3f);
        this.gridLineColor = ContextCompat.getColor(getContext(), R$color.lib_chart_ecg_grid_line);
        this.axisLineWidth = UIUtil.dip(getContext(), 0.7f);
        Context context2 = getContext();
        int i = R$color.lib_chart_ecg_axis_middle_line;
        this.axisLineColor = ContextCompat.getColor(context2, i);
        this.middleLineWidth = UIUtil.dip(getContext(), 0.3f);
        this.middleLineColor = ContextCompat.getColor(getContext(), i);
        this.lineWidth = UIUtil.dip(getContext(), 1.5f);
        this.lineColorStart = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_data_start);
        this.lineColorStop = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_data_stop);
        this.shareLineWidth = UIUtil.dip(getContext(), 1.0f);
        this.referenceLineWidth = UIUtil.dip(getContext(), 1.3f);
        this.referenceLineColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_reference_line_color);
        this.transparentWidth = 0.0f;
        this.transparentHeight = 0.0f;
        this.speed = 25.0f;
        this.ecgGain = 10.0f;
        this.exOffset = 8.6f;
        this.labelCount = 0;
        this.fillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_ecg_line_chart_fill);
        this.realData = new ArrayList<>();
        this.isNeedOffsets = true;
        this.isSegmented = false;
        this.isFirst = false;
        this.path = new Path();
        this.transparentEnabled = true;
        this.isNeedFullBackground = false;
        this.leftOffset = 0.1f;
        this.rightOffset = 0.1f;
        this.topOffset = 0.1f;
        this.bottomOffset = 0.1f;
        this.xMin = 0.0f;
        this.xMax = 0.0f;
        this.mCustomViewPortEnabled = false;
        this.mOffsetsBuffer = new RectF();
        this.linePaint = new Paint();
        config();
    }

    public void IsNeedOffsets(boolean z) {
        this.isNeedOffsets = z;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void calculateOffsets() {
        super.calculateOffsets();
        if (!this.mCustomViewPortEnabled) {
            calculateLegendOffsets(this.mOffsetsBuffer);
            RectF rectF = this.mOffsetsBuffer;
            float requiredWidthSpace = rectF.left + 0.0f;
            float f = rectF.top + 0.0f;
            float requiredWidthSpace2 = rectF.right + 0.0f;
            float f2 = rectF.bottom + 0.0f;
            if (this.mAxisLeft.needsOffset()) {
                requiredWidthSpace += this.mAxisLeft.getRequiredWidthSpace(this.mAxisRendererLeft.getPaintAxisLabels());
            }
            if (this.mAxisRight.needsOffset()) {
                requiredWidthSpace2 += this.mAxisRight.getRequiredWidthSpace(this.mAxisRendererRight.getPaintAxisLabels());
            }
            if (this.mXAxis.isEnabled() && this.mXAxis.isDrawLabelsEnabled()) {
                float yOffset = r2.mLabelRotatedHeight + this.mXAxis.getYOffset();
                if (this.mXAxis.getPosition() == XAxis.XAxisPosition.BOTTOM) {
                    f2 += yOffset;
                } else if (this.mXAxis.getPosition() == XAxis.XAxisPosition.TOP) {
                    f += yOffset;
                } else if (this.mXAxis.getPosition() == XAxis.XAxisPosition.BOTH_SIDED) {
                    f2 += yOffset;
                    f += yOffset;
                }
            }
            float extraTopOffset = f + getExtraTopOffset();
            float extraRightOffset = requiredWidthSpace2 + getExtraRightOffset();
            float extraBottomOffset = f2 + getExtraBottomOffset();
            float extraLeftOffset = requiredWidthSpace + getExtraLeftOffset();
            float fConvertDpToPixel = Utils.convertDpToPixel(this.mMinOffset);
            if (this.isNeedOffsets) {
                this.mViewPortHandler.restrainViewPort(Math.max(fConvertDpToPixel, extraLeftOffset), Math.max(fConvertDpToPixel, extraTopOffset), Math.max(fConvertDpToPixel, extraRightOffset), Math.max(fConvertDpToPixel, extraBottomOffset));
            } else {
                this.mViewPortHandler.restrainViewPort(Math.max(this.leftOffset, extraLeftOffset), Math.max(this.topOffset, extraTopOffset), Math.max(this.rightOffset, extraRightOffset), Math.max(this.bottomOffset, extraBottomOffset));
            }
        }
        prepareOffsetMatrix();
        prepareValuePxMatrix();
    }

    public void config() {
        setDrawGridBackground(false);
        setDragEnabled(true);
        setScaleEnabled(false);
        getAxisRight().setEnabled(false);
        getAxisLeft().setEnabled(false);
        getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        getLegend().setEnabled(false);
        getDescription().setEnabled(false);
        setHighlightPerTapEnabled(false);
        setHighlightPerDragEnabled(false);
        XAxis xAxis = getXAxis();
        this.xAxis = xAxis;
        xAxis.setDrawGridLines(false);
        this.xAxis.setDrawAxisLine(false);
        setXAxisMaximum(30.0f);
        setXAxisMinimum(1.0f);
        XAxis xAxis2 = this.xAxis;
        xAxis2.setLabelCount((int) xAxis2.getAxisMaximum());
        this.xAxis.setGranularity(1.0f);
        this.xAxis.setDrawLabels(true);
        this.xAxis.setAvoidFirstLastClipping(true);
        this.xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.EcgLineChart.1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                int i = 0;
                while (true) {
                    float[] fArr = axisBase.mEntries;
                    if (i >= fArr.length) {
                        i = -1;
                        break;
                    }
                    float f2 = fArr[i];
                    if (f == f2 && f2 % EcgLineChart.this.speed == 0.0f) {
                        break;
                    }
                    i++;
                }
                return EcgLineChart.this.xAxisValueFormatter != null ? EcgLineChart.this.xAxisValueFormatter.getAxisLabel(i, f / EcgLineChart.this.speed) : super.getAxisLabel(f / EcgLineChart.this.speed, axisBase);
            }
        });
        this.yAxis = getAxisLeft();
        setYAxisMaximum(3.0f);
        setYAxisMinimum(0.0f);
        this.exOffset = this.fixedIntervalUtil.getYInterval();
        setSpeed(25.0f);
        this.pair = new float[]{this.xAxis.getAxisMinimum(), this.yAxis.getAxisMinimum(), this.xAxis.getAxisMaximum(), this.yAxis.getAxisMaximum()};
        setTransparentEnabled(false);
    }

    public void drawHorizonLine(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        Canvas canvas2;
        float f7;
        float fAbs = (!this.isNeedFullBackground || Math.abs(f6 - this.mViewPortHandler.contentTop()) <= this.fixedIntervalUtil.getMaxPixel(f3, f4, false)) ? 0.0f : (Math.abs(f6 - this.mViewPortHandler.contentTop()) / this.fixedIntervalUtil.getYInterval()) + f3;
        if (f4 <= fAbs) {
            f4 = fAbs;
        }
        int minInteger = getMinInteger(f3);
        float yInterval = f6;
        while (true) {
            float f8 = minInteger;
            if (f8 >= f4) {
                return;
            }
            if (f8 == f3) {
                yInterval -= this.fixedIntervalUtil.getYInterval();
                canvas2 = canvas;
                f7 = f5;
            } else {
                if (minInteger % 5 == 0) {
                    this.linePaint.setColor(this.middleLineColor);
                    Paint paint = this.linePaint;
                    float f9 = this.middleLineWidth;
                    paint.setStrokeWidth(f9 >= 1.0f ? f9 : 1.0f);
                    canvas2 = canvas;
                    f7 = f5;
                    canvas2.drawLine(f7, yInterval, this.mViewPortHandler.contentRight(), yInterval, this.linePaint);
                } else {
                    canvas2 = canvas;
                    f7 = f5;
                    this.linePaint.setColor(this.gridLineColor);
                    Paint paint2 = this.linePaint;
                    float f10 = this.gridLineWidth;
                    paint2.setStrokeWidth(f10 >= 1.0f ? f10 : 1.0f);
                    canvas2.drawLine(f7, yInterval, this.mViewPortHandler.contentRight(), yInterval, this.linePaint);
                }
                yInterval -= this.fixedIntervalUtil.getYInterval();
            }
            minInteger++;
            canvas = canvas2;
            f5 = f7;
        }
    }

    public void drawReferenceLine(Canvas canvas) {
        Paint paint = new Paint();
        Path path = new Path();
        float fContentLeft = this.mViewPortHandler.contentLeft();
        float axisMaximum = (this.yAxis.getAxisMaximum() - this.yAxis.getAxisMinimum()) / 2.0f;
        float fContentBottom = this.mViewPortHandler.contentBottom() - (this.fixedIntervalUtil.getYInterval() * axisMaximum);
        paint.setColor(this.referenceLineColor);
        paint.setStrokeWidth(this.referenceLineWidth);
        paint.setStyle(Paint.Style.STROKE);
        if (this.ecgGain > axisMaximum) {
            fContentBottom = this.mViewPortHandler.contentBottom() - (this.fixedIntervalUtil.getYInterval() * ((this.yAxis.getAxisMaximum() - this.yAxis.getAxisMinimum()) - this.ecgGain));
        }
        float[] fArr = {0.0f, 0.0f, 1.0f, 0.0f};
        this.mLeftAxisTransformer.pointValuesToPixel(fArr);
        float f = fArr[2] - fArr[0];
        path.moveTo(fContentLeft, fContentBottom);
        float f2 = (2.0f * f) + fContentLeft;
        path.lineTo(f2, fContentBottom);
        path.lineTo(f2, fContentBottom - (this.fixedIntervalUtil.getYInterval() * this.ecgGain));
        float f3 = (7.0f * f) + fContentLeft;
        path.lineTo(f3, fContentBottom - (this.fixedIntervalUtil.getYInterval() * this.ecgGain));
        path.lineTo(f3, fContentBottom);
        path.lineTo(fContentLeft + (f * 9.0f), fContentBottom);
        canvas.drawPath(path, paint);
    }

    public void drawVerticalLine(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        float[] fArr = {0.0f, 0.0f, 1.0f, 0.0f, getMinInteger(f2), 0.0f};
        this.mLeftAxisTransformer.pointValuesToPixel(fArr);
        float maxPixel = this.fixedIntervalUtil.getMaxPixel(f3, f4, false);
        float fContentWidth = fArr[4] < this.mViewPortHandler.contentRight() ? (this.mViewPortHandler.contentWidth() / (fArr[2] - fArr[0])) + getMinInteger(f) : 0.0f;
        if (f2 > fContentWidth) {
            fContentWidth = f2;
        }
        float[] fArr2 = new float[(getMinInteger(fContentWidth) * 2) + 2];
        for (int i = 0; i <= 2.0f * fContentWidth; i += 2) {
            fArr2[i] = i / 2;
        }
        this.mLeftAxisTransformer.pointValuesToPixel(fArr2);
        for (int minInteger = getMinInteger(f); minInteger <= getMinInteger(fContentWidth); minInteger++) {
            if (minInteger % this.speed == 0.0f) {
                this.linePaint.setColor(this.axisLineColor);
                Paint paint = this.linePaint;
                float f7 = this.axisLineWidth;
                if (f7 < 1.0f) {
                    f7 = 1.0f;
                }
                paint.setStrokeWidth(f7);
                if (this.isNeedFullBackground) {
                    float f8 = fArr2[minInteger * 2];
                    canvas.drawLine(f8, f6 + this.exOffset, f8, this.mViewPortHandler.contentTop(), this.linePaint);
                } else {
                    float f9 = fArr2[minInteger * 2];
                    canvas.drawLine(f9, f6 + this.exOffset, f9, f6 - maxPixel, this.linePaint);
                }
            } else {
                if (minInteger % 5 == 0) {
                    this.linePaint.setColor(this.middleLineColor);
                    Paint paint2 = this.linePaint;
                    float f10 = this.middleLineWidth;
                    if (f10 < 1.0f) {
                        f10 = 1.0f;
                    }
                    paint2.setStrokeWidth(f10);
                } else {
                    this.linePaint.setColor(this.gridLineColor);
                    Paint paint3 = this.linePaint;
                    float f11 = this.gridLineWidth;
                    if (f11 < 1.0f) {
                        f11 = 1.0f;
                    }
                    paint3.setStrokeWidth(f11);
                }
                if (this.isNeedFullBackground) {
                    float f12 = fArr2[minInteger * 2];
                    canvas.drawLine(f12, f6, f12, this.mViewPortHandler.contentTop(), this.linePaint);
                } else {
                    float f13 = fArr2[minInteger * 2];
                    canvas.drawLine(f13, f6, f13, f6 - maxPixel, this.linePaint);
                }
            }
        }
    }

    public int getAxisLineColor() {
        return this.axisLineColor;
    }

    public float getAxisLineWidth() {
        return this.axisLineWidth;
    }

    public EcgLineDataSet getDataSet() {
        return this.dataSet;
    }

    public float getEcgGain() {
        return this.ecgGain;
    }

    public float getExOffset() {
        return this.exOffset;
    }

    public int getGridLineColor() {
        return this.gridLineColor;
    }

    public float getGridLineWidth() {
        return this.gridLineWidth;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public float getHighestVisibleX() {
        return RtlTransformer.highestVisibleX(getTransformer(YAxis.AxisDependency.LEFT), this.mViewPortHandler, this.mXAxis.mAxisMaximum);
    }

    public boolean getIsFullBackgroundEnabled() {
        return this.isNeedFullBackground;
    }

    public int getLabelCount() {
        return this.labelCount;
    }

    public float getLineWidth() {
        return this.lineWidth;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public float getLowestVisibleX() {
        return RtlTransformer.lowestVisibleX(getTransformer(YAxis.AxisDependency.LEFT), this.mViewPortHandler, this.mXAxis.mAxisMinimum);
    }

    public int getMiddleLineColor() {
        return this.middleLineColor;
    }

    public float getMiddleLineWidth() {
        return this.middleLineWidth;
    }

    public int getMinInteger(float f) {
        int i = (int) f;
        return Math.abs(f - ((float) i)) > 0.0f ? i + 1 : i;
    }

    public float getSpeed() {
        return this.speed;
    }

    public GradientColor getTransparentColor() {
        return this.transparentColor;
    }

    public boolean getTransparentEnabled() {
        return this.transparentEnabled;
    }

    public float getTransparentHeight() {
        return this.transparentHeight;
    }

    public float getTransparentWidth() {
        return this.transparentWidth;
    }

    public float getXAxisMaximum() {
        return this.xAxis.getAxisMaximum();
    }

    public float getXAxisMinimum() {
        return this.xAxis.getAxisMinimum();
    }

    @Override // com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mLeftAxisTransformer = new RtlTransformer(this.mViewPortHandler, this);
        this.mRightAxisTransformer = new RtlTransformer(this.mViewPortHandler, this);
        FixedIntervalUtil fixedIntervalUtil = new FixedIntervalUtil(getContext());
        this.fixedIntervalUtil = fixedIntervalUtil;
        this.mRenderer = new EcgLineChartRenderer(fixedIntervalUtil, this, this.mAnimator, this.mViewPortHandler);
        this.mAxisRendererLeft = new YAxisRenderer(this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new YAxisRenderer(this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new EcgXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
    }

    public void isFirstDataSet(boolean z) {
        this.isFirst = z;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        this.path.reset();
        this.mLeftAxisTransformer.pointValuesToPixel(this.pair);
        float maxPixel = this.fixedIntervalUtil.getMaxPixel(this.yAxis.getAxisMinimum(), this.yAxis.getAxisMaximum(), false);
        if (this.isNeedFullBackground) {
            this.path.addRect(this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom() + this.exOffset, Path.Direction.CW);
        } else {
            this.path.addRect(this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentBottom() - maxPixel, this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom() + this.exOffset, Path.Direction.CW);
        }
        canvas.clipPath(this.path);
        drawVerticalLine(canvas, this.xAxis.getAxisMinimum(), this.xAxis.getAxisMaximum(), this.yAxis.getAxisMinimum(), this.yAxis.getAxisMaximum(), this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentBottom());
        drawHorizonLine(canvas, this.xAxis.getAxisMinimum(), this.xAxis.getAxisMaximum(), this.yAxis.getAxisMinimum(), this.yAxis.getAxisMaximum(), this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentBottom());
        if (this.isFirst) {
            drawReferenceLine(canvas);
        }
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float fContentWidth = this.mViewPortHandler.contentWidth();
        float f = this.fixedIntervalUtil.XINTERVAL;
        this.labelCount = (int) (fContentWidth / f);
        if (!this.isSegmented) {
            int i5 = (int) (fContentWidth / f);
            this.labelCount = i5;
            EcgLineChartVisibleXRangeListener ecgLineChartVisibleXRangeListener = this.listener;
            if (ecgLineChartVisibleXRangeListener != null) {
                ecgLineChartVisibleXRangeListener.onVisibleXRangeChanged(i5);
            }
            setVisibleXRangeMaximum(this.labelCount);
            setVisibleXRangeMinimum(this.labelCount);
        }
        if (this.mViewPortHandler.contentHeight() > this.fixedIntervalUtil.getMaxPixel(this.yAxis.getAxisMinimum(), this.yAxis.getAxisMaximum(), false) + this.fixedIntervalUtil.getYInterval()) {
            setTransparentEnabled(false);
        }
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        float f = this.bottomOffset;
        if (f > 0.1f && f < this.mXAxis.getTextSize() + this.mXAxis.getYOffset()) {
            this.bottomOffset = this.mXAxis.getTextSize() + this.mXAxis.getYOffset();
        }
        float minInteger = getMinInteger(this.fixedIntervalUtil.getMaxPixel(this.yAxis.getAxisMinimum(), this.yAxis.getAxisMaximum(), false) + this.bottomOffset + this.topOffset);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), getMinInteger(minInteger));
        }
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void resetViewPortOffsets() {
        this.mCustomViewPortEnabled = false;
        super.resetViewPortOffsets();
    }

    public void setAxisLineColor(int i) {
        this.axisLineColor = i;
    }

    public void setAxisLineWidth(float f) {
        this.axisLineWidth = UIUtil.dip(getContext(), f);
    }

    public void setData(ArrayList<Entry> arrayList) {
        ArrayList<Entry> arrayList2 = (ArrayList) setRealData(arrayList);
        this.realData = arrayList2;
        EcgLineDataSet ecgLineDataSet = new EcgLineDataSet(arrayList2, "");
        this.dataSet = ecgLineDataSet;
        int i = this.lineColor;
        if (i != 0) {
            ecgLineDataSet.setColor(i);
        }
        this.dataSet.setGradientColor(this.lineColorStart, this.lineColorStop);
        this.dataSet.setLineWidth(this.lineWidth);
        this.dataSet.setDrawCircles(false);
        this.dataSet.setDrawValues(false);
        this.dataSet.setCubicIntensity(1.0f);
        this.dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        if (this.isSegmented) {
            this.dataSet.setDrawFilled(false);
            this.dataSet.setLineWidth(this.shareLineWidth);
        } else {
            this.dataSet.setDrawFilled(true);
            this.dataSet.setFillFormatter(new IFillFormatter() { // from class: com.heytap.health.core.widget.charts.EcgLineChart.2
                @Override // com.github.mikephil.charting.formatter.IFillFormatter
                public float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                    return EcgLineChart.this.dataSet.getYMin();
                }
            });
            this.dataSet.setFillDrawable(this.fillDrawable);
        }
        super.setData((EcgLineChart) new LineData(this.dataSet));
        invalidate();
    }

    public void setEcgGain(float f) {
        this.ecgGain = f;
    }

    public void setEcgLineChartVisibleXRangeListener(EcgLineChartVisibleXRangeListener ecgLineChartVisibleXRangeListener) {
        this.listener = ecgLineChartVisibleXRangeListener;
    }

    public void setExOffset(float f) {
        this.exOffset = f;
    }

    public void setFillDrawable(Drawable drawable) {
        EcgLineDataSet ecgLineDataSet = this.dataSet;
        if (ecgLineDataSet != null) {
            ecgLineDataSet.setFillDrawable(drawable);
        } else {
            this.fillDrawable = drawable;
        }
    }

    public void setGradientColor(int i, int i2) {
        EcgLineDataSet ecgLineDataSet = this.dataSet;
        if (ecgLineDataSet != null) {
            ecgLineDataSet.setGradientColor(i, i2);
        } else {
            this.lineColorStart = i;
            this.lineColorStop = i2;
        }
    }

    public void setGridLineColor(int i) {
        this.gridLineColor = i;
    }

    public void setGridLineWidth(float f) {
        this.gridLineWidth = UIUtil.dip(getContext(), f);
    }

    public void setIsFullBackgroundEnabled(boolean z) {
        this.isNeedFullBackground = z;
    }

    public void setLabelCount(int i) {
        this.labelCount = i;
    }

    public void setLineColor(int i) {
        EcgLineDataSet ecgLineDataSet = this.dataSet;
        if (ecgLineDataSet != null) {
            ecgLineDataSet.setColor(i);
        } else {
            this.lineColor = i;
        }
    }

    public void setLineWidth(float f) {
        EcgLineDataSet ecgLineDataSet = this.dataSet;
        if (ecgLineDataSet != null) {
            ecgLineDataSet.setLineWidth(UIUtil.dip(getContext(), f));
        } else {
            this.lineWidth = UIUtil.dip(getContext(), f);
        }
    }

    public void setMiddleLineColor(int i) {
        this.middleLineColor = i;
    }

    public void setMiddleLineWidth(float f) {
        this.middleLineWidth = UIUtil.dip(getContext(), f);
    }

    public void setOffsets(float f, float f2, float f3, float f4) {
        if (f > 0.1d) {
            this.leftOffset = f;
        }
        if (f2 > 0.1d) {
            this.rightOffset = f2;
        }
        if (f3 > 0.1d) {
            this.bottomOffset = f3;
        }
        if (f4 > 0.1d) {
            this.topOffset = f4;
        }
    }

    public List<Entry> setRealData(ArrayList<Entry> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.size();
            arrayList2.add(new Entry(arrayList.get(i).getX() > this.xAxis.getAxisMaximum() / this.speed ? this.xAxis.getAxisMaximum() : arrayList.get(i).getX() * this.speed, arrayList.get(i).getY() > this.yAxis.getAxisMaximum() / this.ecgGain ? this.yAxis.getAxisMaximum() + 0.2f : arrayList.get(i).getY() < this.yAxis.getAxisMinimum() / this.ecgGain ? this.yAxis.getAxisMinimum() - 0.2f : arrayList.get(i).getY() * this.ecgGain));
        }
        return arrayList2;
    }

    public void setReferenceLineColor(int i) {
        this.referenceLineColor = i;
    }

    public void setReferenceLineWidth(float f) {
        this.referenceLineWidth = f;
    }

    public void setShareLineWidth(float f) {
        if (this.isSegmented) {
            EcgLineDataSet ecgLineDataSet = this.dataSet;
            if (ecgLineDataSet != null) {
                ecgLineDataSet.setLineWidth(UIUtil.dip(getContext(), f));
            } else {
                this.shareLineWidth = UIUtil.dip(getContext(), f);
            }
        }
    }

    public void setSpeed(float f) {
        this.speed = f;
        ((EcgXAxisRenderer) this.mXAxisRenderer).setGranularity(f);
        setXAxisMinimum(this.xMin);
        setXAxisMaximum(this.xMax);
        invalidate();
    }

    public void setStyle(boolean z) {
        this.isSegmented = z;
        if (!z) {
            setDragEnabled(true);
            return;
        }
        setDragEnabled(false);
        Context context = getContext();
        int i = R$color.lib_core_charts_ecg_share_axis_middle_line;
        setAxisLineColor(ContextCompat.getColor(context, i));
        setGridLineColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_share_grid_line));
        setMiddleLineColor(ContextCompat.getColor(getContext(), i));
    }

    public void setTransparentColor(int i, int i2) {
        this.transparentColor = new GradientColor(i, i2);
    }

    public void setTransparentEnabled(boolean z) {
        this.transparentEnabled = z;
        invalidate();
    }

    public void setTransparentHeight(float f) {
        this.transparentHeight = f;
    }

    public void setTransparentWidth(float f) {
        this.transparentWidth = f;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setViewPortOffsets(float f, float f2, float f3, float f4) {
        this.mCustomViewPortEnabled = true;
        super.setViewPortOffsets(f, f2, f3, f4);
    }

    public void setXAxisMaximum(float f) {
        this.xAxis.setAxisMaximum(this.speed * f);
        this.xMax = f;
    }

    public void setXAxisMinimum(float f) {
        this.xAxis.setAxisMinimum(this.speed * f);
        this.xMin = f;
    }

    public void setXAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.xAxisValueFormatter = axisValueFormatter;
    }

    public void setYAxisMaximum(float f) {
        this.yAxis.setAxisMaximum(f * this.ecgGain);
    }

    public void setYAxisMinimum(float f) {
        this.yAxis.setAxisMinimum(f * this.ecgGain);
    }

    public List<Entry> transYFromMillToValue(ArrayList<Entry> arrayList, float f) {
        float maxPixel = this.fixedIntervalUtil.getMaxPixel(this.yAxis.getAxisMaximum(), this.yAxis.getAxisMinimum(), false) / f;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(new Entry(arrayList.get(i).getX(), arrayList.get(i).getY() * maxPixel));
        }
        return arrayList2;
    }

    public EcgLineChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gridLineWidth = UIUtil.dip(getContext(), 0.3f);
        this.gridLineColor = ContextCompat.getColor(getContext(), R$color.lib_chart_ecg_grid_line);
        this.axisLineWidth = UIUtil.dip(getContext(), 0.7f);
        Context context2 = getContext();
        int i = R$color.lib_chart_ecg_axis_middle_line;
        this.axisLineColor = ContextCompat.getColor(context2, i);
        this.middleLineWidth = UIUtil.dip(getContext(), 0.3f);
        this.middleLineColor = ContextCompat.getColor(getContext(), i);
        this.lineWidth = UIUtil.dip(getContext(), 1.5f);
        this.lineColorStart = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_data_start);
        this.lineColorStop = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_data_stop);
        this.shareLineWidth = UIUtil.dip(getContext(), 1.0f);
        this.referenceLineWidth = UIUtil.dip(getContext(), 1.3f);
        this.referenceLineColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_reference_line_color);
        this.transparentWidth = 0.0f;
        this.transparentHeight = 0.0f;
        this.speed = 25.0f;
        this.ecgGain = 10.0f;
        this.exOffset = 8.6f;
        this.labelCount = 0;
        this.fillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_ecg_line_chart_fill);
        this.realData = new ArrayList<>();
        this.isNeedOffsets = true;
        this.isSegmented = false;
        this.isFirst = false;
        this.path = new Path();
        this.transparentEnabled = true;
        this.isNeedFullBackground = false;
        this.leftOffset = 0.1f;
        this.rightOffset = 0.1f;
        this.topOffset = 0.1f;
        this.bottomOffset = 0.1f;
        this.xMin = 0.0f;
        this.xMax = 0.0f;
        this.mCustomViewPortEnabled = false;
        this.mOffsetsBuffer = new RectF();
        this.linePaint = new Paint();
        config();
    }

    public EcgLineChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.gridLineWidth = UIUtil.dip(getContext(), 0.3f);
        this.gridLineColor = ContextCompat.getColor(getContext(), R$color.lib_chart_ecg_grid_line);
        this.axisLineWidth = UIUtil.dip(getContext(), 0.7f);
        Context context2 = getContext();
        int i2 = R$color.lib_chart_ecg_axis_middle_line;
        this.axisLineColor = ContextCompat.getColor(context2, i2);
        this.middleLineWidth = UIUtil.dip(getContext(), 0.3f);
        this.middleLineColor = ContextCompat.getColor(getContext(), i2);
        this.lineWidth = UIUtil.dip(getContext(), 1.5f);
        this.lineColorStart = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_data_start);
        this.lineColorStop = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_data_stop);
        this.shareLineWidth = UIUtil.dip(getContext(), 1.0f);
        this.referenceLineWidth = UIUtil.dip(getContext(), 1.3f);
        this.referenceLineColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_ecg_reference_line_color);
        this.transparentWidth = 0.0f;
        this.transparentHeight = 0.0f;
        this.speed = 25.0f;
        this.ecgGain = 10.0f;
        this.exOffset = 8.6f;
        this.labelCount = 0;
        this.fillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_ecg_line_chart_fill);
        this.realData = new ArrayList<>();
        this.isNeedOffsets = true;
        this.isSegmented = false;
        this.isFirst = false;
        this.path = new Path();
        this.transparentEnabled = true;
        this.isNeedFullBackground = false;
        this.leftOffset = 0.1f;
        this.rightOffset = 0.1f;
        this.topOffset = 0.1f;
        this.bottomOffset = 0.1f;
        this.xMin = 0.0f;
        this.xMax = 0.0f;
        this.mCustomViewPortEnabled = false;
        this.mOffsetsBuffer = new RectF();
        this.linePaint = new Paint();
        config();
    }
}
