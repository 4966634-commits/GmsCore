package com.heytap.health.core.widget.charts;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.IMarker;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.jobs.AnimatedViewPortJob;
import com.github.mikephil.charting.jobs.MoveViewJob;
import com.github.mikephil.charting.jobs.ViewPortJob;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.markerview.BaseMarkerView;
import com.heytap.health.core.widget.charts.job.AnimatedVerticalViewJob;
import com.heytap.health.core.widget.charts.leak.ChartMemoryLeakFixer;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gua;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class ControllableOffsetCombinedChart extends CombinedChart implements LifecycleEventObserver {
    private static final String TAG = "ControllableOffsetCombinedChart";
    private boolean allEnabled;
    private float barWidth;
    private boolean bottomEnabled;
    protected float bottomMinOffset;
    protected float bottomOffset;
    private boolean isDestroy;
    private float lastOffsetX;
    private boolean leftEnabled;
    protected float leftMinOffset;
    protected float leftOffset;
    private boolean mCustomViewPortEnabled;
    private String mNoDataText;
    private RectF mOffsetsBuffer;
    private TextPaint noDataTextPaint;
    protected LifecycleOwner owner;
    private boolean rightEnabled;
    protected float rightMinOffset;
    protected float rightOffset;
    private boolean skipBarWidthOffset;
    private StaticLayout staticLayout;
    private boolean topEnabled;
    protected float topMinOffset;
    protected float topOffset;

    public ControllableOffsetCombinedChart(Context context) {
        super(context);
        this.leftOffset = 0.0f;
        this.rightOffset = 0.0f;
        this.topOffset = 0.0f;
        this.bottomOffset = 0.0f;
        this.leftMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.rightMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.topMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.bottomMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.leftEnabled = false;
        this.topEnabled = false;
        this.rightEnabled = false;
        this.bottomEnabled = false;
        this.allEnabled = false;
        this.barWidth = 0.0f;
        this.mNoDataText = "No chart data available.";
        this.lastOffsetX = 0.0f;
        this.mCustomViewPortEnabled = false;
        this.mOffsetsBuffer = new RectF();
        this.skipBarWidthOffset = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(ValueAnimator valueAnimator) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    @Override // com.github.mikephil.charting.charts.Chart
    public void addViewportJob(Runnable runnable) {
        if (runnable instanceof ViewPortJob) {
            this.lastOffsetX = ((ViewPortJob) runnable).getXValue();
            f2b.c(TAG, "addViewportJob XValue:" + this.lastOffsetX);
        }
        super.addViewportJob(runnable);
    }

    public void animateWaveY() {
        if (!(getAnimator() instanceof CustomChartAnimator)) {
            animateY(AnimatorUtil.getDetailAnimateDur());
        } else {
            ((CustomChartAnimator) getAnimator()).animateWaveY(AnimatorUtil.getDetailAnimateDur(), AnimatorUtil.getVisibleEntryCount(this, Float.valueOf(getLowestVisibleX()), Float.valueOf(getHighestVisibleX()), Boolean.TRUE));
        }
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
                float yOffset = r8.mLabelRotatedHeight + this.mXAxis.getYOffset();
                if (this.mXAxis.getPosition() == XAxis.XAxisPosition.BOTTOM) {
                    f2 += yOffset;
                } else if (this.mXAxis.getPosition() == XAxis.XAxisPosition.TOP) {
                    f += yOffset;
                } else if (this.mXAxis.getPosition() == XAxis.XAxisPosition.BOTH_SIDED) {
                    f2 += yOffset;
                    f += yOffset;
                }
            }
            this.mRightAxisTransformer.pointValuesToPixel(new float[]{0.0f, 0.0f, getBarWidth() / 2.0f, 0.0f});
            float fConvertPixelsToDp = this.skipBarWidthOffset ? 0.0f : Utils.convertPixelsToDp(Math.round(r9[2] - r9[0]));
            RtlTransformer.restrainViewPort(this, this.mViewPortHandler, this.allEnabled, this.leftEnabled ? Utils.convertDpToPixel(this.leftOffset - fConvertPixelsToDp) : getExtraLeftOffset() + requiredWidthSpace, this.topEnabled ? Utils.convertDpToPixel(this.topOffset) : getExtraTopOffset() + f, this.rightEnabled ? Utils.convertDpToPixel(this.rightOffset - fConvertPixelsToDp) : getExtraRightOffset() + requiredWidthSpace2, this.bottomEnabled ? Utils.convertDpToPixel(this.bottomOffset) : f2 + getExtraBottomOffset(), this.leftMinOffset, this.topMinOffset, this.rightMinOffset, this.bottomMinOffset);
        }
        prepareOffsetMatrix();
        prepareValuePxMatrix();
        ViewPortHandler viewPortHandler = this.mViewPortHandler;
        viewPortHandler.limitTransAndScale(viewPortHandler.getMatrixTouch(), this.mViewPortHandler.getContentRect());
    }

    public void customOffsetsEnabled(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z) {
            this.leftMinOffset = 0.0f;
            this.leftEnabled = true;
        }
        if (z3) {
            this.rightMinOffset = 0.0f;
            this.rightEnabled = true;
        }
        if (z4) {
            this.bottomMinOffset = 0.0f;
            this.bottomEnabled = true;
        }
        if (z2) {
            this.topMinOffset = 0.0f;
            this.topEnabled = true;
        }
    }

    public void doAnimateMarker(Canvas canvas, float f, float f2) {
        float markerAlpha = ((CustomChartAnimator) this.mAnimator).getMarkerAlpha();
        f2b.o(CustomChartAnimator.TAG, "drawMarkers alpha:" + markerAlpha);
        if (!((CustomChartAnimator) this.mAnimator).getNeedAnimate()) {
            markerAlpha = 1.0f;
        }
        ((BaseMarkerView) this.mMarker).animateAlpha(canvas, markerAlpha, f, f2);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.github.mikephil.charting.interfaces.datasets.IDataSet] */
    @Override // com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.Chart
    public void drawMarkers(Canvas canvas) {
        if (this.mMarker == null || !isDrawMarkersEnabled() || !valuesToHighlight()) {
            return;
        }
        int i = 0;
        while (true) {
            Highlight[] highlightArr = this.mIndicesToHighlight;
            if (i >= highlightArr.length) {
                return;
            }
            Highlight highlight = highlightArr[i];
            ?? dataSetByIndex = ((CombinedData) this.mData).getDataSetByIndex(highlight.getDataSetIndex());
            Entry entryForHighlight = ((CombinedData) this.mData).getEntryForHighlight(this.mIndicesToHighlight[i]);
            int entryIndex = dataSetByIndex.getEntryIndex(entryForHighlight);
            if (entryForHighlight != null && entryIndex <= dataSetByIndex.getEntryCount() * this.mAnimator.getPhaseX()) {
                float[] markerPosition = getMarkerPosition(highlight);
                if (this.mViewPortHandler.isInBounds(markerPosition[0], markerPosition[1])) {
                    this.mMarker.refreshContent(entryForHighlight, highlight);
                    IMarker iMarker = this.mMarker;
                    if ((iMarker instanceof BaseMarkerView) && (this.mAnimator instanceof CustomChartAnimator)) {
                        doAnimateMarker(canvas, markerPosition[0], markerPosition[1]);
                    } else {
                        iMarker.draw(canvas, markerPosition[0], markerPosition[1]);
                    }
                }
            }
            i++;
        }
    }

    public void enableSkipBarWidthOffset() {
        this.skipBarWidthOffset = true;
    }

    public float getBarWidth() {
        return this.barWidth;
    }

    public boolean getBottomEnabled() {
        return this.bottomEnabled;
    }

    public float getBottomMinOffset() {
        return this.bottomMinOffset;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public float getHighestVisibleX() {
        return RtlTransformer.highestVisibleX(getTransformer(YAxis.AxisDependency.LEFT), this.mViewPortHandler, this.mXAxis.mAxisMaximum);
    }

    public boolean getLeftEnabled() {
        return this.leftEnabled;
    }

    public float getLeftMinOffset() {
        return this.leftMinOffset;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public float getLowestVisibleX() {
        return RtlTransformer.lowestVisibleX(getTransformer(YAxis.AxisDependency.LEFT), this.mViewPortHandler, this.mXAxis.mAxisMinimum);
    }

    public boolean getRightEnabled() {
        return this.rightEnabled;
    }

    public float getRightMinOffset() {
        return this.rightMinOffset;
    }

    public boolean getTopEnabled() {
        return this.topEnabled;
    }

    public float getTopMinOffset() {
        return this.topMinOffset;
    }

    @Override // com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mLeftAxisTransformer = new RtlTransformer(this.mViewPortHandler, this);
        this.mRightAxisTransformer = new RtlTransformer(this.mViewPortHandler, this);
        this.mAxisRendererLeft = new YAxisRenderer(this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new YAxisRenderer(this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new XAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        this.mAnimator = new CustomChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.r74
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.lambda$init$0(valueAnimator);
            }
        });
        initLifecycle();
    }

    public void initLifecycle() {
        if (getContext() instanceof Activity) {
            this.owner = (LifecycleOwner) ((Activity) getContext());
        }
        LifecycleOwner lifecycleOwner = this.owner;
        if (lifecycleOwner != null) {
            gua.b(lifecycleOwner.getLifecycle(), this);
        }
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.isDestroy) {
            return;
        }
        super.invalidate();
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void moveViewTo(float f, float f2, YAxis.AxisDependency axisDependency) {
        if (!RtlTransformer.isRtl((View) this)) {
            super.moveViewTo(f, f2, axisDependency);
            return;
        }
        this.lastOffsetX = f;
        addViewportJob(RtlTransformer.centerViewPortJob(this.mViewPortHandler, getTransformer(axisDependency), this, f, f2 + ((getAxisRange(axisDependency) / this.mViewPortHandler.getScaleY()) / 2.0f)));
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void moveViewToX(float f) {
        f2b.o(TAG, "moveViewToX :" + f);
        this.lastOffsetX = f;
        if (RtlTransformer.isRtl((View) this)) {
            addViewportJob(RtlTransformer.centerViewPortJob(this.mViewPortHandler, getTransformer(YAxis.AxisDependency.LEFT), this, f, 0.0f));
        } else {
            super.moveViewToX(f);
        }
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void notifyDataSetChanged() {
        if (this.isDestroy) {
            return;
        }
        if (this.mData == 0) {
            if (this.mLogEnabled) {
                Log.i(Chart.LOG_TAG, "Preparing... DATA NOT SET.");
                return;
            }
            return;
        }
        if (this.mLogEnabled) {
            Log.i(Chart.LOG_TAG, "Preparing...");
        }
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer != null) {
            dataRenderer.initBuffers();
        }
        calcMinMax();
        YAxisRenderer yAxisRenderer = this.mAxisRendererLeft;
        YAxis yAxis = this.mAxisLeft;
        yAxisRenderer.computeAxis(yAxis.mAxisMinimum, yAxis.mAxisMaximum, yAxis.isInverted());
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererRight;
        YAxis yAxis2 = this.mAxisRight;
        yAxisRenderer2.computeAxis(yAxis2.mAxisMinimum, yAxis2.mAxisMaximum, yAxis2.isInverted());
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        XAxis xAxis = this.mXAxis;
        xAxisRenderer.computeAxis(xAxis.mAxisMinimum, xAxis.mAxisMaximum, false);
        Legend legend = this.mLegend;
        if (legend != null && legend.isEnabled()) {
            this.mLegendRenderer.computeLegend(this.mData);
        }
        calculateOffsets();
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mData != 0 || TextUtils.isEmpty(this.mNoDataText) || this.staticLayout == null || this.noDataTextPaint == null) {
            super.onDraw(canvas);
            return;
        }
        MPPointF center = getCenter();
        Paint.FontMetrics fontMetrics = this.noDataTextPaint.getFontMetrics();
        float f = fontMetrics.bottom - fontMetrics.top;
        canvas.save();
        canvas.translate(center.x, center.y - f);
        this.staticLayout.draw(canvas);
        canvas.restore();
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            f2b.o(TAG, "lastOffsetX:" + this.lastOffsetX);
            if (RtlTransformer.isRtl((View) this)) {
                RtlTransformer.centerViewPort(this.mViewPortHandler, getTransformer(YAxis.AxisDependency.RIGHT), this, this.lastOffsetX, 0.0f);
                return;
            }
            float[] fArr = {this.lastOffsetX, 0.0f};
            getTransformer(YAxis.AxisDependency.RIGHT).pointValuesToPixel(fArr);
            this.mViewPortHandler.centerViewPort(fArr, this);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        LifecycleOwner lifecycleOwner2 = this.owner;
        if (lifecycleOwner2 != null && lifecycleOwner2.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            this.isDestroy = true;
            recycleJobs();
            if (this.staticLayout != null) {
                this.staticLayout = null;
            }
        }
    }

    public void recycleJobs() {
        ChartMemoryLeakFixer.resetViewJobPool();
        Iterator<Runnable> it = getJobs().iterator();
        while (it.hasNext()) {
            Runnable next = it.next();
            if (next instanceof AnimatedViewPortJob) {
                ((AnimatedViewPortJob) next).recycleSelf();
            } else if (next instanceof AnimatedVerticalViewJob) {
                ((AnimatedVerticalViewJob) next).recycleSelf();
            } else if (next instanceof MoveViewJob) {
                MoveViewJob.recycleInstance((MoveViewJob) next);
            }
        }
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void resetViewPortOffsets() {
        this.mCustomViewPortEnabled = false;
        super.resetViewPortOffsets();
    }

    public void setBarWidth(float f) {
        this.barWidth = f;
    }

    public void setBottomOffset(float f) {
        this.bottomOffset = f;
    }

    public void setGridLineEndPos(BaseYAxisRenderer.LinePosition linePosition, float f) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setLineEndPos(linePosition, f);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer2).setLineEndPos(linePosition, f);
        }
    }

    public void setGridLineStartPos(BaseYAxisRenderer.LinePosition linePosition, float f) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setLineStartPos(linePosition, f);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer2).setLineStartPos(linePosition, f);
        }
    }

    public void setLeftOffset(float f) {
        this.leftOffset = f;
    }

    public void setLeftYAxisValueOffsets(float f, float f2) {
        if (getRendererLeftYAxis() instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) getRendererLeftYAxis()).setFirstLastLabelOffsets(f, f2);
        }
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setMinOffset(float f) {
        this.leftMinOffset = 0.0f;
        this.rightMinOffset = 0.0f;
        this.topMinOffset = 0.0f;
        this.bottomMinOffset = 0.0f;
    }

    public void setNoDataText(String str, int i, int i2) {
        this.mNoDataText = str;
        TextPaint textPaint = new TextPaint(this.mInfoPaint);
        this.noDataTextPaint = textPaint;
        textPaint.setColor(i2);
        String str2 = this.mNoDataText;
        this.staticLayout = StaticLayout.Builder.obtain(str2, 0, str2.length(), this.noDataTextPaint, (int) Utils.convertDpToPixel(i)).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
    }

    public void setOffsets(float f, float f2, float f3, float f4) {
        this.bottomOffset = f4;
        this.leftOffset = f;
        this.rightOffset = f3;
        this.topOffset = f2;
    }

    public void setRightOffset(float f) {
        this.rightOffset = f;
    }

    public void setRightYAxisValueOffsets(float f, float f2) {
        if (getRendererRightYAxis() instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) getRendererRightYAxis()).setFirstLastLabelOffsets(f, f2);
        }
    }

    public void setTopOffset(float f) {
        this.topOffset = f;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setViewPortOffsets(float f, float f2, float f3, float f4) {
        this.mCustomViewPortEnabled = true;
        super.setViewPortOffsets(f, f2, f3, f4);
    }

    public void setYAxisLeftValues(float[] fArr) {
        if (getRendererLeftYAxis() instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) getRendererLeftYAxis()).setYAxisValues(fArr, false);
        }
    }

    public void setYAxisRightValues(float[] fArr) {
        if (getRendererRightYAxis() instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) getRendererRightYAxis()).setYAxisValues(fArr, false);
        }
    }

    public void setYAxisRightValues(float[] fArr, boolean z) {
        if (getRendererRightYAxis() instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) getRendererRightYAxis()).setYAxisValues(fArr, z);
        }
    }

    public void animateWaveY(@Nullable Float f, @Nullable Float f2) {
        if (getAnimator() instanceof CustomChartAnimator) {
            ((CustomChartAnimator) getAnimator()).animateWaveY(AnimatorUtil.getDetailAnimateDur(), AnimatorUtil.getVisibleEntryCount(this, f, f2, Boolean.TRUE));
        } else {
            animateY(AnimatorUtil.getDetailAnimateDur());
        }
    }

    public void initLifecycle(@NonNull Fragment fragment) {
        this.owner = fragment;
        if (fragment != null) {
            gua.b(fragment.getLifecycle(), this);
        }
    }

    public void customOffsetsEnabled(boolean z) {
        this.allEnabled = z;
        if (z) {
            this.leftEnabled = true;
            this.rightEnabled = true;
            this.bottomEnabled = true;
            this.topEnabled = true;
            this.leftMinOffset = 0.0f;
            this.rightMinOffset = 0.0f;
            this.bottomMinOffset = 0.0f;
            this.topMinOffset = 0.0f;
        }
    }

    public void animateWaveY(int i) {
        if (getAnimator() instanceof CustomChartAnimator) {
            ((CustomChartAnimator) getAnimator()).animateWaveY(AnimatorUtil.getDetailAnimateDur(), i);
        } else {
            animateY(AnimatorUtil.getDetailAnimateDur());
        }
    }

    public ControllableOffsetCombinedChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.leftOffset = 0.0f;
        this.rightOffset = 0.0f;
        this.topOffset = 0.0f;
        this.bottomOffset = 0.0f;
        this.leftMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.rightMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.topMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.bottomMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.leftEnabled = false;
        this.topEnabled = false;
        this.rightEnabled = false;
        this.bottomEnabled = false;
        this.allEnabled = false;
        this.barWidth = 0.0f;
        this.mNoDataText = "No chart data available.";
        this.lastOffsetX = 0.0f;
        this.mCustomViewPortEnabled = false;
        this.mOffsetsBuffer = new RectF();
        this.skipBarWidthOffset = false;
    }

    public ControllableOffsetCombinedChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.leftOffset = 0.0f;
        this.rightOffset = 0.0f;
        this.topOffset = 0.0f;
        this.bottomOffset = 0.0f;
        this.leftMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.rightMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.topMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.bottomMinOffset = Utils.convertDpToPixel(getMinOffset());
        this.leftEnabled = false;
        this.topEnabled = false;
        this.rightEnabled = false;
        this.bottomEnabled = false;
        this.allEnabled = false;
        this.barWidth = 0.0f;
        this.mNoDataText = "No chart data available.";
        this.lastOffsetX = 0.0f;
        this.mCustomViewPortEnabled = false;
        this.mOffsetsBuffer = new RectF();
        this.skipBarWidthOffset = false;
    }
}
