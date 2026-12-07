package com.coui.appcompat.sidenavigation;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.sidenavigation.COUISideNavigationBar;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.sidenavigationbar.R$dimen;
import com.support.sidenavigationbar.R$styleable;
import java.lang.reflect.Field;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class COUISideNavigationBar extends DrawerLayout {
    public static final String R = "COUISideNavigationBar";
    public static final ArgbEvaluator W = new ArgbEvaluator();
    public boolean A;
    public boolean B;
    public boolean C;
    public View D;
    public View E;
    public View F;
    public float G;
    public float H;
    public float I;
    public float L;
    public ValueAnimator M;
    public List<b> Q;
    public final DrawerLayout.DrawerListener i;
    public ResponsiveUIModel j;
    public WindowSizeClass k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public boolean z;

    public static class COUISideNavigationBarSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISideNavigationBarSavedState> CREATOR = new a();
        public int mExplicitDrawerState;
        public int mImplicitDrawerState;
        public boolean mIsEditState;

        public class a implements Parcelable.Creator<COUISideNavigationBarSavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public COUISideNavigationBarSavedState createFromParcel(Parcel parcel) {
                return new COUISideNavigationBarSavedState(parcel, COUISideNavigationBarSavedState.class.getClassLoader());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public COUISideNavigationBarSavedState[] newArray(int i) {
                return new COUISideNavigationBarSavedState[i];
            }
        }

        public COUISideNavigationBarSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "COUISideNavigationBarSavedState { " + Integer.toHexString(System.identityHashCode(this)) + " IsEditStat=" + this.mIsEditState + " ImplicitDrawerState=" + this.mImplicitDrawerState + " ExplicitDrawerState=" + this.mExplicitDrawerState + " }";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mIsEditState ? 1 : 0);
            parcel.writeInt(this.mImplicitDrawerState);
            parcel.writeInt(this.mExplicitDrawerState);
        }

        public COUISideNavigationBarSavedState(Parcel parcel) {
            super(parcel);
            this.mIsEditState = parcel.readInt() != 0;
            this.mImplicitDrawerState = parcel.readInt();
            this.mExplicitDrawerState = parcel.readInt();
        }

        @RequiresApi(api = 24)
        public COUISideNavigationBarSavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.mIsEditState = parcel.readInt() != 0;
            this.mImplicitDrawerState = parcel.readInt();
            this.mExplicitDrawerState = parcel.readInt();
        }
    }

    public class a implements DrawerLayout.DrawerListener {
        public a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerClosed(@NonNull View view) {
            if (COUISideNavigationBar.this.Q != null) {
                for (int size = COUISideNavigationBar.this.Q.size() - 1; size >= 0; size--) {
                    ((b) COUISideNavigationBar.this.Q.get(size)).onDrawerClosed(view);
                }
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerOpened(@NonNull View view) {
            if (COUISideNavigationBar.this.Q != null) {
                for (int size = COUISideNavigationBar.this.Q.size() - 1; size >= 0; size--) {
                    ((b) COUISideNavigationBar.this.Q.get(size)).onDrawerOpened(view);
                }
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerSlide(@NonNull View view, float f) {
            if (COUISideNavigationBar.this.Q != null) {
                for (int size = COUISideNavigationBar.this.Q.size() - 1; size >= 0; size--) {
                    ((b) COUISideNavigationBar.this.Q.get(size)).b(view, f, (int) (COUISideNavigationBar.this.getDrawerViewWidth() * f), COUISideNavigationBar.this.l);
                }
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerStateChanged(int i) {
            if (COUISideNavigationBar.this.Q != null) {
                for (int size = COUISideNavigationBar.this.Q.size() - 1; size >= 0; size--) {
                    ((b) COUISideNavigationBar.this.Q.get(size)).onDrawerStateChanged(i);
                }
            }
        }
    }

    public interface b {
        void a(int i, int i2, int i3);

        void b(View view, float f, int i, int i2);

        void c(int i);

        void onDrawerClosed(View view);

        void onDrawerOpened(View view);

        void onDrawerStateChanged(int i);
    }

    public COUISideNavigationBar(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(COUISideNavigationBar cOUISideNavigationBar, ValueAnimator valueAnimator) {
        cOUISideNavigationBar.getClass();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        cOUISideNavigationBar.L = animatedFraction;
        cOUISideNavigationBar.setScrimColor(((Integer) W.evaluate(animatedFraction, 0, Integer.valueOf(cOUISideNavigationBar.r))).intValue());
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public void closeDrawer(@NonNull View view, boolean z) {
        super.closeDrawer(view, z);
        int i = this.p - this.q;
        int i2 = this.o;
        this.o = 0;
        if (i > 0) {
            l(1, i2);
        } else {
            l(0, i2);
        }
        sd2.a(R, "close drawer window weight = " + this.p + " content weight = " + this.q + " drawerMode = " + this.l);
        if (this.l == 1) {
            this.n = 0;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public void computeScroll() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.computeScroll();
        if (this.y != 0 || n()) {
            return;
        }
        m(DrawerLayout.class, this, "mScrimOpacity", 0);
    }

    public int d(int i, int i2) {
        int i3 = this.m;
        if (i3 == -1) {
            i3 = this.l;
        }
        boolean z = i3 == 0;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), i) || z) {
            return this.u;
        }
        if (COUIResponsiveUtils.isMediumScreen(getContext(), i, i2) || COUIResponsiveUtils.isLargeScreen(getContext(), i, i2)) {
            return Math.min(this.v, (int) (i * 0.382f));
        }
        return 0;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0) {
            int action = motionEvent.getAction();
            if ((action == 9 || action == 7) && !n() && dispatchHoverEvent(motionEvent)) {
                return true;
            }
            if (action == 10 && dispatchHoverEvent(motionEvent)) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (view != this.F) {
            return super.drawChild(canvas, view, j);
        }
        if (j()) {
            this.F.setTranslationX(this.D.getLeft() + this.w);
        } else {
            this.F.setTranslationX(this.D.getRight());
        }
        m(DrawerLayout.class, this, "mScrimColor", 0);
        boolean zDrawChild = super.drawChild(canvas, view, j);
        m(DrawerLayout.class, this, "mScrimColor", Integer.valueOf(this.y));
        return zDrawChild;
    }

    public final void e(View view, int i, int i2) {
        if (view == null) {
            return;
        }
        this.s = d(getMeasuredWidth(), getMeasuredHeight());
        DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) view.getLayoutParams();
        sd2.a(R, "calculateDrawerWidth: params.width = " + ((ViewGroup.MarginLayoutParams) layoutParams).width + " mDrawerViewWidth = " + this.s);
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
        int i4 = this.s;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i4;
            view.setLayoutParams(layoutParams);
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, this.t + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height);
            int width = view.getWidth();
            view.measure(childMeasureSpec, childMeasureSpec2);
            List<b> list = this.Q;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.Q.get(size).a(width, this.s, this.l);
                }
            }
        }
    }

    public final void f() {
        if (this.D == null || this.E == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (this.D == null && i(childAt)) {
                    this.D = childAt;
                }
                if (this.E == null && g(childAt)) {
                    this.E = childAt;
                }
            }
        }
    }

    public boolean g(View view) {
        return ((DrawerLayout.LayoutParams) view.getLayoutParams()).gravity == 0;
    }

    public View getContentView() {
        if (this.E == null) {
            f();
        }
        return this.E;
    }

    public int getDrawerMode() {
        return this.l;
    }

    public View getDrawerView() {
        if (this.D == null) {
            f();
        }
        return this.D;
    }

    public int getDrawerViewWidth() {
        return this.s;
    }

    public boolean getHandlerEditModeMask() {
        return this.B;
    }

    public boolean getIsInEditState() {
        return this.z;
    }

    public boolean h() {
        return this.o == 1;
    }

    public boolean i(View view) {
        int absoluteGravity = GravityCompat.getAbsoluteGravity(((DrawerLayout.LayoutParams) view.getLayoutParams()).gravity, ViewCompat.getLayoutDirection(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean j() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    public final boolean k(float f, float f2) {
        View drawerView = getDrawerView();
        return drawerView != null && f >= drawerView.getX() && f < drawerView.getX() + ((float) drawerView.getWidth()) && f2 >= drawerView.getY() && f2 < drawerView.getY() + ((float) drawerView.getHeight());
    }

    public final void l(int i, int i2) {
        sd2.a(R, "setDrawerMode drawer mode = " + this.l + " new mode = " + i);
        if (this.l == i) {
            return;
        }
        this.l = i;
        if (i == 1 && !this.z) {
            setScrimColor(0);
            if (this.n == -1) {
                this.n = i2 == 1 ? 1 : 0;
            }
        } else if (i == 0) {
            setScrimColor(this.r);
        }
        List<b> list = this.Q;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.Q.get(size).c(this.l);
            }
        }
        p();
    }

    public final void m(Class cls, Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (Exception e) {
            Log.e(R, "setReflectField error: " + e.getMessage());
        }
    }

    public final boolean n() {
        if (this.z) {
            return true;
        }
        return this.l == 0 && h();
    }

    public final void o(boolean z) {
        if (this.M == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.M = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.pg2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISideNavigationBar.a(this.i, valueAnimator);
                }
            });
        }
        if (this.M.isRunning()) {
            this.M.cancel();
        }
        this.M.setCurrentFraction(this.L);
        if (z) {
            this.M.start();
        } else {
            this.M.reverse();
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
        this.C = true;
        if (this.F.getParent() == null) {
            addView(this.F, new DrawerLayout.LayoutParams(this.w, -1));
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.G = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        requestLayout();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D = null;
        this.E = null;
        this.C = true;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        return (this.l != 1 || k(motionEvent.getX(), motionEvent.getY())) ? (motionEvent.getActionMasked() == 0 && zOnInterceptTouchEvent) ? this.l == 0 : zOnInterceptTouchEvent : this.z;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.C = false;
        this.F.layout(-this.w, getTop(), 0, getBottom());
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        q();
        e(getDrawerView(), i, i2);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        COUISideNavigationBarSavedState cOUISideNavigationBarSavedState = (COUISideNavigationBarSavedState) parcelable;
        super.onRestoreInstanceState(cOUISideNavigationBarSavedState.getSuperState());
        this.z = cOUISideNavigationBarSavedState.mIsEditState;
        this.n = cOUISideNavigationBarSavedState.mImplicitDrawerState;
        this.o = cOUISideNavigationBarSavedState.mExplicitDrawerState;
        requestLayout();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public Parcelable onSaveInstanceState() {
        COUISideNavigationBarSavedState cOUISideNavigationBarSavedState = new COUISideNavigationBarSavedState(super.onSaveInstanceState());
        cOUISideNavigationBarSavedState.mIsEditState = this.z;
        cOUISideNavigationBarSavedState.mImplicitDrawerState = this.n;
        cOUISideNavigationBarSavedState.mExplicitDrawerState = this.o;
        return cOUISideNavigationBarSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.m;
        if (i5 != -1) {
            l(i5, this.o);
            this.m = -1;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.H = x;
            this.I = y;
        } else if (actionMasked == 1 && this.l == 0 && !this.z) {
            float x2 = motionEvent.getX() - this.H;
            float y2 = motionEvent.getY() - this.I;
            View drawerView = getDrawerView();
            float f = (x2 * x2) + (y2 * y2);
            float f2 = this.G;
            if (f < f2 * f2 && drawerView != null) {
                super.closeDrawer(drawerView, true);
                this.o = 0;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public void openDrawer(@NonNull View view, boolean z) {
        super.openDrawer(view, z);
        int i = this.p - this.q;
        int i2 = this.o;
        this.o = 1;
        if (i > 0) {
            l(1, i2);
        } else {
            l(0, i2);
        }
        sd2.a(R, "open drawer window weight = " + this.p + " content weight = " + this.q + " drawerMode = " + this.l);
        if (this.l == 1) {
            this.n = 1;
        }
    }

    public final void p() {
        if (n()) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewCompat.setImportantForAccessibility(getChildAt(i), 1);
        }
        ViewCompat.removeAccessibilityAction(this, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS.getId());
    }

    public final void q() {
        ResponsiveUIModel responsiveUIModel = this.j;
        if (responsiveUIModel == null) {
            this.j = new ResponsiveUIModel(getContext(), getMeasuredWidth(), getMeasuredHeight());
        } else {
            responsiveUIModel.rebuild(getMeasuredWidth(), getMeasuredHeight());
        }
        String str = R;
        StringBuilder sb = new StringBuilder();
        sb.append("old window size = ");
        WindowSizeClass windowSizeClass = this.k;
        sb.append(windowSizeClass == null ? AbstractJsonLexerKt.NULL : windowSizeClass.toString());
        sb.append(" current window size = ");
        sb.append(this.j.windowSizeClass());
        sd2.a(str, sb.toString());
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            this.p = 1;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), getMeasuredHeight())) {
            this.p = 2;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), getMeasuredHeight())) {
            this.p = 3;
        }
        if (this.j.windowSizeClass().equals(this.k)) {
            return;
        }
        this.k = this.j.windowSizeClass();
        View drawerView = getDrawerView();
        if (drawerView == null) {
            sd2.c(str, "drawerView is Empty!");
            return;
        }
        int i = this.p - this.q;
        sd2.a(str, "window weight = " + this.p + " content weight = " + this.q + " edit = " + this.z + " implicit state = " + this.n + " isDrawerOpening = " + h());
        if (i <= 0) {
            if (!this.C && !this.z && this.n != 1 && h()) {
                super.closeDrawer(drawerView, false);
                this.o = 0;
            }
            this.m = 0;
            return;
        }
        if (!this.C) {
            if (this.z) {
                this.n = h() ? 1 : 0;
            } else if (this.n == 0 && h()) {
                super.closeDrawer(drawerView, false);
                this.o = 0;
            } else if (this.n == 1) {
                super.openDrawer(drawerView, false);
                this.o = 1;
            }
        }
        this.m = 1;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public void setDrawerLockMode(int i, int i2) {
    }

    public void setHandlerEditModeMask(boolean z) {
        this.B = z;
    }

    public void setIsInEditState(boolean z) {
        if (this.z == z) {
            return;
        }
        if (this.B && this.l == 1) {
            o(z);
        }
        this.z = z;
    }

    public void setParentChildHierarchy(boolean z) {
        sd2.a(R, "setParentChildHierarchy = " + z);
        this.A = z;
        this.q = z ? 2 : 1;
        requestLayout();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public void setScrimColor(int i) {
        this.y = i;
        super.setScrimColor(i);
    }

    public COUISideNavigationBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"RestrictedApi"})
    public COUISideNavigationBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new a();
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.o = -1;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.y = -1728053248;
        this.z = false;
        this.B = true;
        this.C = true;
        this.L = 0.0f;
        this.M = null;
        this.t = (int) ((getResources().getDisplayMetrics().density * 64.0f) + 0.5f);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, R$styleable.COUISideNavigationBar, i, 0);
        this.A = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISideNavigationBar_isParentChildHierarchy, false);
        this.u = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_bar_min_width);
        this.v = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_bar_max_width);
        this.w = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_drawer_divider_width);
        this.x = zb2.b(getContext(), R$attr.couiColorDivider, R$color.coui_color_divider);
        tintTypedArrayObtainStyledAttributes.recycle();
        this.G = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.r = ResourcesCompat.getColor(getResources(), R$color.coui_color_mask, getContext().getTheme());
        l(0, this.o);
        super.setDrawerLockMode(2, 3);
        super.setDrawerLockMode(2, 5);
        View view = new View(context);
        this.F = view;
        view.setTranslationZ(1.0f);
        this.F.setBackgroundColor(this.x);
        cc2.c(this.F, false);
    }
}
