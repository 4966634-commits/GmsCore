package com.coui.appcompat.tablayout;

import android.R;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.common.C;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.scrollview.COUIHorizontalScrollView;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.tablayout.R$color;
import com.support.tablayout.R$dimen;
import com.support.tablayout.R$style;
import com.support.tablayout.R$styleable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class COUITabLayout extends COUIHorizontalScrollView {
    public static final Pools.Pool<fh2> s1 = new Pools.SynchronizedPool(16);
    public boolean A0;
    public boolean B0;
    public int C0;
    public int D0;
    public int E0;
    public boolean F0;
    public int G0;
    public int H0;
    public int I0;
    public int J0;
    public int K0;
    public float L0;
    public int M0;
    public float N0;

    @Deprecated
    public int O0;
    public int P0;
    public c Q0;
    public c R0;
    public ValueAnimator S0;
    public ArgbEvaluator T0;
    public ViewPager U0;
    public PagerAdapter V0;
    public DataSetObserver W0;
    public TabLayoutOnPageChangeListener X0;
    public b Y0;
    public boolean Z0;
    public int a1;
    public int b1;
    public int c1;
    public int d1;
    public int e1;
    public int f1;
    public float g1;

    /* renamed from: h1, reason: collision with root package name */
    public float f101h1;
    public int i1;
    public boolean j1;
    public final int k0;
    public int k1;
    public final COUISlidingTabStrip l0;
    public int l1;
    public final ArrayList<fh2> m0;
    public boolean m1;
    public final ArrayList<c> n0;
    public int n1;
    public final Pools.Pool<COUITabView> o0;
    public int o1;
    public int p0;
    public int p1;
    public int q0;
    public int q1;

    /* renamed from: r0, reason: collision with root package name */
    public fh2 f102r0;
    public ArrayList<e> r1;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public ColorStateList w0;
    public Typeface x0;
    public Typeface y0;
    public int z0;

    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {
        public final WeakReference<COUITabLayout> i;
        public int j;
        public int k;

        public TabLayoutOnPageChangeListener(COUITabLayout cOUITabLayout) {
            this.i = new WeakReference<>(cOUITabLayout);
        }

        public void a() {
            this.j = 0;
            this.k = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.j = this.k;
            this.k = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            COUITabLayout cOUITabLayout = this.i.get();
            if (cOUITabLayout != null) {
                int i3 = this.k;
                cOUITabLayout.g0(i, f, i3 != 2 || this.j == 1, (i3 == 2 && this.j == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            COUITabLayout cOUITabLayout = this.i.get();
            if (cOUITabLayout == null || cOUITabLayout.getSelectedTabPosition() == i || i >= cOUITabLayout.getTabCount()) {
                return;
            }
            int i2 = this.k;
            cOUITabLayout.c0(cOUITabLayout.U(i), i2 == 0 || (i2 == 2 && this.j == 0));
        }
    }

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUITabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    public class b implements ViewPager.OnAdapterChangeListener {
        public boolean i;

        public b() {
        }

        public void a(boolean z) {
            this.i = z;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(@NonNull ViewPager viewPager, @Nullable PagerAdapter pagerAdapter, @Nullable PagerAdapter pagerAdapter2) {
            if (COUITabLayout.this.U0 == viewPager) {
                COUITabLayout.this.e0(pagerAdapter2, this.i);
            }
        }
    }

    public interface c {
        void a(fh2 fh2Var);

        void b(fh2 fh2Var);

        void c(fh2 fh2Var);
    }

    public class d extends DataSetObserver {
        public d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            COUITabLayout.this.X();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            COUITabLayout.this.X();
        }
    }

    public class e {
        public Drawable a;
        public View.OnClickListener b;
    }

    public static class f implements c {
        public final ViewPager a;

        public f(ViewPager viewPager) {
            this.a = viewPager;
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void a(fh2 fh2Var) {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void b(fh2 fh2Var) throws Resources.NotFoundException {
            this.a.setCurrentItem(fh2Var.d());
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void c(fh2 fh2Var) {
        }
    }

    public COUITabLayout(Context context) {
        this(context, null);
    }

    public static ColorStateList J(int i, int i2, int i3) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_selected, R.attr.state_enabled}, new int[]{-16842913, -16842910}, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i3, i2, i});
    }

    private int getDefaultHeight() {
        int size = this.m0.size();
        for (int i = 0; i < size; i++) {
            fh2 fh2Var = this.m0.get(i);
            if (fh2Var != null && fh2Var.c() != null && !TextUtils.isEmpty(fh2Var.f())) {
                return 72;
            }
        }
        return 48;
    }

    private float getScrollPosition() {
        return this.l0.getIndicatorPosition();
    }

    private int getTabMinWidth() {
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.l0.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        int childCount = this.l0.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                this.l0.getChildAt(i2).setSelected(i2 == i);
                i2++;
            }
        }
    }

    public void A(@NonNull fh2 fh2Var, int i, boolean z) {
        if (fh2Var.a != this) {
            throw new IllegalArgumentException("COUITab belongs to a different TabLayout.");
        }
        I(fh2Var, i);
        D(fh2Var);
        if (z) {
            fh2Var.j();
        }
    }

    public void B(@NonNull fh2 fh2Var, boolean z) {
        A(fh2Var, this.m0.size(), z);
    }

    public final void C(@NonNull COUITabItem cOUITabItem) {
        fh2 fh2VarW = W();
        CharSequence charSequence = cOUITabItem.i;
        if (charSequence != null) {
            fh2VarW.q(charSequence);
        }
        Drawable drawable = cOUITabItem.j;
        if (drawable != null) {
            fh2VarW.o(drawable);
        }
        int i = cOUITabItem.k;
        if (i != 0) {
            fh2VarW.m(i);
        }
        if (!TextUtils.isEmpty(cOUITabItem.getContentDescription())) {
            fh2VarW.l(cOUITabItem.getContentDescription());
        }
        z(fh2VarW);
    }

    public final void D(fh2 fh2Var) {
        this.l0.addView(fh2Var.b, fh2Var.d(), K());
    }

    public final void E(View view) {
        if (!(view instanceof COUITabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        C((COUITabItem) view);
    }

    public final void F(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() == null || !ViewCompat.isLaidOut(this) || this.l0.c()) {
            f0(i, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iH = H(i, 0.0f);
        if (scrollX != iH) {
            S();
            this.S0.setIntValues(scrollX, iH);
            this.S0.start();
        }
        this.l0.b(i, 300);
    }

    public final void G() {
        m0(true);
    }

    public final int H(int i, float f2) {
        int width;
        int width2 = 0;
        if (getWidth() == 0) {
            return 0;
        }
        View childAt = this.l0.getChildAt(i);
        int i2 = i + 1;
        View childAt2 = i2 < this.l0.getChildCount() ? this.l0.getChildAt(i2) : null;
        if (childAt != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            width = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        } else {
            width = 0;
        }
        if (childAt2 != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt2.getLayoutParams();
            width2 = layoutParams2.rightMargin + childAt2.getWidth() + layoutParams2.leftMargin;
        }
        int width3 = (width / 2) - (getWidth() / 2);
        if (childAt != null) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            width3 += ViewCompat.getLayoutDirection(this) == 0 ? (childAt.getLeft() - layoutParams3.leftMargin) + (getPaddingLeft() / 2) + (getPaddingRight() / 2) : ((childAt.getRight() + layoutParams3.rightMargin) - (getPaddingLeft() / 2)) - (getPaddingRight() / 2);
        }
        int i3 = (int) ((width + width2) * 0.5f * f2);
        return ViewCompat.getLayoutDirection(this) == 0 ? width3 + i3 : width3 - i3;
    }

    public final void I(fh2 fh2Var, int i) {
        fh2Var.p(i);
        this.m0.add(i, fh2Var);
        int size = this.m0.size();
        while (true) {
            i++;
            if (i >= size) {
                return;
            } else {
                this.m0.get(i).p(i);
            }
        }
    }

    public final LinearLayout.LayoutParams K() {
        return new LinearLayout.LayoutParams(1, -1);
    }

    public final COUITabView L(@NonNull fh2 fh2Var) {
        Pools.Pool<COUITabView> pool = this.o0;
        COUITabView cOUITabViewAcquire = pool != null ? pool.acquire() : null;
        if (cOUITabViewAcquire == null) {
            cOUITabViewAcquire = new COUITabView(getContext(), this);
        }
        cOUITabViewAcquire.setTab(fh2Var);
        cOUITabViewAcquire.setFocusable(true);
        cOUITabViewAcquire.setMinimumWidth(getTabMinWidth());
        cOUITabViewAcquire.setEnabled(isEnabled());
        return cOUITabViewAcquire;
    }

    public final void M(@NonNull fh2 fh2Var) {
        for (int size = this.n0.size() - 1; size >= 0; size--) {
            this.n0.get(size).a(fh2Var);
        }
    }

    public final void N(@NonNull fh2 fh2Var) {
        for (int size = this.n0.size() - 1; size >= 0; size--) {
            this.n0.get(size).b(fh2Var);
        }
    }

    public final void O(@NonNull fh2 fh2Var) {
        for (int size = this.n0.size() - 1; size >= 0; size--) {
            this.n0.get(size).c(fh2Var);
        }
    }

    public int P(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    public final void Q(Canvas canvas) throws Resources.NotFoundException {
        int width;
        int scrollX;
        int width2;
        int width3;
        int scrollX2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_button_width);
        if (this.r1.size() == 1) {
            Drawable drawable = this.r1.get(0).a;
            int dimensionPixelSize2 = this.n1;
            if (dimensionPixelSize2 == -1) {
                dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_button_default_horizontal_margin);
            }
            if (ViewCompat.getLayoutDirection(this) == 1) {
                width2 = getScrollX() + dimensionPixelSize2;
                width3 = dimensionPixelSize + dimensionPixelSize2;
                scrollX2 = getScrollX();
            } else {
                width2 = (getWidth() - (dimensionPixelSize + dimensionPixelSize2)) + getScrollX();
                width3 = getWidth() - dimensionPixelSize2;
                scrollX2 = getScrollX();
            }
            int i = width3 + scrollX2;
            int height = getHeight() / 2;
            Resources resources = getResources();
            int i2 = R$dimen.coui_tab_layout_button_default_vertical_margin;
            drawable.setBounds(width2, height - resources.getDimensionPixelSize(i2), i, (getHeight() / 2) + getResources().getDimensionPixelSize(i2));
            drawable.draw(canvas);
            return;
        }
        if (this.r1.size() >= 2) {
            for (int i3 = 0; i3 < this.r1.size(); i3++) {
                int dimensionPixelSize3 = this.n1;
                if (dimensionPixelSize3 == -1) {
                    dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_multi_button_default_horizontal_margin);
                }
                if (ViewCompat.getLayoutDirection(this) == 1) {
                    scrollX = dimensionPixelSize3 + (getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_multi_button_default_padding) * i3);
                    width = getScrollX();
                } else {
                    width = getWidth() - ((dimensionPixelSize3 + dimensionPixelSize) + (getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_multi_button_default_padding) * i3));
                    scrollX = getScrollX();
                }
                int i4 = scrollX + width;
                Drawable drawable2 = this.r1.get(i3).a;
                int height2 = getHeight() / 2;
                Resources resources2 = getResources();
                int i5 = R$dimen.coui_tab_layout_button_default_vertical_margin;
                drawable2.setBounds(i4, height2 - resources2.getDimensionPixelSize(i5), i4 + dimensionPixelSize, (getHeight() / 2) + getResources().getDimensionPixelSize(i5));
                drawable2.draw(canvas);
            }
        }
    }

    public boolean R(int i, boolean z) {
        COUITabView cOUITabView;
        fh2 fh2VarU = U(i);
        if (fh2VarU == null || (cOUITabView = fh2VarU.b) == null) {
            return false;
        }
        cOUITabView.setEnabled(z);
        return true;
    }

    public final void S() {
        if (this.S0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.S0 = valueAnimator;
            valueAnimator.setInterpolator(new fc2());
            this.S0.setDuration(300L);
            this.S0.addUpdateListener(new a());
        }
    }

    public int T(int i, int i2) {
        return Math.min(300, (Math.abs(i - i2) * 50) + 150);
    }

    @Nullable
    public fh2 U(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.m0.get(i);
    }

    public boolean V() {
        return this.m1;
    }

    @NonNull
    public fh2 W() {
        fh2 fh2VarAcquire = s1.acquire();
        if (fh2VarAcquire == null) {
            fh2VarAcquire = new fh2();
        }
        fh2VarAcquire.a = this;
        fh2VarAcquire.b = L(fh2VarAcquire);
        return fh2VarAcquire;
    }

    public void X() {
        int currentItem;
        Y();
        PagerAdapter pagerAdapter = this.V0;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            PagerAdapter pagerAdapter2 = this.V0;
            if (pagerAdapter2 instanceof COUIFragmentStatePagerAdapter) {
                COUIFragmentStatePagerAdapter cOUIFragmentStatePagerAdapter = (COUIFragmentStatePagerAdapter) pagerAdapter2;
                for (int i = 0; i < count; i++) {
                    if (cOUIFragmentStatePagerAdapter.a(i) > 0) {
                        B(W().n(cOUIFragmentStatePagerAdapter.a(i)), false);
                    } else {
                        B(W().q(cOUIFragmentStatePagerAdapter.getPageTitle(i)), false);
                    }
                }
            } else {
                for (int i2 = 0; i2 < count; i2++) {
                    B(W().q(this.V0.getPageTitle(i2)), false);
                }
            }
            ViewPager viewPager = this.U0;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            b0(U(currentItem));
        }
    }

    public void Y() {
        for (int childCount = this.l0.getChildCount() - 1; childCount >= 0; childCount--) {
            Z(childCount);
        }
        Iterator<fh2> it = this.m0.iterator();
        while (it.hasNext()) {
            fh2 next = it.next();
            it.remove();
            next.i();
            s1.release(next);
        }
        this.f102r0 = null;
        this.A0 = false;
    }

    public final void Z(int i) {
        COUITabView cOUITabView = (COUITabView) this.l0.getChildAt(i);
        this.l0.removeViewAt(i);
        if (cOUITabView != null) {
            cOUITabView.d();
            this.o0.release(cOUITabView);
        }
        requestLayout();
    }

    public void a0() {
        int childCount = this.l0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.l0.getChildAt(i);
            if (childAt instanceof COUITabView) {
                ((COUITabView) childAt).getTextView().setTextColor(this.w0);
            }
        }
    }

    public void addOnTabSelectedListener(@NonNull c cVar) {
        if (this.n0.contains(cVar)) {
            return;
        }
        this.n0.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        E(view);
    }

    public void b0(fh2 fh2Var) {
        c0(fh2Var, true);
    }

    public void c0(fh2 fh2Var, boolean z) {
        fh2 fh2Var2 = this.f102r0;
        if (fh2Var2 == fh2Var) {
            if (fh2Var2 != null) {
                M(fh2Var);
                return;
            }
            return;
        }
        int iD = fh2Var != null ? fh2Var.d() : -1;
        if (z) {
            if ((fh2Var2 == null || fh2Var2.d() == -1) && iD != -1) {
                f0(iD, 0.0f, true);
            } else {
                F(iD);
            }
            if (iD != -1) {
                setSelectedTabView(iD);
            }
            this.K0 = iD;
        } else if (isEnabled() && this.F0) {
            performHapticFeedback(302);
        }
        if (fh2Var2 != null) {
            O(fh2Var2);
        }
        this.f102r0 = fh2Var;
        if (fh2Var != null) {
            N(fh2Var);
        }
    }

    public void d0(int i, int i2) {
        ViewCompat.setPaddingRelative(this, i, 0, i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws Resources.NotFoundException {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip != null) {
            if (cOUISlidingTabStrip.getIndicatorBackgroundPaint() != null) {
                canvas.drawRect(this.l0.getIndicatorBackgroundPaddingLeft() + getScrollX(), getHeight() - this.l0.getIndicatorBackgroundHeight(), (getWidth() + getScrollX()) - this.l0.getIndicatorBackgroundPaddingRight(), getHeight(), this.l0.getIndicatorBackgroundPaint());
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            if (this.l0.getSelectedIndicatorPaint() != null) {
                canvas2.drawText(" ", 0.0f, 0.0f, this.l0.getSelectedIndicatorPaint());
                if (this.l0.getIndicatorRight() > this.l0.getIndicatorLeft()) {
                    int paddingLeft = getPaddingLeft() + this.l0.getIndicatorLeft();
                    int paddingLeft2 = getPaddingLeft() + this.l0.getIndicatorRight();
                    int scrollX = (getScrollX() + getPaddingLeft()) - this.f1;
                    int scrollX2 = ((getScrollX() + getWidth()) - getPaddingRight()) + this.f1;
                    if (paddingLeft2 > scrollX && paddingLeft < scrollX2) {
                        if (paddingLeft < scrollX) {
                            paddingLeft = scrollX;
                        }
                        if (paddingLeft2 > scrollX2) {
                            paddingLeft2 = scrollX2;
                        }
                        canvas2.drawRect(paddingLeft, getHeight() - this.l0.v, paddingLeft2, getHeight(), this.l0.getSelectedIndicatorPaint());
                    }
                }
                if (this.j1) {
                    canvas2.drawRect(getLeft(), getHeight() - 1, getScrollX() + getWidth() + this.f1, getHeight(), this.l0.getBottomDividerPaint());
                }
            }
        } else {
            canvas2 = canvas;
        }
        Q(canvas2);
    }

    public void e0(@Nullable PagerAdapter pagerAdapter, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.V0;
        if (pagerAdapter2 != null && (dataSetObserver = this.W0) != null) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.V0 = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.W0 == null) {
                this.W0 = new d();
            }
            pagerAdapter.registerDataSetObserver(this.W0);
        }
        X();
    }

    public void f0(int i, float f2, boolean z) {
        g0(i, f2, z, true);
    }

    public void g0(int i, float f2, boolean z, boolean z2) {
        int iRound = Math.round(i + f2);
        if (iRound < 0 || iRound >= this.l0.getChildCount()) {
            return;
        }
        if (z2) {
            this.l0.n(i, f2);
        } else if (this.l0.r != getSelectedTabPosition()) {
            this.l0.r = getSelectedTabPosition();
            this.l0.r();
        }
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.S0.cancel();
        }
        scrollTo(H(i, f2), 0);
        if (z) {
            h0(iRound, f2);
        }
    }

    public float getDefaultIndicatoRatio() {
        return this.g1;
    }

    public int getIndicatorBackgroundHeight() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundHeight();
    }

    public int getIndicatorBackgroundPaddingLeft() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaddingLeft();
    }

    public int getIndicatorBackgroundPaddingRight() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaddingRight();
    }

    public int getIndicatorBackgroundPaintColor() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaint().getColor();
    }

    public int getIndicatorPadding() {
        return this.f1;
    }

    public float getIndicatorWidthRatio() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return -1.0f;
        }
        return cOUISlidingTabStrip.getIndicatorWidthRatio();
    }

    public int getRequestedTabMaxWidth() {
        return this.z0;
    }

    public int getRequestedTabMinWidth() {
        return this.G0;
    }

    @ColorInt
    public int getSelectedIndicatorColor() {
        return this.b1;
    }

    public int getSelectedTabPosition() {
        fh2 fh2Var = this.f102r0;
        if (fh2Var != null) {
            return fh2Var.d();
        }
        return -1;
    }

    public int getTabCount() {
        return this.m0.size();
    }

    public int getTabGravity() {
        return this.O0;
    }

    public int getTabMinDivider() {
        return this.d1;
    }

    public int getTabMinMargin() {
        return this.e1;
    }

    public int getTabMode() {
        return this.P0;
    }

    public int getTabPaddingBottom() {
        return this.v0;
    }

    public int getTabPaddingEnd() {
        return this.u0;
    }

    public int getTabPaddingStart() {
        return this.s0;
    }

    public int getTabPaddingTop() {
        return this.t0;
    }

    public COUISlidingTabStrip getTabStrip() {
        return this.l0;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.w0;
    }

    public float getTabTextSize() {
        return this.N0;
    }

    public final void h0(int i, float f2) {
        COUITabView cOUITabView;
        float f3;
        if (Math.abs(f2 - this.L0) > 0.5f || f2 == 0.0f) {
            this.K0 = i;
        }
        this.L0 = f2;
        if (i != this.K0 && isEnabled()) {
            COUITabView cOUITabView2 = (COUITabView) this.l0.getChildAt(i);
            if (f2 >= 0.5f) {
                cOUITabView = (COUITabView) this.l0.getChildAt(i - 1);
                f3 = f2 - 0.5f;
            } else {
                cOUITabView = (COUITabView) this.l0.getChildAt(i + 1);
                f3 = 0.5f - f2;
            }
            float f4 = f3 / 0.5f;
            if (cOUITabView.getTextView() != null) {
                cOUITabView.getTextView().setTextColor(((Integer) this.T0.evaluate(f4, Integer.valueOf(this.q0), Integer.valueOf(this.p0))).intValue());
            }
            if (cOUITabView2.getTextView() != null) {
                cOUITabView2.getTextView().setTextColor(((Integer) this.T0.evaluate(f4, Integer.valueOf(this.p0), Integer.valueOf(this.q0))).intValue());
            }
        }
        if (f2 != 0.0f || i >= getTabCount()) {
            return;
        }
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= getTabCount()) {
                this.B0 = true;
                return;
            }
            View childAt = this.l0.getChildAt(i2);
            COUITabView cOUITabView3 = (COUITabView) childAt;
            if (cOUITabView3.getTextView() != null) {
                cOUITabView3.getTextView().setTextColor(this.w0);
            }
            if (i2 != i) {
                z = false;
            }
            childAt.setSelected(z);
            i2++;
        }
    }

    public void i0(int i, int i2) {
        setTabTextColors(J(i, this.c1, i2));
    }

    public void j0(@Nullable ViewPager viewPager, boolean z) {
        k0(viewPager, z, false);
    }

    public final void k0(@Nullable ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.U0;
        if (viewPager2 != null) {
            TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = this.X0;
            if (tabLayoutOnPageChangeListener != null) {
                viewPager2.removeOnPageChangeListener(tabLayoutOnPageChangeListener);
            }
            b bVar = this.Y0;
            if (bVar != null) {
                this.U0.removeOnAdapterChangeListener(bVar);
            }
        }
        c cVar = this.R0;
        if (cVar != null) {
            removeOnTabSelectedListener(cVar);
            this.R0 = null;
        }
        if (viewPager != null) {
            this.U0 = viewPager;
            if (this.X0 == null) {
                this.X0 = new TabLayoutOnPageChangeListener(this);
            }
            this.X0.a();
            viewPager.addOnPageChangeListener(this.X0);
            f fVar = new f(viewPager);
            this.R0 = fVar;
            addOnTabSelectedListener(fVar);
            if (viewPager.getAdapter() != null) {
                e0(viewPager.getAdapter(), z);
            }
            if (this.Y0 == null) {
                this.Y0 = new b();
            }
            this.Y0.a(z);
            viewPager.addOnAdapterChangeListener(this.Y0);
            f0(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.U0 = null;
            e0(null, false);
        }
        this.Z0 = z2;
    }

    public final void l0() {
        int size = this.m0.size();
        for (int i = 0; i < size; i++) {
            this.m0.get(i).s();
        }
    }

    public void m0(boolean z) {
        for (int i = 0; i < this.l0.getChildCount(); i++) {
            COUITabView cOUITabView = (COUITabView) this.l0.getChildAt(i);
            cOUITabView.setMinimumWidth(getTabMinWidth());
            if (cOUITabView.getTextView() != null) {
                ViewCompat.setPaddingRelative(cOUITabView.getTextView(), this.s0, this.t0, this.u0, this.v0);
            }
            if (z) {
                cOUITabView.requestLayout();
            }
        }
    }

    public final void n0() {
        this.p0 = this.w0.getDefaultColor();
        int colorForState = this.w0.getColorForState(new int[]{R.attr.state_enabled, R.attr.state_selected}, zb2.b(getContext(), R$attr.couiColorPrimaryText, 0));
        this.q0 = colorForState;
        this.H0 = Math.abs(Color.red(colorForState) - Color.red(this.p0));
        this.I0 = Math.abs(Color.green(this.q0) - Color.green(this.p0));
        this.J0 = Math.abs(Color.blue(this.q0) - Color.blue(this.p0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.U0 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                k0((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A0 = false;
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.Z0) {
            setupWithViewPager(null);
            this.Z0 = false;
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getTabCount(), false, 0));
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            for (int i = 0; i < this.r1.size(); i++) {
                if (this.r1.get(i).b != null && this.r1.get(i).a.getBounds().contains(((int) motionEvent.getX()) + getScrollX(), (int) motionEvent.getY())) {
                    return true;
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.B0 || (i5 = this.K0) < 0 || i5 >= this.l0.getChildCount()) {
            return;
        }
        this.B0 = false;
        scrollTo(H(this.K0, 0.0f), 0);
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iP = P(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(iP, View.MeasureSpec.getSize(i2)), 1073741824);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(iP, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.q1 == -1) {
            this.z0 = (int) (size * 0.7f);
        }
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            setMeasuredDimension(0, 0);
            return;
        }
        int i3 = this.P0;
        if (i3 == 0) {
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), i2);
        } else if (i3 == 1) {
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        }
        setMeasuredDimension(size, getChildAt(0).getMeasuredHeight());
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            for (int i = 0; i < this.r1.size(); i++) {
                if (this.r1.get(i).b != null && this.r1.get(i).a.getBounds().contains(((int) motionEvent.getX()) + getScrollX(), (int) motionEvent.getY())) {
                    this.r1.get(i).b.onClick(this);
                    return true;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeOnTabSelectedListener(@NonNull c cVar) {
        this.n0.remove(cVar);
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView
    public void setEnableVibrator(boolean z) {
        this.F0 = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.l0.setSelectedIndicatorColor(z ? this.b1 : this.o1);
        for (int i = 0; i < getTabCount(); i++) {
            R(i, z);
        }
    }

    public void setIndicatorAnimTime(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip != null) {
            cOUISlidingTabStrip.setIndicatorAnimTime(i);
        }
    }

    public void setIndicatorBackgroundColor(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.getIndicatorBackgroundPaint().setColor(i);
    }

    public void setIndicatorBackgroundHeight(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundHeight(i);
    }

    public void setIndicatorBackgroundPaddingLeft(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundPaddingLeft(i);
    }

    public void setIndicatorBackgroundPaddingRight(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundPaddingRight(i);
    }

    public void setIndicatorPadding(int i) {
        this.f1 = i;
        requestLayout();
    }

    public void setIndicatorWidthRatio(float f2) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.l0;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        this.g1 = f2;
        cOUISlidingTabStrip.setIndicatorWidthRatio(f2);
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable c cVar) {
        c cVar2 = this.Q0;
        if (cVar2 != null) {
            removeOnTabSelectedListener(cVar2);
        }
        this.Q0 = cVar;
        if (cVar != null) {
            addOnTabSelectedListener(cVar);
        }
    }

    public void setRequestedTabMaxWidth(int i) {
        this.z0 = i;
        this.q1 = i;
    }

    public void setRequestedTabMinWidth(int i) {
        this.G0 = i;
        this.p1 = i;
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        S();
        this.S0.addListener(animatorListener);
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i) {
        this.l0.setSelectedIndicatorColor(i);
        this.b1 = i;
    }

    public void setSelectedTabIndicatorHeight(int i) {
        this.l0.setSelectedIndicatorHeight(i);
    }

    public void setTabGravity(int i) {
    }

    public void setTabMinDivider(int i) {
        this.d1 = i;
        requestLayout();
    }

    public void setTabMinMargin(int i) {
        this.e1 = i;
        ViewCompat.setPaddingRelative(this, i, 0, i, 0);
        requestLayout();
    }

    public void setTabMode(int i) {
        if (i != this.P0) {
            this.P0 = i;
            G();
        }
    }

    public void setTabPaddingBottom(int i) {
        this.v0 = i;
        requestLayout();
    }

    public void setTabPaddingEnd(int i) {
        this.u0 = i;
        requestLayout();
    }

    public void setTabPaddingStart(int i) {
        this.s0 = i;
        requestLayout();
    }

    public void setTabPaddingTop(int i) {
        this.t0 = i;
        requestLayout();
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.w0 != colorStateList) {
            this.w0 = colorStateList;
            n0();
            l0();
        }
    }

    public void setTabTextSize(float f2) {
        if (this.l0 != null) {
            this.f101h1 = f2;
            this.N0 = f2;
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter) {
        e0(pagerAdapter, false);
    }

    public void setUpdateindicatorposition(boolean z) {
        this.m1 = z;
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        j0(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public void z(@NonNull fh2 fh2Var) {
        B(fh2Var, this.m0.isEmpty());
    }

    public COUITabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.tablayout.R$attr.couiTabLayoutStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        E(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public COUITabLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.COUITabLayoutBaseStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        E(view);
    }

    public COUITabLayout(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.m0 = new ArrayList<>();
        this.n0 = new ArrayList<>();
        this.o0 = new Pools.SimplePool(12);
        this.z0 = -1;
        this.K0 = 0;
        this.L0 = 0.0f;
        this.T0 = new ArgbEvaluator();
        this.m1 = false;
        this.r1 = new ArrayList<>();
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.l1 = styleAttribute;
            if (styleAttribute == 0) {
                this.l1 = i;
            }
        } else {
            this.l1 = i;
        }
        this.x0 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        this.y0 = Typeface.create(C.SANS_SERIF_NAME, 0);
        setHorizontalScrollBarEnabled(false);
        COUISlidingTabStrip cOUISlidingTabStrip = new COUISlidingTabStrip(context, this);
        this.l0 = cOUISlidingTabStrip;
        super.addView(cOUISlidingTabStrip, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUITabLayout, i, i2);
        cOUISlidingTabStrip.setSelectedIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabIndicatorHeight, 0));
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITabLayout_couiTabIndicatorColor, 0);
        this.b1 = color;
        cOUISlidingTabStrip.setSelectedIndicatorColor(color);
        this.i1 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITabLayout_couiTabBottomDividerColor, 0);
        this.j1 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITabLayout_couiTabBottomDividerEnabled, false);
        cOUISlidingTabStrip.setBottomDividerColor(this.i1);
        setIndicatorBackgroundHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabIndicatorBackgroundHeight, 0));
        setIndicatorBackgroundColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUITabLayout_couiTabIndicatorBackgroundColor, 0));
        setIndicatorBackgroundPaddingLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabIndicatorBackgroundPaddingLeft, 0));
        setIndicatorBackgroundPaddingRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabIndicatorBackgroundPaddingRight, 0));
        setIndicatorWidthRatio(typedArrayObtainStyledAttributes.getFloat(R$styleable.COUITabLayout_couiTabIndicatorWidthRatio, 0.0f));
        this.a1 = getResources().getDimensionPixelOffset(R$dimen.coui_tablayout_default_resize_height);
        this.k1 = getResources().getDimensionPixelOffset(R$dimen.tablayout_long_text_view_height);
        this.d1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUITabLayout_couiTabMinDivider, -1);
        this.e1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUITabLayout_couiTabMinMargin, -1);
        this.f1 = getResources().getDimensionPixelOffset(R$dimen.coui_tablayout_indicator_padding);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPadding, -1);
        this.s0 = dimensionPixelSize;
        this.t0 = dimensionPixelSize;
        this.u0 = dimensionPixelSize;
        this.v0 = dimensionPixelSize;
        this.s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPaddingStart, dimensionPixelSize);
        this.t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPaddingTop, this.t0);
        this.u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPaddingEnd, this.u0);
        this.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPaddingBottom, this.v0);
        this.s0 = Math.max(0, this.s0);
        this.t0 = Math.max(0, this.t0);
        this.u0 = Math.max(0, this.u0);
        this.v0 = Math.max(0, this.v0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUITabLayout_couiTabTextAppearance, R$style.TextAppearance_Design_COUITab);
        this.M0 = resourceId;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, androidx.appcompat.R.styleable.TextAppearance);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(androidx.appcompat.R.styleable.TextAppearance_android_textSize, 0);
            this.N0 = dimensionPixelSize2;
            this.f101h1 = dimensionPixelSize2;
            this.w0 = typedArrayObtainStyledAttributes2.getColorStateList(androidx.appcompat.R.styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes2.recycle();
            int i3 = R$styleable.COUITabLayout_couiTabTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i3)) {
                this.w0 = typedArrayObtainStyledAttributes.getColorStateList(i3);
            }
            this.c1 = zb2.b(getContext(), R$attr.couiColorDisabledNeutral, 0);
            int i4 = R$styleable.COUITabLayout_couiTabSelectedTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i4)) {
                this.w0 = J(this.w0.getDefaultColor(), this.c1, typedArrayObtainStyledAttributes.getColor(i4, 0));
            }
            this.G0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabMinWidth, -1);
            this.k0 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUITabLayout_couiTabBackground, 0);
            this.P0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUITabLayout_couiTabMode, 1);
            this.O0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUITabLayout_couiTabGravity, 0);
            this.F0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITabLayout_couiTabEnableVibrator, true);
            this.o1 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITabLayout_couiTabIndicatorDisableColor, getResources().getColor(R$color.couiTabIndicatorDisableColor));
            int i5 = R$styleable.COUITabLayout_couiTabTextSize;
            if (typedArrayObtainStyledAttributes.hasValue(i5)) {
                float dimension = typedArrayObtainStyledAttributes.getDimension(i5, 0.0f);
                this.N0 = dimension;
                this.f101h1 = dimension;
            }
            this.p1 = this.G0;
            this.q1 = this.z0;
            this.n1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUITabLayout_couiTabButtonMarginEnd, -1);
            typedArrayObtainStyledAttributes.recycle();
            this.C0 = context.getResources().getDimensionPixelSize(com.support.reddot.R$dimen.coui_dot_horizontal_offset);
            this.D0 = context.getResources().getDimensionPixelSize(com.support.reddot.R$dimen.coui_dot_vertical_offset_only_red);
            this.E0 = context.getResources().getDimensionPixelSize(com.support.reddot.R$dimen.coui_dot_vertical_offset_number_red);
            G();
            n0();
            setOverScrollMode(1);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        E(view);
    }
}
