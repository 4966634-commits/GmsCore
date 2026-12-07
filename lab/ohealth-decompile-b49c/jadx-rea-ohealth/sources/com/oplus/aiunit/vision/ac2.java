package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.coui.appcompat.snackbar.COUICustomSnackBar;

/* loaded from: classes9.dex */
public class ac2 {
    public static final Interpolator a = PathInterpolatorCompat.create(0.1f, 0.0f, 0.1f, 1.0f);
    public static final Interpolator b = PathInterpolatorCompat.create(0.1f, 0.0f, 0.1f, 1.0f);
    public static final Interpolator c = PathInterpolatorCompat.create(0.3f, 0.0f, 1.0f, 1.0f);
    public static final Interpolator d = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
    public static final Interpolator e = PathInterpolatorCompat.create(0.22f, 0.34f, 0.05f, 1.0f);
    public static final Interpolator f = PathInterpolatorCompat.create(0.4f, 0.0f, 0.4f, 1.0f);

    public static AnimatorSet a(COUICustomSnackBar cOUICustomSnackBar) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUICustomSnackBar, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.setInterpolator(a);
        animatorSet.setDuration(180L);
        return animatorSet;
    }
}
