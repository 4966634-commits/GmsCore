package com.heytap.health.core.widget.charts.job;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.jobs.AnimatedViewPortJob;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.github.mikephil.charting.utils.ObjectPool;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.oplus.aiunit.vision.f2b;

@SuppressLint({"NewApi"})
/* loaded from: classes10.dex */
public class AnimatedMoveViewJob extends AnimatedViewPortJob {
    private static ObjectPool<AnimatedMoveViewJob> pool;
    private final String TAG;
    private Chart mChart;
    private HealthBarChartTouchListener onTouchListener;

    static {
        ObjectPool<AnimatedMoveViewJob> objectPoolCreate = ObjectPool.create(4, new AnimatedMoveViewJob(null, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0L));
        pool = objectPoolCreate;
        objectPoolCreate.setReplenishPercentage(0.5f);
    }

    public AnimatedMoveViewJob(ViewPortHandler viewPortHandler, float f, float f2, Transformer transformer, View view, float f3, float f4, long j) {
        super(viewPortHandler, f, f2, transformer, view, f3, f4, j);
        this.TAG = "AnimatedMoveViewJob";
    }

    public static AnimatedMoveViewJob getInstance(ViewPortHandler viewPortHandler, float f, float f2, Transformer transformer, Chart chart, float f3, float f4, long j, HealthBarChartTouchListener healthBarChartTouchListener) {
        AnimatedMoveViewJob animatedMoveViewJob = (AnimatedMoveViewJob) pool.get();
        animatedMoveViewJob.mViewPortHandler = viewPortHandler;
        animatedMoveViewJob.xValue = f;
        animatedMoveViewJob.yValue = f2;
        animatedMoveViewJob.mTrans = transformer;
        animatedMoveViewJob.view = chart;
        animatedMoveViewJob.xOrigin = f3;
        animatedMoveViewJob.yOrigin = f4;
        animatedMoveViewJob.phase = 0.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(animatedMoveViewJob, TypedValues.CycleType.S_WAVE_PHASE, 0.0f, 2.0f);
        animatedMoveViewJob.animator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(j * 2);
        animatedMoveViewJob.animator.addUpdateListener(animatedMoveViewJob);
        animatedMoveViewJob.animator.addListener(animatedMoveViewJob);
        animatedMoveViewJob.mChart = chart;
        animatedMoveViewJob.onTouchListener = healthBarChartTouchListener;
        return animatedMoveViewJob;
    }

    private boolean isNeedStopAni() {
        return this.phase > 1.0f;
    }

    public static void recycleInstance(AnimatedMoveViewJob animatedMoveViewJob) {
        animatedMoveViewJob.view = null;
        animatedMoveViewJob.onTouchListener = null;
        animatedMoveViewJob.mChart = null;
        pool.recycle((ObjectPool<AnimatedMoveViewJob>) animatedMoveViewJob);
    }

    @Override // com.github.mikephil.charting.utils.ObjectPool.Poolable
    public ObjectPool.Poolable instantiate() {
        return new AnimatedMoveViewJob(null, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0L);
    }

    @Override // com.github.mikephil.charting.jobs.AnimatedViewPortJob, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        HealthBarChartTouchListener healthBarChartTouchListener = this.onTouchListener;
        if (healthBarChartTouchListener == null || this.mChart == null) {
            f2b.c("AnimatedMoveViewJob", "onAnimationCancel no callBack");
        } else if (healthBarChartTouchListener.getIsFastTouch() || this.onTouchListener.getSlowIsAdjustStopPosition()) {
            OnChartGestureListener onChartGestureListener = this.mChart.getOnChartGestureListener();
            if (onChartGestureListener instanceof SimpleChartGestureListener) {
                ((SimpleChartGestureListener) onChartGestureListener).onScrollStateChanged(ChartScrollState.IDLE);
            }
        }
        super.onAnimationEnd(animator);
    }

    @Override // com.github.mikephil.charting.jobs.AnimatedViewPortJob, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
    }

    @Override // com.github.mikephil.charting.jobs.AnimatedViewPortJob, android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.view == null || this.mTrans == null || this.mViewPortHandler == null) {
            return;
        }
        if (isNeedStopAni()) {
            float[] fArr = this.pts;
            fArr[0] = this.xValue;
            float f = this.yOrigin;
            fArr[1] = f + ((this.yValue - f) * this.phase);
            this.mTrans.pointValuesToPixel(fArr);
            RtlTransformer.centerViewPortPixels(this.mViewPortHandler, this.view, this.pts);
            valueAnimator.pause();
            valueAnimator.cancel();
            return;
        }
        float[] fArr2 = this.pts;
        float f2 = this.xOrigin;
        float f3 = this.xValue - f2;
        float f4 = this.phase;
        fArr2[0] = f2 + (f3 * f4);
        float f5 = this.yOrigin;
        fArr2[1] = f5 + ((this.yValue - f5) * f4);
        this.mTrans.pointValuesToPixel(fArr2);
        RtlTransformer.centerViewPortPixels(this.mViewPortHandler, this.view, this.pts);
    }

    @Override // com.github.mikephil.charting.jobs.AnimatedViewPortJob
    public void recycleSelf() {
        recycleInstance(this);
    }
}
