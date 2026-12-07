package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes9.dex */
public class jc2 {
    public static final PathInterpolator a = new yd2();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static oc2 a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("The given view is empty. Please provide a valid view.");
        }
        oc2 oc2Var = new oc2(1.0f, 0.9f, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        oc2Var.setDuration(200L);
        oc2Var.setFillAfter(true);
        oc2Var.setInterpolator(a);
        oc2Var.c(view);
        return oc2Var;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static ValueAnimator b() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.9f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(a);
        return valueAnimatorOfFloat;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static oc2 c(View view, float f) {
        if (view == null) {
            throw new IllegalArgumentException("The given view is empty. Please provide a valid view.");
        }
        oc2 oc2Var = new oc2(f, 1.0f, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        oc2Var.setDuration(340L);
        oc2Var.setFillAfter(true);
        oc2Var.setInterpolator(a);
        oc2Var.c(view);
        return oc2Var;
    }
}
