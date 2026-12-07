package com.heytap.health.base.view.refreshlayout.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.heytap.health.base.R$dimen;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$layout;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes8.dex */
public class RefreshHeaderView extends BaseRefreshHeaderView {
    public int j;
    public int k;
    public float l;
    public TextView m;
    public LottieAnimationView n;
    public ValueAnimator o;
    public ValueAnimator p;
    public float q;
    public String r;
    public String s;
    public DecelerateInterpolator t;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RefreshHeaderView.this.n.setProgress((((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.472f) + 0.528f);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            RefreshHeaderView.this.p.start();
        }
    }

    public RefreshHeaderView(Context context) {
        this(context, null);
    }

    @Override // com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView
    public boolean a() {
        int i = this.j;
        if ((i != 2 && i != 3) || this.l < this.k) {
            return false;
        }
        this.j = 3;
        this.n.clearAnimation();
        this.n.v();
        this.m.setText(getRefreshingString());
        return true;
    }

    @Override // com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView
    public boolean b() {
        return this.j == 3 && this.l == ((float) this.k);
    }

    @Override // com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView
    public void c(float f) {
        this.l = f;
        if (this.i) {
            setTranslationY(this.t.getInterpolation((f / 3.0f) / getHeaderHeight()) * 4.0f * getHeaderHeight());
        }
        if (this.j == 3) {
            return;
        }
        if (f <= 0.0f) {
            this.j = 1;
            this.n.setVisibility(0);
            this.m.setText("");
        }
        if (this.j == 1) {
            if (f > 200.0f) {
                float f2 = (f - 200.0f) / 60.0f;
                if (f2 >= 0.273f) {
                    f2 = 0.273f;
                }
                ValueAnimator valueAnimator = this.p;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    this.n.setProgress(f2);
                }
            }
            if (f >= this.k) {
                this.j = 2;
                this.n.setVisibility(0);
            }
        }
        if (this.j != 2 || f > this.k) {
            return;
        }
        this.j = 1;
        this.n.setVisibility(0);
    }

    @Override // com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView
    public void d() {
        this.j = 4;
        this.n.clearAnimation();
        this.n.setVisibility(0);
        this.m.setText(getRefreshCompleteString());
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.p.cancel();
    }

    @Override // com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView
    public void e() {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            return;
        }
        this.o.start();
    }

    @Override // com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView
    public void f() {
        f2b.o("DefaultHeader", "removeAnimationListener begin");
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.p.cancel();
            this.p = null;
        }
        ValueAnimator valueAnimator2 = this.o;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.o.cancel();
            this.o = null;
        }
    }

    @Override // com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView
    public int getHeaderHeight() {
        return this.k;
    }

    public String getRefreshCompleteString() {
        return this.s;
    }

    public String getRefreshingString() {
        return this.r;
    }

    public void j() {
        if (this.p != null) {
            this.p = null;
        }
        if (this.o != null) {
            this.o = null;
        }
    }

    public void k(Context context, AttributeSet attributeSet, int i) {
        this.j = 1;
        this.k = context.getResources().getDimensionPixelSize(R$dimen.lib_base_share_item_size);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.lib_base_pull_refresh_header, (ViewGroup) this, false);
        addView(viewInflate);
        this.m = (TextView) viewInflate.findViewById(R$id.tv_tip);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R$id.iv_tip);
        this.n = lottieAnimationView;
        lottieAnimationView.setImageAssetsFolder("images");
        l();
    }

    public final void l() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        this.p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.p.setRepeatCount(-1);
        this.p.setInterpolator(new LinearInterpolator());
        this.p.addUpdateListener(new a());
        this.p.addListener(new b());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f);
        this.o = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(600L);
        this.o.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.erg
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.m(valueAnimator);
            }
        });
        this.o.addListener(new c());
    }

    public final /* synthetic */ void m(ValueAnimator valueAnimator) {
        this.n.setProgress((((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.255f) + 0.273f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @Override // com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView
    public void setParent(ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = -this.k;
        viewGroup.addView(this, layoutParams);
    }

    public void setRefreshCompleteString(String str) {
        this.s = str;
    }

    public void setRefreshingString(String str) {
        this.r = str;
    }

    public RefreshHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RefreshHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = 0.3f;
        this.t = new DecelerateInterpolator();
        k(context, attributeSet, i);
    }
}
