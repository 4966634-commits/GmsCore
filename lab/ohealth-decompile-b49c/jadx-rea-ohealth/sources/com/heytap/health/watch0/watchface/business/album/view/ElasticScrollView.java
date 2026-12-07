package com.heytap.health.watch0.watchface.business.album.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

/* loaded from: classes2.dex */
public class ElasticScrollView extends ScrollView {
    public View i;
    public View j;
    public boolean k;
    public boolean l;
    public boolean m;
    public float n;
    public float o;
    public int p;
    public int q;
    public a r;
    public ValueAnimator s;

    public interface a {
        void l0(float f);
    }

    public ElasticScrollView(Context context) {
        super(context);
    }

    private void setZoom(float f) {
        setZoomOffset(f);
        a aVar = this.r;
        if (aVar != null) {
            aVar.l0(f);
        }
    }

    private void setZoomOffset(float f) {
        if (this.p <= 0 || this.q <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        layoutParams.width = this.p;
        layoutParams.height = (int) (this.q + f);
        this.j.setLayoutParams(layoutParams);
    }

    public final void b() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final boolean c() {
        return getScrollY() == 0 || this.i.getHeight() < getHeight() + getScrollY();
    }

    public final boolean d() {
        return this.i.getHeight() <= getHeight() + getScrollY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.i == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.p <= 0 || this.q <= 0) {
            this.p = this.j.getMeasuredWidth();
            this.q = this.j.getMeasuredHeight();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.k = c();
            this.l = d();
            this.n = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                if (this.k || this.l) {
                    int y = (int) (motionEvent.getY() - this.n);
                    boolean z2 = this.k;
                    if ((z2 && y > 0) || (((z = this.l) && y < 0) || (z && z2))) {
                        b();
                        float f = y * 0.15f;
                        this.o = f;
                        setZoom(f);
                        this.m = true;
                    }
                } else {
                    this.n = motionEvent.getY();
                    this.k = c();
                    this.l = d();
                }
            }
        } else if (this.m) {
            f();
            this.k = false;
            this.l = false;
            this.m = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final /* synthetic */ void e(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.o = fFloatValue;
        setZoom(fFloatValue);
    }

    public final void f() {
        ValueAnimator duration = ValueAnimator.ofFloat(this.o, 0.0f).setDuration(300L);
        this.s = duration;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.vu6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.e(valueAnimator);
            }
        });
        this.s.start();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            this.i = getChildAt(0);
        }
    }

    public void setOnLayoutChangeListener(a aVar) {
        this.r = aVar;
    }

    public void setZoomView(View view) {
        this.j = view;
    }

    public ElasticScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
