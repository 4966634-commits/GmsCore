package com.heytap.health.core.widget.charts.listener;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.jobs.AnimatedMoveViewJob;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.SleepBarChart;
import com.heytap.health.core.widget.charts.SleepDailyChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthCandleStickChartRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepDailyChartRenderer;
import com.heytap.health.core.widget.charts.utils.AngleUtil;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class HealthBarChartAutoScrollTouchListener extends ChartTouchListener<BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>>> {
    protected static final int DRAG_MARKER = 10;
    private final int MinimumFlingPageVelocity;
    private final int SCROLL_DIRECTION_LEFT;
    private final int SCROLL_DIRECTION_RIGHT;
    private final String TAG;
    private boolean canVibrate;
    private HealthChartInterceptListener chartInterceptListener;
    private boolean firstMove;
    private IDataSet mClosestDataSetToTouch;
    private MPPointF mDecelerationCurrentPoint;
    private long mDecelerationLastTime;
    private MPPointF mDecelerationVelocity;
    private float mDragTriggerDist;
    private boolean mDragging;
    private Matrix mMatrix;
    private float mMinScalePointerDistance;
    private float mSavedDist;
    private Matrix mSavedMatrix;
    private float mSavedXDist;
    private float mSavedYDist;
    private ChartScrollState mState;
    private MPPointF mTouchPointCenter;
    private int mTouchSlop;
    private MPPointF mTouchStartPoint;
    private VelocityTracker mVelocityTracker;
    private Vibrator mVibrator;
    private ViewConfiguration mViewConfiguration;
    private int scrollDirection;

    public class AnimatedMoveIdleViewJob extends AnimatedMoveViewJob {
        public AnimatedMoveIdleViewJob(ViewPortHandler viewPortHandler, float f, float f2, Transformer transformer, View view, float f3, float f4, long j) {
            super(viewPortHandler, f, f2, transformer, view, f3, f4, j);
        }

        @Override // com.github.mikephil.charting.jobs.AnimatedViewPortJob, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            f2b.c("HealthBarChartAutoScrollTouchListener", "onAnimationEnd---getDuration: " + animator.getDuration());
            OnChartGestureListener onChartGestureListener = ((BarLineChartBase) ((ChartTouchListener) HealthBarChartAutoScrollTouchListener.this).mChart).getOnChartGestureListener();
            if (onChartGestureListener instanceof SimpleChartGestureListener) {
                ((SimpleChartGestureListener) onChartGestureListener).onScrollStateChanged(ChartScrollState.IDLE);
            }
        }
    }

    public HealthBarChartAutoScrollTouchListener(BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f) {
        this(barLineChartBase, matrix, f, null);
    }

    private void adjustStopPosition(long j) {
        float fWidth;
        f2b.c("HealthBarChartAutoScrollTouchListener", "adjustStopPosition");
        float fWidth2 = ((BarLineChartBase) this.mChart).getViewPortHandler().getContentRect().width();
        try {
            T t = this.mChart;
            if ((t instanceof SleepBarChart) || (t instanceof HealthTimeXBarChart)) {
                fWidth = ((BaseBarChartRenderer) ((BarLineChartBase) t).getRenderer()).getBarRect().width();
            } else if (t instanceof SleepDailyChart) {
                fWidth = ((SleepDailyChartRenderer) ((BarLineChartBase) t).getRenderer()).getBarRect().width();
            } else if (!(t instanceof HeartRateBarChart)) {
                return;
            } else {
                fWidth = ((HealthCandleStickChartRenderer) ((BarLineChartBase) t).getRenderer()).getBarWidth();
            }
            float f = fWidth2 - fWidth;
            float fAbs = Math.abs(((BarLineChartBase) this.mChart).getViewPortHandler().getTransX());
            float visibleXRange = f / ((int) ((BarLineChartBase) this.mChart).getVisibleXRange());
            f2b.c("HealthBarChartAutoScrollTouchListener", "width: " + f + ", transX: " + fAbs + ",singleWidth: " + visibleXRange);
            int i = (int) (fAbs % visibleXRange);
            int i2 = (int) (fAbs / visibleXRange);
            if (i > visibleXRange / 2.0f) {
                i2++;
            }
            f2b.c("HealthBarChartAutoScrollTouchListener", "offsetX: " + i + ", count: " + i2);
            ((BarLineChartBase) this.mChart).moveViewToAnimated((float) ((int) (((float) i2) + ((BarLineChartBase) this.mChart).getXAxis().getAxisMinimum())), 0.0f, YAxis.AxisDependency.LEFT, j);
        } catch (Exception unused) {
        }
    }

    private boolean computeAngle(float f, float f2) {
        if (AngleUtil.computeAngle(Math.abs(f * 10.0f), Math.abs(f2 * 10.0f)) >= 20) {
            return false;
        }
        ((BarLineChartBase) this.mChart).getParent().requestDisallowInterceptTouchEvent(false);
        this.mTouchMode = 0;
        adjustStopPosition(0L);
        HealthChartInterceptListener healthChartInterceptListener = this.chartInterceptListener;
        if (healthChartInterceptListener == null) {
            return true;
        }
        healthChartInterceptListener.onVerticalIntercept();
        return true;
    }

    private static float getXDist(MotionEvent motionEvent) {
        return Math.abs(motionEvent.getX(0) - motionEvent.getX(1));
    }

    private static float getYDist(MotionEvent motionEvent) {
        return Math.abs(motionEvent.getY(0) - motionEvent.getY(1));
    }

    private boolean inverted() {
        if (this.mClosestDataSetToTouch == null && ((BarLineChartBase) this.mChart).isAnyAxisInverted()) {
            return true;
        }
        IDataSet iDataSet = this.mClosestDataSetToTouch;
        return iDataSet != null && ((BarLineChartBase) this.mChart).isInverted(iDataSet.getAxisDependency());
    }

    private static void midPoint(MPPointF mPPointF, MotionEvent motionEvent) {
        float x = motionEvent.getX(0) + motionEvent.getX(1);
        float y = motionEvent.getY(0) + motionEvent.getY(1);
        mPPointF.x = x / 2.0f;
        mPPointF.y = y / 2.0f;
    }

    private void moveViewToAnimated(float f, float f2, YAxis.AxisDependency axisDependency, long j) {
        float f3 = axisDependency == YAxis.AxisDependency.LEFT ? ((BarLineChartBase) this.mChart).getAxisLeft().mAxisRange : ((BarLineChartBase) this.mChart).getAxisRight().mAxisRange;
        T t = this.mChart;
        MPPointD valuesByTouchPoint = ((BarLineChartBase) t).getValuesByTouchPoint(((BarLineChartBase) t).getViewPortHandler().contentLeft(), ((BarLineChartBase) this.mChart).getViewPortHandler().contentTop(), axisDependency);
        ((BarLineChartBase) this.mChart).addViewportJob(new AnimatedMoveIdleViewJob(((BarLineChartBase) this.mChart).getViewPortHandler(), RtlTransformer.isRtl((View) this.mChart) ? ((BarLineChartBase) this.mChart).getVisibleXRange() + f : f, ((f3 / ((BarLineChartBase) this.mChart).getViewPortHandler().getScaleY()) / 2.0f) + f2, ((BarLineChartBase) this.mChart).getTransformer(axisDependency), this.mChart, (float) valuesByTouchPoint.x, (float) valuesByTouchPoint.y, j));
        MPPointD.recycleInstance(valuesByTouchPoint);
    }

    private void performDrag(MotionEvent motionEvent, float f, float f2) {
        this.mLastGesture = ChartTouchListener.ChartGesture.DRAG;
        this.mMatrix.set(this.mSavedMatrix);
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        if (inverted()) {
            if (this.mChart instanceof HorizontalBarChart) {
                f = -f;
            } else {
                f2 = -f2;
            }
        }
        this.mMatrix.postTranslate(f, f2);
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartTranslate(motionEvent, f, f2);
        }
    }

    private void performHighlightDrag(MotionEvent motionEvent) {
        Highlight highlightByTouchPoint;
        T t = this.mChart;
        if (t == 0) {
            return;
        }
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) t).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartSingleTapped(motionEvent);
        }
        if ((!((BarLineChartBase) this.mChart).isHighlightPerTapEnabled() && !((BarLineChartBase) this.mChart).isHighlightPerDragEnabled()) || (highlightByTouchPoint = ((BarLineChartBase) this.mChart).getHighlightByTouchPoint(motionEvent.getX(), motionEvent.getY())) == null || highlightByTouchPoint.equalTo(this.mLastHighlighted) || filterPerformHighlight(highlightByTouchPoint)) {
            return;
        }
        this.mLastHighlighted = highlightByTouchPoint;
        ((BarLineChartBase) this.mChart).highlightValue(highlightByTouchPoint, true);
        if (this.mTouchMode == 10) {
            vibrate();
        }
    }

    private void performZoom(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() >= 2) {
            OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
            float fSpacing = spacing(motionEvent);
            if (fSpacing > this.mMinScalePointerDistance) {
                MPPointF mPPointF = this.mTouchPointCenter;
                MPPointF trans = getTrans(mPPointF.x, mPPointF.y);
                ViewPortHandler viewPortHandler = ((BarLineChartBase) this.mChart).getViewPortHandler();
                int i = this.mTouchMode;
                if (i == 4) {
                    this.mLastGesture = ChartTouchListener.ChartGesture.PINCH_ZOOM;
                    float f = fSpacing / this.mSavedDist;
                    boolean z = f < 1.0f;
                    boolean zCanZoomOutMoreX = z ? viewPortHandler.canZoomOutMoreX() : viewPortHandler.canZoomInMoreX();
                    boolean zCanZoomOutMoreY = z ? viewPortHandler.canZoomOutMoreY() : viewPortHandler.canZoomInMoreY();
                    float f2 = ((BarLineChartBase) this.mChart).isScaleXEnabled() ? f : 1.0f;
                    float f3 = ((BarLineChartBase) this.mChart).isScaleYEnabled() ? f : 1.0f;
                    if (zCanZoomOutMoreY || zCanZoomOutMoreX) {
                        this.mMatrix.set(this.mSavedMatrix);
                        this.mMatrix.postScale(f2, f3, trans.x, trans.y);
                        if (onChartGestureListener != null) {
                            onChartGestureListener.onChartScale(motionEvent, f2, f3);
                        }
                    }
                } else if (i == 2 && ((BarLineChartBase) this.mChart).isScaleXEnabled()) {
                    this.mLastGesture = ChartTouchListener.ChartGesture.X_ZOOM;
                    float xDist = getXDist(motionEvent) / this.mSavedXDist;
                    if (xDist < 1.0f ? viewPortHandler.canZoomOutMoreX() : viewPortHandler.canZoomInMoreX()) {
                        this.mMatrix.set(this.mSavedMatrix);
                        this.mMatrix.postScale(xDist, 1.0f, trans.x, trans.y);
                        if (onChartGestureListener != null) {
                            onChartGestureListener.onChartScale(motionEvent, xDist, 1.0f);
                        }
                    }
                } else if (this.mTouchMode == 3 && ((BarLineChartBase) this.mChart).isScaleYEnabled()) {
                    this.mLastGesture = ChartTouchListener.ChartGesture.Y_ZOOM;
                    float yDist = getYDist(motionEvent) / this.mSavedYDist;
                    if (yDist < 1.0f ? viewPortHandler.canZoomOutMoreY() : viewPortHandler.canZoomInMoreY()) {
                        this.mMatrix.set(this.mSavedMatrix);
                        this.mMatrix.postScale(1.0f, yDist, trans.x, trans.y);
                        if (onChartGestureListener != null) {
                            onChartGestureListener.onChartScale(motionEvent, 1.0f, yDist);
                        }
                    }
                }
                MPPointF.recycleInstance(trans);
            }
        }
    }

    private void saveTouchStart(MotionEvent motionEvent) {
        this.mSavedMatrix.set(this.mMatrix);
        this.mTouchStartPoint.x = motionEvent.getX();
        this.mTouchStartPoint.y = motionEvent.getY();
        this.mClosestDataSetToTouch = ((BarLineChartBase) this.mChart).getDataSetByTouchPoint(motionEvent.getX(), motionEvent.getY());
    }

    private void scrollToNextPage(long j) {
        float fWidth;
        f2b.c("HealthBarChartAutoScrollTouchListener", "scrollToNextPage");
        float fWidth2 = ((BarLineChartBase) this.mChart).getViewPortHandler().getContentRect().width();
        try {
            T t = this.mChart;
            if ((t instanceof SleepBarChart) || (t instanceof HealthTimeXBarChart)) {
                fWidth = ((BaseBarChartRenderer) ((BarLineChartBase) t).getRenderer()).getBarRect().width();
            } else if (t instanceof SleepDailyChart) {
                fWidth = ((SleepDailyChartRenderer) ((BarLineChartBase) t).getRenderer()).getBarRect().width();
            } else if (!(t instanceof HeartRateBarChart)) {
                return;
            } else {
                fWidth = ((HealthCandleStickChartRenderer) ((BarLineChartBase) t).getRenderer()).getBarWidth();
            }
            float f = fWidth2 - fWidth;
            float fAbs = Math.abs(((BarLineChartBase) this.mChart).getViewPortHandler().getTransX());
            f2b.c("HealthBarChartAutoScrollTouchListener", "width: " + f + ", transX: " + fAbs);
            int i = ((int) (fAbs / f)) + (fAbs % f > 0.0f ? 1 : 0);
            int i2 = i - 1;
            int i3 = this.scrollDirection;
            if (i3 == 1 || i3 != 0) {
                i = i2;
            }
            int visibleXRange = (int) (((int) (((BarLineChartBase) this.mChart).getVisibleXRange() * i)) + ((BarLineChartBase) this.mChart).getXAxis().getAxisMinimum());
            f2b.c("HealthBarChartAutoScrollTouchListener", "currentPage: " + i2 + ", destPage: " + i + ", destEntry: " + visibleXRange);
            moveViewToAnimated((float) visibleXRange, 0.0f, YAxis.AxisDependency.LEFT, j);
        } catch (Exception unused) {
        }
    }

    private static float spacing(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    private void vibrate() {
        Vibrator vibrator;
        if (this.canVibrate && (vibrator = this.mVibrator) != null && vibrator.hasVibrator()) {
            this.mVibrator.vibrate(VibrationEffect.createOneShot(50L, 100));
        }
    }

    public void computeScroll() {
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        MPPointF mPPointF = this.mDecelerationVelocity;
        if (mPPointF.x == 0.0f && mPPointF.y == 0.0f) {
            if (this.mDragging) {
                return;
            }
            ChartScrollState chartScrollState = this.mState;
            ChartScrollState chartScrollState2 = ChartScrollState.IDLE;
            if (chartScrollState != chartScrollState2) {
                this.mState = chartScrollState2;
                if (onChartGestureListener instanceof SimpleChartGestureListener) {
                    ((SimpleChartGestureListener) onChartGestureListener).onScrollStateChanged(chartScrollState2);
                    return;
                }
                return;
            }
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.mDecelerationVelocity.x *= ((BarLineChartBase) this.mChart).getDragDecelerationFrictionCoef();
        this.mDecelerationVelocity.y *= ((BarLineChartBase) this.mChart).getDragDecelerationFrictionCoef();
        float f = (jCurrentAnimationTimeMillis - this.mDecelerationLastTime) / 1000.0f;
        MPPointF mPPointF2 = this.mDecelerationVelocity;
        float f2 = mPPointF2.x * f;
        float f3 = mPPointF2.y * f;
        MPPointF mPPointF3 = this.mDecelerationCurrentPoint;
        float f4 = mPPointF3.x + f2;
        mPPointF3.x = f4;
        float f5 = mPPointF3.y + f3;
        mPPointF3.y = f5;
        MotionEvent motionEventObtain = MotionEvent.obtain(jCurrentAnimationTimeMillis, jCurrentAnimationTimeMillis, 2, f4, f5, 0);
        performDrag(motionEventObtain, ((BarLineChartBase) this.mChart).isDragXEnabled() ? this.mDecelerationCurrentPoint.x - this.mTouchStartPoint.x : 0.0f, ((BarLineChartBase) this.mChart).isDragYEnabled() ? this.mDecelerationCurrentPoint.y - this.mTouchStartPoint.y : 0.0f);
        motionEventObtain.recycle();
        this.mMatrix = ((BarLineChartBase) this.mChart).getViewPortHandler().refresh(this.mMatrix, this.mChart, false);
        this.mDecelerationLastTime = jCurrentAnimationTimeMillis;
        if (Math.abs(this.mDecelerationVelocity.x) >= 0.5d || Math.abs(this.mDecelerationVelocity.y) >= 0.5d) {
            Utils.postInvalidateOnAnimation(this.mChart);
            return;
        }
        ((BarLineChartBase) this.mChart).calculateOffsets();
        ((BarLineChartBase) this.mChart).postInvalidate();
        stopDeceleration();
        adjustStopPosition(0L);
        ChartScrollState chartScrollState3 = this.mState;
        ChartScrollState chartScrollState4 = ChartScrollState.IDLE;
        if (chartScrollState3 != chartScrollState4) {
            this.mState = chartScrollState4;
            if (onChartGestureListener instanceof SimpleChartGestureListener) {
                ((SimpleChartGestureListener) onChartGestureListener).onScrollStateChanged(chartScrollState4);
            }
        }
    }

    @Override // com.github.mikephil.charting.listener.ChartTouchListener
    public void endAction(MotionEvent motionEvent) {
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartGestureEnd(motionEvent, this.mLastGesture);
        }
        if (this.mDragging) {
            this.mDragging = false;
            MPPointF mPPointF = this.mDecelerationVelocity;
            ChartScrollState chartScrollState = (mPPointF.x == 0.0f && mPPointF.y == 0.0f) ? ChartScrollState.IDLE : ChartScrollState.FLING;
            if (this.mState != chartScrollState) {
                this.mState = chartScrollState;
                if (onChartGestureListener instanceof SimpleChartGestureListener) {
                    ((SimpleChartGestureListener) onChartGestureListener).onScrollStateChanged(chartScrollState);
                }
            }
        }
    }

    public boolean filterPerformHighlight(Highlight highlight) {
        return false;
    }

    public Matrix getMatrix() {
        return this.mMatrix;
    }

    public MPPointF getTrans(float f, float f2) {
        ViewPortHandler viewPortHandler = ((BarLineChartBase) this.mChart).getViewPortHandler();
        return MPPointF.getInstance(f - viewPortHandler.offsetLeft(), inverted() ? -(f2 - viewPortHandler.offsetTop()) : -((((BarLineChartBase) this.mChart).getMeasuredHeight() - f2) - viewPortHandler.offsetBottom()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        this.mLastGesture = ChartTouchListener.ChartGesture.DOUBLE_TAP;
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartDoubleTapped(motionEvent);
        }
        if (((BarLineChartBase) this.mChart).isDoubleTapToZoomEnabled() && ((BarLineScatterCandleBubbleData) ((BarLineChartBase) this.mChart).getData()).getEntryCount() > 0) {
            MPPointF trans = getTrans(motionEvent.getX(), motionEvent.getY());
            T t = this.mChart;
            ((BarLineChartBase) t).zoom(((BarLineChartBase) t).isScaleXEnabled() ? 1.4f : 1.0f, ((BarLineChartBase) this.mChart).isScaleYEnabled() ? 1.4f : 1.0f, trans.x, trans.y);
            if (((BarLineChartBase) this.mChart).isLogEnabled()) {
                Log.i("BarlineChartTouch", "Double-Tap, Zooming In, x: " + trans.x + ", y: " + trans.y);
            }
            MPPointF.recycleInstance(trans);
        }
        return super.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.mLastGesture = ChartTouchListener.ChartGesture.FLING;
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartFling(motionEvent, motionEvent2, f, f2);
        }
        return super.onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        this.mLastGesture = ChartTouchListener.ChartGesture.LONG_PRESS;
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartLongPressed(motionEvent);
        }
        if (this.mTouchMode == 1 || !((BarLineChartBase) this.mChart).isHighlightPerTapEnabled()) {
            return;
        }
        this.mTouchMode = 10;
        ((BarLineChartBase) this.mChart).getParent().requestDisallowInterceptTouchEvent(true);
        performHighlight(((BarLineChartBase) this.mChart).getHighlightByTouchPoint(motionEvent.getX(), motionEvent.getY()), motionEvent);
        vibrate();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        this.mLastGesture = ChartTouchListener.ChartGesture.SINGLE_TAP;
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartSingleTapped(motionEvent);
        }
        if (!((BarLineChartBase) this.mChart).isHighlightPerTapEnabled()) {
            return false;
        }
        performHighlight(((BarLineChartBase) this.mChart).getHighlightByTouchPoint(motionEvent.getX(), motionEvent.getY()), motionEvent);
        return super.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (motionEvent.getActionMasked() == 3 && (velocityTracker = this.mVelocityTracker) != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        int i = this.mTouchMode;
        if (i == 0 || i == 1 || i == 10) {
            this.mGestureDetector.onTouchEvent(motionEvent);
        }
        if (!((BarLineChartBase) this.mChart).isDragEnabled() && !((BarLineChartBase) this.mChart).isScaleXEnabled() && !((BarLineChartBase) this.mChart).isScaleYEnabled()) {
            return true;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                ((BarLineChartBase) this.mChart).getParent().requestDisallowInterceptTouchEvent(false);
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, Utils.getMaximumFlingVelocity());
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    this.scrollDirection = xVelocity > 0.0f ? 1 : 0;
                    if (Math.abs(xVelocity) > 3500.0f || Math.abs(yVelocity) > 3500.0f) {
                        if (xVelocity > 0.0f) {
                            this.scrollDirection = 1;
                        } else {
                            this.scrollDirection = 0;
                        }
                        scrollToNextPage(300L);
                        this.mTouchMode = 0;
                        return true;
                    }
                    if ((Math.abs(xVelocity) > Utils.getMinimumFlingVelocity() || Math.abs(yVelocity) > Utils.getMinimumFlingVelocity()) && this.mTouchMode == 1 && ((BarLineChartBase) this.mChart).isDragDecelerationEnabled()) {
                        stopDeceleration();
                        this.mDecelerationLastTime = AnimationUtils.currentAnimationTimeMillis();
                        this.mDecelerationCurrentPoint.x = motionEvent.getX();
                        this.mDecelerationCurrentPoint.y = motionEvent.getY();
                        MPPointF mPPointF = this.mDecelerationVelocity;
                        mPPointF.x = xVelocity;
                        mPPointF.y = yVelocity;
                        Utils.postInvalidateOnAnimation(this.mChart);
                    }
                    int i2 = this.mTouchMode;
                    if (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
                        ((BarLineChartBase) this.mChart).calculateOffsets();
                        ((BarLineChartBase) this.mChart).postInvalidate();
                    }
                    this.mTouchMode = 0;
                    ((BarLineChartBase) this.mChart).enableScroll();
                    VelocityTracker velocityTracker3 = this.mVelocityTracker;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.mVelocityTracker = null;
                    }
                    endAction(motionEvent);
                    adjustStopPosition(250L);
                }
            } else if (action == 2) {
                int i3 = this.mTouchMode;
                if (i3 == 1) {
                    ((BarLineChartBase) this.mChart).disableScroll();
                    float x = ((BarLineChartBase) this.mChart).isDragXEnabled() ? motionEvent.getX() - this.mTouchStartPoint.x : 0.0f;
                    float y = ((BarLineChartBase) this.mChart).isDragYEnabled() ? motionEvent.getY() - this.mTouchStartPoint.y : 0.0f;
                    if ((x > 0.0f || y > 0.0f) && !this.firstMove) {
                        this.firstMove = true;
                        if (computeAngle(x, y)) {
                            return true;
                        }
                    }
                    performDrag(motionEvent, x, y);
                    if (!this.mDragging) {
                        this.mDragging = true;
                        ChartScrollState chartScrollState = this.mState;
                        ChartScrollState chartScrollState2 = ChartScrollState.DRAGGING;
                        if (chartScrollState != chartScrollState2) {
                            this.mState = chartScrollState2;
                            OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
                            if (onChartGestureListener instanceof SimpleChartGestureListener) {
                                ((SimpleChartGestureListener) onChartGestureListener).onScrollStateChanged(chartScrollState2);
                            }
                        }
                    }
                } else if (i3 == 2 || i3 == 3 || i3 == 4) {
                    ((BarLineChartBase) this.mChart).disableScroll();
                    if (((BarLineChartBase) this.mChart).isScaleXEnabled() || ((BarLineChartBase) this.mChart).isScaleYEnabled()) {
                        performZoom(motionEvent);
                    }
                } else if (i3 != 0 || Math.abs(ChartTouchListener.distance(motionEvent.getX(), this.mTouchStartPoint.x, motionEvent.getY(), this.mTouchStartPoint.y)) <= this.mDragTriggerDist) {
                    if (this.mTouchMode == 10) {
                        this.mLastGesture = ChartTouchListener.ChartGesture.DRAG;
                        performHighlightDrag(motionEvent);
                    }
                } else if (((BarLineChartBase) this.mChart).isDragEnabled()) {
                    if (((BarLineChartBase) this.mChart).isFullyZoomedOut() && ((BarLineChartBase) this.mChart).hasNoDragOffset()) {
                        if (((BarLineChartBase) this.mChart).isHighlightPerDragEnabled()) {
                            this.mLastGesture = ChartTouchListener.ChartGesture.DRAG;
                            performHighlightDrag(motionEvent);
                        }
                        if (computeAngle(((BarLineChartBase) this.mChart).isDragXEnabled() ? motionEvent.getX() - this.mTouchStartPoint.x : 0.0f, ((BarLineChartBase) this.mChart).isDragYEnabled() ? motionEvent.getY() - this.mTouchStartPoint.y : 0.0f)) {
                            return true;
                        }
                    } else {
                        float fAbs = Math.abs(motionEvent.getX() - this.mTouchStartPoint.x);
                        float fAbs2 = Math.abs(motionEvent.getY() - this.mTouchStartPoint.y);
                        if ((((BarLineChartBase) this.mChart).isDragXEnabled() || fAbs2 >= fAbs) && (((BarLineChartBase) this.mChart).isDragYEnabled() || fAbs2 <= fAbs)) {
                            this.mLastGesture = ChartTouchListener.ChartGesture.DRAG;
                            this.mTouchMode = 1;
                        }
                    }
                }
            } else if (action == 3) {
                ((BarLineChartBase) this.mChart).getParent().requestDisallowInterceptTouchEvent(false);
                this.mTouchMode = 0;
                endAction(motionEvent);
            } else if (action != 5) {
                if (action == 6) {
                    ((BarLineChartBase) this.mChart).getParent().requestDisallowInterceptTouchEvent(false);
                    VelocityTracker velocityTracker4 = this.mVelocityTracker;
                    if (velocityTracker4 != null) {
                        Utils.velocityTrackerPointerUpCleanUpIfNecessary(motionEvent, velocityTracker4);
                    }
                    this.mTouchMode = 5;
                }
            } else if (motionEvent.getPointerCount() >= 2) {
                ((BarLineChartBase) this.mChart).disableScroll();
                saveTouchStart(motionEvent);
                this.mSavedXDist = getXDist(motionEvent);
                this.mSavedYDist = getYDist(motionEvent);
                float fSpacing = spacing(motionEvent);
                this.mSavedDist = fSpacing;
                if (fSpacing > 10.0f) {
                    if (((BarLineChartBase) this.mChart).isPinchZoomEnabled()) {
                        this.mTouchMode = 4;
                    } else if (((BarLineChartBase) this.mChart).isScaleXEnabled() != ((BarLineChartBase) this.mChart).isScaleYEnabled()) {
                        this.mTouchMode = ((BarLineChartBase) this.mChart).isScaleXEnabled() ? 2 : 3;
                    } else {
                        this.mTouchMode = this.mSavedXDist > this.mSavedYDist ? 2 : 3;
                    }
                }
                midPoint(this.mTouchPointCenter, motionEvent);
            }
        } else {
            this.firstMove = false;
            startAction(motionEvent);
            stopDeceleration();
            saveTouchStart(motionEvent);
        }
        this.mMatrix = ((BarLineChartBase) this.mChart).getViewPortHandler().refresh(this.mMatrix, this.mChart, true);
        return true;
    }

    @Override // com.github.mikephil.charting.listener.ChartTouchListener
    public void performHighlight(Highlight highlight, MotionEvent motionEvent) {
        super.performHighlight(highlight, motionEvent);
        f2b.c("HealthBarChartAutoScrollTouchListener", "performHighlight");
        if (((BarLineChartBase) this.mChart).getAnimator() instanceof CustomChartAnimator) {
            ((CustomChartAnimator) ((BarLineChartBase) this.mChart).getAnimator()).animateMarker(false);
        }
    }

    public void setDragTriggerDist(float f) {
        this.mDragTriggerDist = Utils.convertDpToPixel(f);
    }

    public void setVibrate(boolean z) {
        this.canVibrate = z;
    }

    @Override // com.github.mikephil.charting.listener.ChartTouchListener
    public void startAction(MotionEvent motionEvent) {
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartGestureStart(motionEvent, this.mLastGesture);
        }
    }

    public void stopDeceleration() {
        MPPointF mPPointF = this.mDecelerationVelocity;
        mPPointF.x = 0.0f;
        mPPointF.y = 0.0f;
    }

    public HealthBarChartAutoScrollTouchListener(BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, HealthChartInterceptListener healthChartInterceptListener) {
        super(barLineChartBase);
        this.mMatrix = new Matrix();
        this.mSavedMatrix = new Matrix();
        this.mTouchStartPoint = MPPointF.getInstance(0.0f, 0.0f);
        this.mTouchPointCenter = MPPointF.getInstance(0.0f, 0.0f);
        this.mSavedXDist = 1.0f;
        this.mSavedYDist = 1.0f;
        this.mSavedDist = 1.0f;
        this.mDecelerationLastTime = 0L;
        this.mDecelerationCurrentPoint = MPPointF.getInstance(0.0f, 0.0f);
        this.mDecelerationVelocity = MPPointF.getInstance(0.0f, 0.0f);
        this.mState = ChartScrollState.IDLE;
        this.mDragging = false;
        this.canVibrate = true;
        this.firstMove = false;
        this.SCROLL_DIRECTION_LEFT = 0;
        this.SCROLL_DIRECTION_RIGHT = 1;
        this.MinimumFlingPageVelocity = 3500;
        this.scrollDirection = 1;
        this.TAG = "HealthBarChartAutoScrollTouchListener";
        this.chartInterceptListener = healthChartInterceptListener;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(((BarLineChartBase) this.mChart).getContext());
        this.mViewConfiguration = viewConfiguration;
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop() * this.mViewConfiguration.getScaledTouchSlop();
        this.mMatrix = matrix;
        this.mDragTriggerDist = Utils.convertDpToPixel(f);
        this.mMinScalePointerDistance = Utils.convertDpToPixel(3.5f);
        this.mVibrator = (Vibrator) ((BarLineChartBase) this.mChart).getContext().getSystemService("vibrator");
    }
}
