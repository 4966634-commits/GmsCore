package com.heytap.health.menstrual_period.view;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 -2\u00020\u0001:\u0001!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u0014J\u000f\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/heytap/health/menstrual_period/view/MenstrualBarTouchListener;", "Lcom/heytap/health/core/widget/charts/listener/HealthBarChartTouchListener;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/heytap/health/menstrual_period/view/CycleBarChart;", "chart", "Landroid/graphics/Matrix;", "touchMatrix", "", "dragTriggerDistance", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lcom/heytap/health/menstrual_period/view/CycleBarChart;Landroid/graphics/Matrix;F)V", "getScrollPage", "()F", "", "duration", "scrollToNextPage", "(J)F", "", "computeScroll", "()V", "getAdjustStopPosition", "Lcom/github/mikephil/charting/utils/MPPointF;", "mDecelerationVelocity", "getDragVelocity", "(Lcom/github/mikephil/charting/utils/MPPointF;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "velocityX", "velocityY", "startAnimation", "(Landroid/view/MotionEvent;FF)V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/menstrual_period/view/CycleBarChart;", "getChart", "()Lcom/heytap/health/menstrual_period/view/CycleBarChart;", "j", UserInfo.SEX_FEMALE, "fraction", "Landroid/animation/TimeInterpolator;", "k", "Landroid/animation/TimeInterpolator;", "interpolator", CmcdData.STREAM_TYPE_LIVE, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class MenstrualBarTouchListener extends HealthBarChartTouchListener {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CycleBarChart chart;

    /* renamed from: j, reason: from kotlin metadata */
    public float fraction;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TimeInterpolator interpolator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualBarTouchListener(@NotNull LifecycleOwner owner, @NotNull CycleBarChart chart, @NotNull Matrix touchMatrix, float f) {
        super(owner, chart, touchMatrix, f);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(touchMatrix, "touchMatrix");
        this.chart = chart;
        this.fraction = 1.0f;
        this.interpolator = AnimatorUtil.INSTANCE.getCommonInterpolator();
    }

    public final void a() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseY", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(AnimatorUtil.INSTANCE.getHomeCardAnimateDur());
        objectAnimatorOfFloat.start();
    }

    public final void b() {
        this.fraction = 1.0f;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public void computeScroll() {
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        MPPointF mPPointF = this.mDecelerationVelocity;
        if (mPPointF.x == 0.0f && mPPointF.y == 0.0f) {
            b();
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
        MPPointF mPPointF2 = this.mDecelerationVelocity;
        f2b.o("MenstrualTouchListener", "computeScroll mDecelerationVelocity:" + mPPointF2.x + Consistents.CONTACT_DOS + mPPointF2.y);
        MPPointF mDecelerationVelocity = this.mDecelerationVelocity;
        Intrinsics.checkNotNullExpressionValue(mDecelerationVelocity, "mDecelerationVelocity");
        getDragVelocity(mDecelerationVelocity);
        float f = ((float) (jCurrentAnimationTimeMillis - this.mDecelerationLastTime)) / 1000.0f;
        MPPointF mPPointF3 = this.mDecelerationVelocity;
        float f2 = mPPointF3.x * f;
        float f3 = mPPointF3.y * f;
        MPPointF mPPointF4 = this.mDecelerationCurrentPoint;
        float f4 = mPPointF4.x + f2;
        mPPointF4.x = f4;
        float f5 = mPPointF4.y + f3;
        mPPointF4.y = f5;
        MotionEvent motionEventObtain = MotionEvent.obtain(jCurrentAnimationTimeMillis, jCurrentAnimationTimeMillis, 2, f4, f5, 0);
        float f6 = ((BarLineChartBase) this.mChart).isDragXEnabled() ? this.mDecelerationCurrentPoint.x - this.mTouchStartPoint.x : 0.0f;
        float f7 = ((BarLineChartBase) this.mChart).isDragYEnabled() ? this.mDecelerationCurrentPoint.y - this.mTouchStartPoint.y : 0.0f;
        f2b.o("MenstrualTouchListener", "computeScroll continue drag:" + f6 + Consistents.CONTACT_DOS + f7);
        performDrag(motionEventObtain, f6, f7);
        motionEventObtain.recycle();
        this.mMatrix = ((BarLineChartBase) this.mChart).getViewPortHandler().refresh(this.mMatrix, this.mChart, false);
        this.mDecelerationLastTime = jCurrentAnimationTimeMillis;
        if (Math.abs(this.mDecelerationVelocity.x) >= 0.1d || Math.abs(this.mDecelerationVelocity.y) >= 0.1d) {
            Utils.postInvalidateOnAnimation(this.mChart);
            return;
        }
        b();
        ((BarLineChartBase) this.mChart).calculateOffsets();
        ((BarLineChartBase) this.mChart).postInvalidate();
        stopDeceleration();
        adjustStopPosition(200L);
        endAction(motionEventObtain);
        f2b.o("MenstrualTouchListener", "mState:" + this.mState);
        ChartScrollState chartScrollState3 = ChartScrollState.IDLE;
        this.mState = chartScrollState3;
        if (onChartGestureListener instanceof SimpleChartGestureListener) {
            ((SimpleChartGestureListener) onChartGestureListener).onScrollStateChanged(chartScrollState3);
        }
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        float fRint = this.scrollDirection == this.SCROLL_DIRECTION_RIGHT ? ((float) Math.rint(this.chart.getLowestVisibleX())) - 0.5f : (((float) Math.rint(this.chart.getHighestVisibleX())) + 0.5f) - 7;
        f2b.o("MenstrualTouchListener", "chart.lowX:" + this.chart.getLowestVisibleX() + ",highX:" + this.chart.getHighestVisibleX() + ", direction:" + this.scrollDirection + ", finalPos:" + fRint);
        return fRint;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public void getDragVelocity(@NotNull MPPointF mDecelerationVelocity) {
        Intrinsics.checkNotNullParameter(mDecelerationVelocity, "mDecelerationVelocity");
        f2b.o("MenstrualTouchListener", "fraction:" + this.fraction + ",velocity:" + mDecelerationVelocity.x);
        float interpolation = this.interpolator.getInterpolation(this.fraction);
        this.fraction = interpolation;
        mDecelerationVelocity.x = mDecelerationVelocity.x * interpolation;
        mDecelerationVelocity.y = mDecelerationVelocity.y * interpolation;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        return this.chart.getLowestVisibleX();
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float scrollToNextPage(long duration) {
        T t = this.mChart;
        if (t == 0 || this.mTouchMode == 10) {
            return 0.0f;
        }
        this.isFastTouch = true;
        Utils.postInvalidateOnAnimation(t);
        return 0.0f;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public void startAnimation(@Nullable MotionEvent event, float velocityX, float velocityY) {
        f2b.o("MenstrualTouchListener", "startAnimation");
        b();
        super.startAnimation(event, velocityX, velocityY);
        a();
    }
}
