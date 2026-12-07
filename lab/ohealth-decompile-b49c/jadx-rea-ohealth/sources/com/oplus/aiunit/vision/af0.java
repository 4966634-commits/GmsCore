package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LayoutAnimationController;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* loaded from: classes2.dex */
public class af0 {
    public static final Interpolator a = PathInterpolatorCompat.create(0.21f, 0.0f, 0.36f, 1.0f);

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ LottieAnimationView i;

        public a(LottieAnimationView lottieAnimationView) {
            this.i = lottieAnimationView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.i.B(61, 120);
            this.i.t(true);
            this.i.v();
        }
    }

    public static void a(View view, float f) {
        c(view, f, null);
    }

    public static void b(View view, float f, long j, long j2, Animator.AnimatorListener animatorListener) {
        view.animate().alpha(f).setInterpolator(a).setStartDelay(j).setDuration(j2).setListener(animatorListener).start();
    }

    public static void c(View view, float f, Animator.AnimatorListener animatorListener) {
        b(view, f, 134L, 533L, animatorListener);
    }

    public static void d(View view, float f, Animator.AnimatorListener animatorListener) {
        view.animate().alpha(f).setInterpolator(a).setStartDelay(0L).setDuration(300L).setListener(animatorListener).start();
    }

    public static void e(float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, Animator.AnimatorListener animatorListener) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, f);
        valueAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        valueAnimatorOfFloat.addListener(animatorListener);
        valueAnimatorOfFloat.setStartDelay(134L);
        valueAnimatorOfFloat.setDuration(533L);
        valueAnimatorOfFloat.setInterpolator(a);
        valueAnimatorOfFloat.start();
    }

    public static void f(LottieAnimationView lottieAnimationView) {
        k(lottieAnimationView);
        lottieAnimationView.B(0, 60);
        lottieAnimationView.v();
        lottieAnimationView.j(new a(lottieAnimationView));
    }

    public static void g(View view, float f) {
        view.animate().alpha(f).setInterpolator(a).setStartDelay(134L).setDuration(177L).setListener(null).start();
    }

    public static void h(Context context, RecyclerView recyclerView) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, com.heytap.health.watch0.watchface.R$anim.anim_select_item_enter);
        if (animationLoadAnimation == null) {
            hnp.g("AnimatorHelper", "[recyclerViewEnterAnim] --> animation = null and not animate");
            return;
        }
        LayoutAnimationController layoutAnimationController = new LayoutAnimationController(animationLoadAnimation, 0.0f);
        layoutAnimationController.setOrder(0);
        animationLoadAnimation.setInterpolator(a);
        layoutAnimationController.setDelay(0.061913695f);
        animationLoadAnimation.setStartOffset(134L);
        animationLoadAnimation.setDuration(533L);
        recyclerView.setLayoutAnimation(layoutAnimationController);
        animationLoadAnimation.start();
    }

    public static void i(Context context, RecyclerView recyclerView) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, com.heytap.health.watch0.watchface.R$anim.anim_select_item_exit);
        if (animationLoadAnimation == null) {
            hnp.g("AnimatorHelper", "[recyclerViewEnterAnim] --> animation = null and not animate");
            return;
        }
        LayoutAnimationController layoutAnimationController = new LayoutAnimationController(animationLoadAnimation, 0.0f);
        layoutAnimationController.setOrder(1);
        animationLoadAnimation.setInterpolator(a);
        layoutAnimationController.setDelay(0.061913695f);
        animationLoadAnimation.setStartOffset(134L);
        animationLoadAnimation.setDuration(533L);
        recyclerView.setLayoutAnimation(layoutAnimationController);
        recyclerView.startLayoutAnimation();
    }

    public static void j(View view, float f, Animator.AnimatorListener animatorListener) {
        view.animate().scaleX(f).scaleY(f).setInterpolator(a).setStartDelay(134L).setDuration(533L).setListener(animatorListener).start();
    }

    public static void k(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView.s()) {
            lottieAnimationView.l();
        }
    }

    public static void l(View view, float f, float f2, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "TranslationY", f, f2);
        objectAnimatorOfFloat.setInterpolator(a);
        objectAnimatorOfFloat.setStartDelay(134L);
        objectAnimatorOfFloat.setDuration(533L);
        objectAnimatorOfFloat.addListener(animatorListener);
        objectAnimatorOfFloat.start();
    }
}
