package com.coui.appcompat.banner;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.banner.adapter.COUIBannerBaseAdapter;
import com.coui.appcompat.banner.pageTransformer.COUIMarginPageTransformer;
import com.coui.appcompat.banner.pageTransformer.COUIScalePageTransformer;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.v92;
import com.oplus.aiunit.vision.zh2;
import com.support.nearx.R$id;
import com.support.nearx.R$layout;
import com.support.nearx.R$styleable;

/* loaded from: classes9.dex */
public class COUIBanner extends ConstraintLayout {
    public Interpolator A;
    public final Runnable B;
    public COUIBannerRecyclerView i;
    public ViewPager2 j;
    public zh2 k;
    public COUIPageIndicatorKit l;
    public COUIBannerBaseAdapter m;
    public CompositePageTransformer n;
    public ViewPager2.OnPageChangeCallback o;
    public COUIBannerOnPageChangeCallback p;
    public int q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public int x;
    public int y;
    public int z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIBanner.this.i();
            if (COUIBanner.this.g()) {
                COUIBanner.this.p();
            }
        }
    }

    public COUIBanner(@NonNull Context context) {
        this(context, null);
    }

    private void f() {
        this.j = (ViewPager2) findViewById(R$id.viewpager);
        this.l = (COUIPageIndicatorKit) findViewById(R$id.indicator);
        COUIBannerRecyclerView cOUIBannerRecyclerView = (COUIBannerRecyclerView) findViewById(R$id.recycler);
        this.i = cOUIBannerRecyclerView;
        if (this.x == 0) {
            this.l.setVisibility(0);
            this.j.setVisibility(0);
            this.i.setVisibility(8);
        } else {
            cOUIBannerRecyclerView.setVisibility(0);
            this.l.setVisibility(8);
            this.j.setVisibility(8);
        }
    }

    private void setInfiniteLoop(boolean z) {
        this.w = z;
        if (!h()) {
            setAutoLoop(false);
        }
        setStartPosition(h() ? this.q : 0);
    }

    private void setRecyclerViewPadding(int i) {
        n(i, i);
    }

    private void setTypeWithDataChange(int i) {
        this.x = i;
        f();
        COUIBannerBaseAdapter cOUIBannerBaseAdapter = this.m;
        if (cOUIBannerBaseAdapter == null) {
            sd2.c("COUIBanner", "setTypeWithDataChange mBannerAdapter is null");
        } else {
            cOUIBannerBaseAdapter.C(i);
            setBannerAdapter(this.m);
        }
    }

    public void c(@NonNull ViewPager2.PageTransformer pageTransformer) {
        this.n.addTransformer(pageTransformer);
    }

    public final void d() {
        this.l.setDotsCount(this.m.w());
        this.l.setCurrentPosition(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if ((action == 1 || action == 3) && g() && this.x == 0) {
                p();
            }
        } else if (g() && this.x == 0) {
            k();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        this.p = new COUIBannerOnPageChangeCallback(this);
        this.n = new CompositePageTransformer();
        this.j.setOrientation(0);
        this.j.setOffscreenPageLimit(2);
        this.j.registerOnPageChangeCallback(this.p);
        this.j.setPageTransformer(this.n);
        zh2 zh2Var = new zh2(this.j);
        this.k = zh2Var;
        zh2Var.e(this.z);
        this.k.f(this.A);
        o(this.t, this.u, this.v, 1.0f);
    }

    public boolean g() {
        return this.r;
    }

    public COUIBannerBaseAdapter getAdapter() {
        return this.m;
    }

    public int getCurrentItem() {
        return this.j.getCurrentItem();
    }

    public COUIPageIndicatorKit getIndicator() {
        return this.l;
    }

    public int getItemCount() {
        if (getAdapter() != null) {
            return getAdapter().getItemCount();
        }
        return 0;
    }

    public int getLeftItemWidth() {
        return this.t;
    }

    public int getLoopDuration() {
        return this.s;
    }

    public ViewPager2.OnPageChangeCallback getOnPageChangeCallback() {
        return this.o;
    }

    public int getPageMargin() {
        return this.v;
    }

    public int getRealCount() {
        if (getAdapter() != null) {
            return getAdapter().w();
        }
        return 0;
    }

    public int getRightItemWidth() {
        return this.u;
    }

    public int getType() {
        return this.x;
    }

    public boolean h() {
        return this.w;
    }

    public void i() {
        if (this.x != 0) {
            return;
        }
        this.k.g(((-(getPageMargin() * 2)) - getLeftItemWidth()) - getRightItemWidth());
        this.k.d();
    }

    public final void j(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIBanner);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIBanner_couiBannerType, 0);
        this.x = integer;
        this.y = integer;
        this.r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBanner_couiAutoLoop, true);
        this.s = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIBanner_couiLoopDuration, 5);
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIBanner_couiLeftItemWidth, 0);
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIBanner_couiRightItemWidth, 0);
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIBanner_couiPageMargin, v92.a);
        if (getContext().getResources().getConfiguration().screenWidthDp >= 600) {
            this.x = 1;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void k() {
        if (getHandler() == null) {
            sd2.c("COUIBanner", "removeLoopTask getHandler() is null");
        } else {
            getHandler().removeCallbacks(this.B);
        }
    }

    public final void l(COUIBannerBaseAdapter cOUIBannerBaseAdapter, boolean z) {
        this.m = cOUIBannerBaseAdapter;
        cOUIBannerBaseAdapter.C(getType());
        if (this.x != 0) {
            this.i.setAdapter(cOUIBannerBaseAdapter);
            return;
        }
        setInfiniteLoop(z);
        this.j.setAdapter(cOUIBannerBaseAdapter);
        m(this.q, false);
        d();
    }

    public void m(int i, boolean z) {
        this.j.setCurrentItem(i, z);
    }

    public final void n(int i, int i2) {
        if (this.j.getOrientation() == 1) {
            ViewPager2 viewPager2 = this.j;
            viewPager2.setPadding(viewPager2.getPaddingLeft(), i, this.j.getPaddingRight(), i2);
        } else {
            ViewPager2 viewPager22 = this.j;
            viewPager22.setPadding(i, viewPager22.getPaddingTop(), i2, this.j.getPaddingBottom());
        }
        this.j.setClipToPadding(false);
        this.j.setClipChildren(false);
    }

    public void o(@Px int i, @Px int i2, @Px int i3, float f) {
        if (i3 > 0) {
            c(new COUIMarginPageTransformer(i3));
        }
        if (f < 1.0f && f > 0.0f) {
            c(new COUIScalePageTransformer(f));
        }
        n(i + i3, i2 + i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g() && this.x == 0) {
            p();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.screenWidthDp >= 600) {
            setTypeWithDataChange(1);
            return;
        }
        int i = this.x;
        int i2 = this.y;
        if (i != i2) {
            setType(i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    public final void p() {
        if (getHandler() == null) {
            sd2.c("COUIBanner", "startLoopTask getHandler() is null");
        } else {
            getHandler().removeCallbacks(this.B);
            getHandler().postDelayed(this.B, (this.s * 1000) + this.z);
        }
    }

    public void release() {
        if (getHandler() != null) {
            sd2.c("COUIBanner", "release getHandler() is null");
            getHandler().removeCallbacksAndMessages(null);
        }
        this.i.removeAllViews();
        this.j.removeAllViews();
        this.l.removeAllViews();
    }

    public void setAutoLoop(boolean z) {
        if (!z) {
            k();
        } else if (this.x == 0) {
            p();
        }
        if (this.x == 1) {
            return;
        }
        this.r = z;
    }

    public void setBannerAdapter(COUIBannerBaseAdapter cOUIBannerBaseAdapter) {
        l(cOUIBannerBaseAdapter, true);
    }

    public void setCurrentItem(int i) {
        m(i, true);
    }

    public void setDuration(int i) {
        this.z = i;
        this.k.e(i);
    }

    public void setInterpolator(Interpolator interpolator) {
        this.A = interpolator;
        this.k.f(interpolator);
    }

    public void setLeftItemWidth(int i) {
        this.t = i;
        o(i, this.u, this.v, 1.0f);
    }

    public void setLoopDuration(int i) {
        this.s = i;
        if (g() && this.x == 0) {
            p();
        }
    }

    public void setPageMargin(int i) {
        this.v = i;
        o(this.t, this.u, i, 1.0f);
    }

    public void setPageTransformer(@NonNull ViewPager2.PageTransformer pageTransformer) {
        this.j.setPageTransformer(pageTransformer);
    }

    public void setRightItemWidth(int i) {
        this.u = i;
        o(this.t, i, this.v, 1.0f);
    }

    public void setStartPosition(int i) {
        this.q = i;
    }

    public void setType(int i) {
        this.x = i;
        this.y = i;
        setTypeWithDataChange(i);
    }

    public COUIBanner(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIBanner(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = 1;
        this.r = true;
        this.s = 5;
        this.t = 0;
        this.u = 0;
        this.v = v92.a;
        this.w = true;
        this.x = 0;
        this.y = 0;
        this.z = 950;
        this.A = new PathInterpolator(0.2f, 0.0f, 0.1f, 1.0f);
        this.B = new a();
        LayoutInflater.from(context).inflate(R$layout.coui_banner_content_layout, this);
        if (attributeSet != null) {
            j(context, attributeSet);
        }
        f();
        e();
    }
}
