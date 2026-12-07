package com.heytap.health.core.widget.charts.animator;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.animation.Easing;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001fJ\u0010\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020)H\u0016J\u0006\u0010*\u001a\u00020\u001fJ\u0012\u0010+\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010(\u001a\u00020)J\u0010\u0010,\u001a\u00020%2\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020)H\u0016J\u0006\u00100\u001a\u00020%J\u0006\u00101\u001a\u00020%J\u0016\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020)J \u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020)2\u0006\u00105\u001a\u000206H\u0016J\u0018\u0010,\u001a\u00020%2\u0006\u0010(\u001a\u00020)2\u0006\u00105\u001a\u000206H\u0016J\u0018\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020)2\u0006\u00105\u001a\u000206H\u0016J(\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020)2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206H\u0016J\b\u00109\u001a\u00020\u0012H\u0016J\b\u0010:\u001a\u00020\u0012H\u0016J\u0006\u0010;\u001a\u00020\u0012J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010<\u001a\u00020)2\u0006\u00105\u001a\u000206H\u0002J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010<\u001a\u00020)2\u0006\u00105\u001a\u000206H\u0002J\u0010\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020\u0012H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006@"}, d2 = {"Lcom/heytap/health/core/widget/charts/animator/CustomChartAnimator;", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "<init>", "()V", "listener", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V", "animatorListener", "getAnimatorListener", "()Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "setAnimatorListener", "waveAnimatorHelper", "Lcom/heytap/health/core/widget/charts/animator/WaveAnimatorHelper;", "getWaveAnimatorHelper", "()Lcom/heytap/health/core/widget/charts/animator/WaveAnimatorHelper;", "setWaveAnimatorHelper", "(Lcom/heytap/health/core/widget/charts/animator/WaveAnimatorHelper;)V", "phyEnd", "", "getPhyEnd", "()F", "setPhyEnd", "(F)V", "xAnimator", "Landroid/animation/ObjectAnimator;", "yAnimator", "value", "markerAlpha", "getMarkerAlpha", "setMarkerAlpha", "needAnimate", "", "getNeedAnimate", "()Z", "setNeedAnimate", "(Z)V", "animateMarker", "", "disappear", "animateY", "durationMillis", "", "isAnimate", "animateY2", "animateX", "animateXY", "durationMillisX", "durationMillisY", "resetChartYAxisToZeroState", "makeChartVisible", "animateWaveY", "yDuration", "animateBarCount", "easing", "Lcom/github/mikephil/charting/animation/Easing$EasingFunction;", "easingX", "easingY", "getPhaseY", "getPhaseX", "getPhaseYend", "duration", "setPhaseY", TypedValues.CycleType.S_WAVE_PHASE, "Companion", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CustomChartAnimator extends ChartAnimator {
    public static final int DEF_ANI_TIME = 500;

    @NotNull
    public static final String TAG = "CustomChartAnimator";

    @Nullable
    private ValueAnimator.AnimatorUpdateListener animatorListener;
    private float markerAlpha;
    private boolean needAnimate;
    private float phyEnd;

    @Nullable
    private WaveAnimatorHelper waveAnimatorHelper;

    @Nullable
    private ObjectAnimator xAnimator;

    @Nullable
    private ObjectAnimator yAnimator;

    public CustomChartAnimator() {
        this.phyEnd = 1.0f;
    }

    public static /* synthetic */ ObjectAnimator animateY2$default(CustomChartAnimator customChartAnimator, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = TypedValues.TransitionType.TYPE_DURATION;
        }
        return customChartAnimator.animateY2(i);
    }

    private final ObjectAnimator xAnimator(int duration, Easing.EasingFunction easing) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseX", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(easing);
        objectAnimatorOfFloat.setDuration(duration);
        this.xAnimator = objectAnimatorOfFloat;
        ValueAnimator.AnimatorUpdateListener animatorListener = getAnimatorListener();
        if (animatorListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorListener);
        }
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    private final ObjectAnimator yAnimator(int duration, Easing.EasingFunction easing) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseY", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(easing);
        objectAnimatorOfFloat.setDuration(duration);
        this.yAnimator = objectAnimatorOfFloat;
        ValueAnimator.AnimatorUpdateListener animatorListener = getAnimatorListener();
        if (animatorListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorListener);
        }
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final void animateMarker(boolean disappear) {
        this.needAnimate = true;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, "markerAlpha", disappear ? 1.0f : 0.0f, disappear ? 0.0f : 1.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ValueAnimator.AnimatorUpdateListener animatorListener = getAnimatorListener();
        if (animatorListener != null) {
            duration.addUpdateListener(animatorListener);
        }
        duration.setInterpolator(AnimatorUtil.INSTANCE.getCommonInterpolator());
        duration.start();
    }

    public final void animateWaveY(int yDuration, int animateBarCount) {
        WaveAnimatorHelper startOffset;
        WaveAnimatorHelper criticalPhase;
        ObjectAnimator objectAnimator = this.yAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.yAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
        }
        setPhaseY(0.0f);
        WaveAnimatorHelper waveAnimatorHelper = new WaveAnimatorHelper();
        this.waveAnimatorHelper = waveAnimatorHelper;
        float f = 1 + ((animateBarCount - 1) * 0.2f);
        WaveAnimatorHelper totalPhase = waveAnimatorHelper.setTotalPhase(f);
        if (totalPhase != null && (startOffset = totalPhase.setStartOffset(0.0f)) != null && (criticalPhase = startOffset.setCriticalPhase(0.2f)) != null) {
            criticalPhase.setVisibleCount(animateBarCount);
        }
        f2b.o(TAG, "animateWaveY yDuration:" + yDuration + ",totalPhase:" + f + ",barCount:" + animateBarCount);
        this.phyEnd = f;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, "phaseY", 0.0f, f).setDuration(RangesKt.coerceAtLeast((long) yDuration, 1L));
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.setInterpolator(AnimatorUtil.INSTANCE.getCommonEasingFunc());
        ValueAnimator.AnimatorUpdateListener animatorListener = getAnimatorListener();
        if (animatorListener != null) {
            duration.addUpdateListener(animatorListener);
        }
        this.yAnimator = duration;
        duration.start();
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public void animateX(int durationMillis) {
        animateX(durationMillis, AnimatorUtil.INSTANCE.getCommonEasingFunc());
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public void animateXY(int durationMillisX, int durationMillisY) {
        AnimatorUtil.Companion companion = AnimatorUtil.INSTANCE;
        animateXY(durationMillisX, durationMillisY, companion.getCommonEasingFunc(), companion.getCommonEasingFunc());
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public void animateY(int durationMillis) {
        f2b.o(TAG, "animateY dur:" + durationMillis + ",this:" + this);
        if (!isAnimate()) {
            animateY(durationMillis, AnimatorUtil.INSTANCE.getCommonEasingFunc());
            return;
        }
        f2b.o(TAG, "is animate do nothing:" + this + ",listener:" + getAnimatorListener());
    }

    @Nullable
    public final ObjectAnimator animateY2(int durationMillis) {
        if (isAnimate()) {
            return this.yAnimator;
        }
        setPhaseY(0.0f);
        ObjectAnimator objectAnimatorYAnimator = yAnimator(durationMillis, AnimatorUtil.INSTANCE.getCommonEasingFunc());
        objectAnimatorYAnimator.start();
        return objectAnimatorYAnimator;
    }

    @Nullable
    public ValueAnimator.AnimatorUpdateListener getAnimatorListener() {
        return this.animatorListener;
    }

    public final float getMarkerAlpha() {
        return this.markerAlpha;
    }

    public final boolean getNeedAnimate() {
        return this.needAnimate;
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public float getPhaseX() {
        return this.mPhaseX;
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public float getPhaseY() {
        return this.mPhaseY;
    }

    /* renamed from: getPhaseYend, reason: from getter */
    public final float getPhyEnd() {
        return this.phyEnd;
    }

    public final float getPhyEnd() {
        return this.phyEnd;
    }

    @Nullable
    public final WaveAnimatorHelper getWaveAnimatorHelper() {
        return this.waveAnimatorHelper;
    }

    public final boolean isAnimate() {
        ObjectAnimator objectAnimator = this.yAnimator;
        boolean zIsRunning = objectAnimator != null ? objectAnimator.isRunning() : false;
        ObjectAnimator objectAnimator2 = this.yAnimator;
        f2b.o(TAG, "isAnimate animate:" + zIsRunning + ", animator == null:" + objectAnimator2 + ",isRunning: " + (objectAnimator2 != null ? Boolean.valueOf(objectAnimator2.isRunning()) : null) + ",this:" + this);
        return zIsRunning;
    }

    public final void makeChartVisible() {
        ValueAnimator.AnimatorUpdateListener animatorListener;
        ObjectAnimator objectAnimator = this.yAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setPhaseY(1.0f);
        if (this.yAnimator == null || (animatorListener = getAnimatorListener()) == null) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.yAnimator;
        Intrinsics.checkNotNull(objectAnimator2);
        animatorListener.onAnimationUpdate(objectAnimator2);
    }

    public final void resetChartYAxisToZeroState() {
        ValueAnimator.AnimatorUpdateListener animatorListener;
        ObjectAnimator objectAnimator = this.yAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setPhaseY(0.0f);
        if (this.yAnimator == null || (animatorListener = getAnimatorListener()) == null) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.yAnimator;
        Intrinsics.checkNotNull(objectAnimator2);
        animatorListener.onAnimationUpdate(objectAnimator2);
    }

    public void setAnimatorListener(@Nullable ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.animatorListener = animatorUpdateListener;
    }

    public final void setMarkerAlpha(float f) {
        f2b.o(TAG, "markerAlpha:" + f);
        this.markerAlpha = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(f, 0.0f), 1.0f);
    }

    public final void setNeedAnimate(boolean z) {
        this.needAnimate = z;
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public void setPhaseY(float phase) {
        this.mPhaseY = RangesKt.coerceAtLeast(phase, 0.0f);
    }

    public final void setPhyEnd(float f) {
        this.phyEnd = f;
    }

    public final void setWaveAnimatorHelper(@Nullable WaveAnimatorHelper waveAnimatorHelper) {
        this.waveAnimatorHelper = waveAnimatorHelper;
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public void animateX(int durationMillis, @NotNull Easing.EasingFunction easing) {
        Intrinsics.checkNotNullParameter(easing, "easing");
        if (isAnimate()) {
            f2b.o(TAG, "isAnimate do nothing");
            return;
        }
        f2b.c(TAG, "animateX set phaseX 0");
        setPhaseX(0.0f);
        xAnimator(durationMillis, easing).start();
    }

    public CustomChartAnimator(@Nullable ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        super(animatorUpdateListener);
        this.phyEnd = 1.0f;
        setAnimatorListener(animatorUpdateListener);
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public void animateXY(int durationMillisX, int durationMillisY, @NotNull Easing.EasingFunction easing) {
        Intrinsics.checkNotNullParameter(easing, "easing");
        setPhaseY(0.0f);
        setPhaseX(0.0f);
        animateXY(durationMillisX, durationMillisY, easing, easing);
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public void animateY(int durationMillis, @NotNull Easing.EasingFunction easing) {
        Intrinsics.checkNotNullParameter(easing, "easing");
        if (isAnimate()) {
            f2b.o(TAG, "isAnimate do nothing:this:" + this);
            return;
        }
        setPhaseY(0.0f);
        ObjectAnimator objectAnimatorYAnimator = yAnimator(durationMillis, easing);
        f2b.o(TAG, "animateY :" + objectAnimatorYAnimator + ",chartAnimator:" + this);
        objectAnimatorYAnimator.start();
    }

    @Override // com.github.mikephil.charting.animation.ChartAnimator
    public void animateXY(int durationMillisX, int durationMillisY, @NotNull Easing.EasingFunction easingX, @NotNull Easing.EasingFunction easingY) {
        Intrinsics.checkNotNullParameter(easingX, "easingX");
        Intrinsics.checkNotNullParameter(easingY, "easingY");
        if (isAnimate()) {
            f2b.o(TAG, "isAnimate do nothing");
            return;
        }
        setPhaseY(0.0f);
        setPhaseX(0.0f);
        ObjectAnimator objectAnimatorXAnimator = xAnimator(durationMillisX, easingX);
        ObjectAnimator objectAnimatorYAnimator = yAnimator(durationMillisY, easingY);
        ValueAnimator.AnimatorUpdateListener animatorListener = getAnimatorListener();
        if (animatorListener != null) {
            if (durationMillisX > durationMillisY) {
                objectAnimatorXAnimator.addUpdateListener(animatorListener);
            } else {
                objectAnimatorYAnimator.addUpdateListener(animatorListener);
            }
        }
        this.xAnimator = objectAnimatorXAnimator;
        this.yAnimator = objectAnimatorYAnimator;
        objectAnimatorXAnimator.start();
        objectAnimatorYAnimator.start();
    }
}
