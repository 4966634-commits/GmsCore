package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class zh2 {
    public final WeakReference<ViewPager2> a;
    public long b = 200;
    public Interpolator c = new LinearInterpolator();
    public int d = 0;

    public class a extends n92 {
        public final /* synthetic */ ViewPager2 i;
        public final /* synthetic */ float[] j;

        public a(ViewPager2 viewPager2, float[] fArr) {
            this.i = viewPager2;
            this.j = fArr;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.i.endFakeDrag();
            this.j[0] = 0.0f;
        }
    }

    public zh2(ViewPager2 viewPager2) {
        this.a = new WeakReference<>(viewPager2);
    }

    public static /* synthetic */ void a(int i, ViewPager2 viewPager2, boolean z, float[] fArr, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * i;
        viewPager2.fakeDragBy(z ? (-fFloatValue) + fArr[0] : fFloatValue - fArr[0]);
        fArr[0] = fFloatValue;
    }

    public final void b(final ViewPager2 viewPager2, final boolean z, final int i) {
        if (viewPager2.isFakeDragging()) {
            return;
        }
        viewPager2.beginFakeDrag();
        final float[] fArr = {0.0f};
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.b);
        valueAnimatorOfFloat.setInterpolator(this.c);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.yh2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                zh2.a(i, viewPager2, z, fArr, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a(viewPager2, fArr));
        valueAnimatorOfFloat.start();
    }

    public final int c() {
        ViewPager2 viewPager2 = this.a.get();
        return (viewPager2.getOrientation() == 0 ? viewPager2.getWidth() : viewPager2.getHeight()) + this.d;
    }

    public void d() {
        if (this.a.get() == null) {
            return;
        }
        b(this.a.get(), true, c());
    }

    public void e(long j) {
        this.b = j;
    }

    public void f(Interpolator interpolator) {
        this.c = interpolator;
    }

    public void g(int i) {
        this.d = i;
    }
}
