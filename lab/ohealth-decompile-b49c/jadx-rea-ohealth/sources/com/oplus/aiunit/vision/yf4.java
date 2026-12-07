package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(api = 30)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/yf4;", "Landroid/view/WindowInsetsAnimationControlListener;", "", "mShow", "", "mDuration", "Landroid/view/animation/Interpolator;", "mInsetsInterpolator", "<init>", "(ZILandroid/view/animation/Interpolator;)V", "Landroid/view/WindowInsetsAnimationController;", "controller", "types", "", "onReady", "(Landroid/view/WindowInsetsAnimationController;I)V", "onFinished", "(Landroid/view/WindowInsetsAnimationController;)V", "onCancelled", "show", "Landroid/animation/ValueAnimator;", "g", "(Landroid/view/WindowInsetsAnimationController;Z)Landroid/animation/ValueAnimator;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "j", "I", "k", "Landroid/view/animation/Interpolator;", "Landroid/animation/Animator;", CmcdData.STREAM_TYPE_LIVE, "Landroid/animation/Animator;", "mAnimator", "f", "()Landroid/view/animation/Interpolator;", "alphaInterpolator", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-toolbar_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class yf4 implements WindowInsetsAnimationControlListener {

    @NotNull
    public static final Interpolator n = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);

    @NotNull
    public static final TypeEvaluator<Insets> o = new TypeEvaluator() { // from class: com.oplus.aiunit.vision.wf4
        @Override // android.animation.TypeEvaluator
        public final Object evaluate(float f, Object obj, Object obj2) {
            return yf4.d(f, (Insets) obj, (Insets) obj2);
        }
    };

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean mShow;

    /* renamed from: j, reason: from kotlin metadata */
    public final int mDuration;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Interpolator mInsetsInterpolator;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Animator mAnimator;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/yf4$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "coui-support-toolbar_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends AnimatorListenerAdapter {
        public final /* synthetic */ WindowInsetsAnimationController i;
        public final /* synthetic */ boolean j;

        public b(WindowInsetsAnimationController windowInsetsAnimationController, boolean z) {
            this.i = windowInsetsAnimationController;
            this.j = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (this.i.isCancelled()) {
                return;
            }
            this.i.finish(this.j);
        }
    }

    public yf4(boolean z, int i, @NotNull Interpolator mInsetsInterpolator) {
        Intrinsics.checkNotNullParameter(mInsetsInterpolator, "mInsetsInterpolator");
        this.mShow = z;
        this.mDuration = i;
        this.mInsetsInterpolator = mInsetsInterpolator;
    }

    public static final Insets d(float f, Insets startValue, Insets endValue) {
        Intrinsics.checkNotNullParameter(startValue, "startValue");
        Intrinsics.checkNotNullParameter(endValue, "endValue");
        return Insets.of((int) (startValue.left + ((endValue.left - r0) * f)), (int) (startValue.top + ((endValue.top - r1) * f)), (int) (startValue.right + ((endValue.right - r2) * f)), (int) (startValue.bottom + (f * (endValue.bottom - r6))));
    }

    public static final float e(float f) {
        return Math.min(1.0f, 2 * f);
    }

    public static final void h(WindowInsetsAnimationController controller, ValueAnimator valueAnimator, yf4 this$0, Interpolator insetsInterpolator, Insets start, Insets end, Interpolator alphaInterpolator, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(controller, "$controller");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(insetsInterpolator, "$insetsInterpolator");
        Intrinsics.checkNotNullParameter(start, "$start");
        Intrinsics.checkNotNullParameter(end, "$end");
        Intrinsics.checkNotNullParameter(alphaInterpolator, "$alphaInterpolator");
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (!controller.isReady()) {
            valueAnimator.cancel();
            return;
        }
        float animatedFraction = animation.getAnimatedFraction();
        controller.setInsetsAndAlpha(o.evaluate(insetsInterpolator.getInterpolation(animatedFraction), start, end), alphaInterpolator.getInterpolation(this$0.mShow ? animatedFraction : 1 - animatedFraction), animatedFraction);
    }

    public final Interpolator f() {
        return this.mShow ? new Interpolator() { // from class: com.oplus.aiunit.vision.xf4
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                return yf4.e(f);
            }
        } : n;
    }

    public final ValueAnimator g(final WindowInsetsAnimationController controller, boolean show) {
        final ValueAnimator animator = ValueAnimator.ofFloat(0.0f, 1.0f);
        animator.setDuration(this.mDuration);
        animator.setInterpolator(new LinearInterpolator());
        final Interpolator interpolator = this.mInsetsInterpolator;
        final Interpolator interpolatorF = f();
        final Insets hiddenStateInsets = show ? controller.getHiddenStateInsets() : controller.getShownStateInsets();
        Intrinsics.checkNotNullExpressionValue(hiddenStateInsets, "if (show) controller.hid…ntroller.shownStateInsets");
        final Insets shownStateInsets = show ? controller.getShownStateInsets() : controller.getHiddenStateInsets();
        Intrinsics.checkNotNullExpressionValue(shownStateInsets, "if (show) controller.sho…troller.hiddenStateInsets");
        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.vf4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                yf4.h(controller, animator, this, interpolator, hiddenStateInsets, shownStateInsets, interpolatorF, valueAnimator);
            }
        });
        animator.addListener(new b(controller, show));
        animator.start();
        Intrinsics.checkNotNullExpressionValue(animator, "animator");
        return animator;
    }

    public void onCancelled(@Nullable WindowInsetsAnimationController controller) {
        Animator animator = this.mAnimator;
        if (animator != null) {
            Intrinsics.checkNotNull(animator);
            animator.cancel();
        }
    }

    public void onFinished(@NotNull WindowInsetsAnimationController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    public void onReady(@NotNull WindowInsetsAnimationController controller, int types) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.mAnimator = g(controller, this.mShow);
    }
}
