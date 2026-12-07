package com.coui.appcompat.scrollview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.glo;
import com.oplus.aiunit.vision.jd2;
import com.oplus.aiunit.vision.le2;
import com.oplus.aiunit.vision.th2;
import com.oplus.aiunit.vision.w3l;
import com.support.scrollview.R$styleable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class COUIScrollView extends ScrollView {
    public int A;
    public float B;
    public int C;
    public final int[] D;
    public final int[] E;
    public int F;
    public boolean G;
    public boolean H;
    public COUISavedState I;
    public long L;
    public int M;
    public int Q;
    public boolean R;
    public boolean W;
    public boolean d0;
    public boolean e0;
    public float f0;
    public Paint g0;
    public boolean h0;
    public int i;
    public boolean i0;
    public long j;
    public int j0;
    public final Rect k;
    public float k0;
    public jd2 l;
    public float l0;
    public w3l m;
    public float m0;
    public int n;
    public boolean n0;
    public boolean o;
    public boolean o0;
    public View p;
    public boolean p0;
    public boolean q;
    public Boolean q0;
    public VelocityTracker r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public float z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new a();
        public int scrollPosition;

        public class a implements Parcelable.Creator<COUISavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public COUISavedState createFromParcel(Parcel parcel) {
                return new COUISavedState(parcel, COUISavedState.class.getClassLoader());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public COUISavedState[] newArray(int i) {
                return new COUISavedState[i];
            }
        }

        public COUISavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "ScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.scrollPosition + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.scrollPosition);
        }

        public COUISavedState(Parcel parcel) {
            super(parcel);
            this.scrollPosition = parcel.readInt();
        }

        @RequiresApi(api = 24)
        public COUISavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.scrollPosition = parcel.readInt();
        }
    }

    public COUIScrollView(Context context) {
        super(context);
        this.i = 0;
        this.k = new Rect();
        this.l = null;
        this.m = null;
        this.o = true;
        this.p = null;
        this.q = false;
        this.t = true;
        this.B = 1.0f;
        this.C = -1;
        this.D = new int[2];
        this.E = new int[2];
        this.G = false;
        this.H = false;
        this.d0 = true;
        this.e0 = true;
        this.g0 = new Paint();
        this.h0 = false;
        this.i0 = false;
        this.j0 = 2500;
        this.k0 = 20.0f;
        this.l0 = 1500.0f;
        this.n0 = true;
        this.o0 = true;
        this.p0 = true;
        this.q0 = null;
        k(context);
    }

    public static int b(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    private int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
        }
        return 0;
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.l == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.l.h();
    }

    public static boolean t(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && t((View) parent, view2);
    }

    public final void A(int i, int i2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            int iB = b(i, (getWidth() - getPaddingRight()) - getPaddingLeft(), childAt.getWidth());
            int iB2 = b(i2, (getHeight() - getPaddingBottom()) - getPaddingTop(), childAt.getHeight());
            if (iB == getScrollX() && iB2 == getScrollY()) {
                return;
            }
            scrollTo(iB, iB2);
        }
    }

    public final void B(int i, int i2) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.j > 250) {
            int iMax = Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
            int scrollY = getScrollY();
            int iMax2 = Math.max(0, Math.min(i2 + scrollY, iMax)) - scrollY;
            jd2 jd2Var = this.l;
            if (jd2Var != null) {
                jd2Var.startScroll(getScrollX(), scrollY, 0, iMax2);
            }
            postInvalidateOnAnimation();
        } else {
            jd2 jd2Var2 = this.l;
            if (jd2Var2 != null && !jd2Var2.f()) {
                this.m0 = this.l.h() != 0.0f ? this.f0 : 0.0f;
                this.l.abortAnimation();
                if (this.H) {
                    this.H = false;
                }
            }
            scrollBy(i, i2);
        }
        this.j = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean a() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (getHeight() < childAt.getHeight() + getPaddingTop() + getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.ScrollView
    public boolean arrowScroll(int i) {
        int bottom;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !u(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0 && (bottom = getChildAt(0).getBottom() - ((getScrollY() + getHeight()) - getPaddingBottom())) < maxScrollAmount) {
                maxScrollAmount = bottom;
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            d(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.k);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.k);
            d(computeScrollDeltaToGetChildRectOnScreen(this.k));
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || !r(viewFindFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    public final boolean c(@NonNull View view, @NonNull MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = true;
        int[] iArr = {0, 1};
        for (int i = 0; i < 2; i++) {
            motionEvent.setAction(iArr[i]);
            zDispatchTouchEvent &= view.dispatchTouchEvent(motionEvent);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void computeScroll() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        COUIScrollView cOUIScrollView;
        jd2 jd2Var = this.l;
        if (jd2Var == null || !jd2Var.computeScrollOffset()) {
            if (this.H) {
                this.H = false;
                return;
            }
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int iA = this.l.a();
        int iD = this.l.d();
        if (scrollX == iA && scrollY == iD) {
            cOUIScrollView = this;
        } else {
            int i = iD - scrollY;
            cOUIScrollView = this;
            cOUIScrollView.overScrollBy(iA - scrollX, i, scrollX, scrollY, 0, getScrollRange(), 0, this.y, false);
        }
        if (cOUIScrollView.awakenScrollBars()) {
            return;
        }
        cOUIScrollView.postInvalidateOnAnimation();
    }

    public final void d(int i) {
        if (i != 0) {
            if (this.t) {
                B(0, i);
            } else {
                scrollBy(0, i);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jd2 jd2Var;
        if (this.h0 || (this.i0 && s())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.j0 >= Math.abs(velocityAlongScrollableDirection)) {
                jd2 jd2Var2 = this.l;
                float f = 0.0f;
                if (jd2Var2 != null && jd2Var2.h() != 0.0f) {
                    f = this.f0;
                }
                this.m0 = f;
                jd2 jd2Var3 = this.l;
                if (jd2Var3 != null) {
                    jd2Var3.abortAnimation();
                }
                stopNestedScroll();
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (jd2Var = this.l) != null && jd2Var.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        this.q = false;
        x();
        if (this.G) {
            this.G = false;
        }
    }

    @Override // android.widget.ScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        this.k.setEmpty();
        if (a()) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return !keyEvent.isAltPressed() ? arrowScroll(33) : fullScroll(33);
                }
                if (keyCode == 20) {
                    return !keyEvent.isAltPressed() ? arrowScroll(130) : fullScroll(130);
                }
                if (keyCode == 62) {
                    pageScroll(keyEvent.isShiftPressed() ? 33 : 130);
                    return false;
                }
            }
            return false;
        }
        if (isFocused() && keyEvent.getKeyCode() != 4 && keyEvent.getKeyCode() != 111) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View f(boolean z, int i, int i2) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = focusables.get(i3);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i < bottom && top < i2) {
                boolean z3 = i < top && bottom < i2;
                if (view == null) {
                    view = view2;
                    z2 = z3;
                } else {
                    boolean z4 = (z && top < view.getTop()) || (!z && bottom > view.getBottom());
                    if (z2) {
                        if (z3 && z4) {
                            view = view2;
                        }
                    } else if (z3) {
                        view = view2;
                        z2 = true;
                    } else if (z4) {
                    }
                }
            }
        }
        return view;
    }

    @Override // android.widget.ScrollView
    public void fling(int i) {
        this.f0 = i;
        if (getChildCount() > 0) {
            int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            int height2 = getChildAt(0).getHeight();
            jd2 jd2Var = this.l;
            if (jd2Var != null) {
                jd2Var.fling(getScrollX(), getScrollY(), 0, i, 0, 0, 0, Math.max(0, height2 - height), 0, height / 2);
            }
            if (!this.H) {
                this.H = true;
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.ScrollView
    public boolean fullScroll(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.k;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            this.k.bottom = getChildAt(childCount - 1).getBottom() + getPaddingBottom();
            Rect rect2 = this.k;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.k;
        return y(i, rect3.top, rect3.bottom);
    }

    public final View g(MotionEvent motionEvent) {
        View view = null;
        if (!o(motionEvent)) {
            return null;
        }
        Rect rect = new Rect();
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                childAt.getHitRect(rect);
                boolean zContains = rect.contains(((int) motionEvent.getX()) + getScrollX(), ((int) motionEvent.getY()) + getScrollY());
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                if (zContains && c(childAt, motionEventObtain)) {
                    view = childAt;
                }
                motionEventObtain.recycle();
            }
        }
        Log.d("COUIScrollView", "findViewToDispatchClickEvent: target: " + view);
        return view;
    }

    public int getScrollableRange() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final void h(int i) {
        boolean z = (getScrollY() > 0 || i > 0) && (getScrollY() < getScrollRange() || i < 0);
        float f = i;
        if (dispatchNestedPreFling(0.0f, f)) {
            return;
        }
        dispatchNestedFling(0.0f, f, z);
        if (z) {
            fling(i);
        }
    }

    public final boolean i(float f, float f2) {
        return !(this.h0 || (this.i0 && s())) || f == 0.0f || ((double) Math.abs(f2 / f)) > Math.tan(((double) this.k0) * 0.017453292519943295d);
    }

    @Override // android.widget.ScrollView
    public boolean isFillViewport() {
        return this.s;
    }

    @Override // android.widget.ScrollView
    public boolean isSmoothScrollingEnabled() {
        return this.t;
    }

    public final boolean j(int i, int i2) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    public final void k(Context context) {
        if (this.l == null) {
            w3l w3lVar = new w3l(context);
            this.m = w3lVar;
            w3lVar.H(2.15f);
            this.m.E(true);
            this.l = this.m;
            setEnableFlingSpeedIncrease(true);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.u = viewConfiguration.getScaledTouchSlop();
        this.v = viewConfiguration.getScaledMinimumFlingVelocity();
        this.w = viewConfiguration.getScaledMaximumFlingVelocity();
        int i = displayMetrics.heightPixels;
        this.A = i;
        this.x = i;
        this.y = i;
        this.z = viewConfiguration.getScaledVerticalScrollFactor();
        this.i = displayMetrics.heightPixels;
    }

    public final void l() {
        VelocityTracker velocityTracker = this.r;
        if (velocityTracker == null) {
            this.r = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public final void m() {
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
    }

    public void n() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean o(MotionEvent motionEvent) {
        int y = (int) (motionEvent.getY() - this.Q);
        return System.currentTimeMillis() - this.L < 100 && ((int) Math.sqrt((double) (y * y))) < 10;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.G) {
            this.G = false;
        }
        if (this.H) {
            this.H = false;
        }
        w3l w3lVar = this.m;
        if (w3lVar != null) {
            w3lVar.u();
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 8) {
            int iRound = Math.round((motionEvent.isFromSource(2) ? motionEvent.getAxisValue(9) : motionEvent.isFromSource(4194304) ? motionEvent.getAxisValue(26) : 0.0f) * this.z);
            if (iRound != 0) {
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i = scrollY - iRound;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    @Override // android.widget.ScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.q) {
            return true;
        }
        if (super.onInterceptTouchEvent(motionEvent) && this.q) {
            return true;
        }
        int i = action & 255;
        boolean z = false;
        if (i == 0) {
            jd2 jd2Var = this.l;
            float fH = jd2Var != null ? jd2Var.h() : 0.0f;
            this.R = Math.abs(fH) > 0.0f && Math.abs(fH) < 250.0f && q(this.f0, this.m0);
            this.W = s();
            this.L = System.currentTimeMillis();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (j((int) motionEvent.getX(), y)) {
                this.M = x;
                this.n = y;
                this.Q = y;
                this.C = motionEvent.getPointerId(0);
                l();
                this.r.addMovement(motionEvent);
                jd2 jd2Var2 = this.l;
                if (jd2Var2 != null) {
                    jd2Var2.computeScrollOffset();
                }
                jd2 jd2Var3 = this.l;
                if (jd2Var3 != null && !jd2Var3.f()) {
                    z = true;
                }
                this.q = z;
                if (z && !this.G) {
                    this.G = true;
                }
                startNestedScroll(2);
            } else {
                this.q = false;
                x();
            }
        } else if (i == 1) {
            this.q = false;
            this.C = -1;
            x();
            jd2 jd2Var4 = this.l;
            if (jd2Var4 != null && jd2Var4.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            stopNestedScroll();
        } else if (i == 2) {
            int i2 = this.C;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                } else {
                    int x2 = (int) motionEvent.getX(iFindPointerIndex);
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x2 - this.M);
                    int iAbs2 = Math.abs(y2 - this.Q);
                    if (iAbs2 > this.u && (2 & getNestedScrollAxes()) == 0 && i(iAbs, iAbs2)) {
                        this.q = true;
                        this.n = y2;
                        m();
                        this.r.addMovement(motionEvent);
                        this.F = 0;
                        if (!this.G) {
                            this.G = true;
                        }
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i != 3) {
            if (i == 5) {
                this.M = (int) motionEvent.getX(0);
                this.Q = (int) motionEvent.getY(0);
            } else if (i == 6) {
                v(motionEvent);
            }
        }
        return this.q;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onLayout(z, i, i2, i3, i4);
        this.o = false;
        View view = this.p;
        if (view != null && t(view, this)) {
            scrollToDescendant(this.p);
        }
        this.p = null;
        if (!isLaidOut()) {
            COUISavedState cOUISavedState = this.I;
            if (cOUISavedState != null) {
                glo.c(this, cOUISavedState.scrollPosition);
                this.I = null;
            }
            int iMax = Math.max(0, (getChildCount() > 0 ? getChildAt(0).getMeasuredHeight() : 0) - (((i4 - i2) - getPaddingBottom()) - getPaddingTop()));
            if (getScrollY() > iMax) {
                glo.c(this, iMax);
            } else if (getScrollY() < 0) {
                glo.c(this, 0);
            }
        }
        A(getScrollX(), getScrollY());
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.s && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int paddingLeft = getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin;
            int measuredHeight = getMeasuredHeight() - (((getPaddingTop() + getPaddingBottom()) + layoutParams.topMargin) + layoutParams.bottomMargin);
            if (childAt.getMeasuredHeight() < measuredHeight) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, paddingLeft, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        h((int) f2);
        return true;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (getScrollY() == i2 && getScrollX() == i) {
            return;
        }
        if ((i2 < 0 || i2 > getScrollRange()) && this.H) {
            int scrollRange = i2 >= getScrollRange() ? getScrollRange() : 0;
            i2 = le2.a(scrollRange, i2 - scrollRange, this.i);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getScrollableRange())) {
            i2 = Math.min(Math.max(i2, 0), getScrollRange());
        }
        if (getScrollY() >= 0 && i2 < 0 && this.H) {
            w();
            w3l w3lVar = this.m;
            if (w3lVar != null) {
                w3lVar.notifyVerticalEdgeReached(i2, 0, this.y);
            }
        }
        if (getScrollY() <= getScrollRange() && i2 > getScrollRange() && this.H) {
            w();
            w3l w3lVar2 = this.m;
            if (w3lVar2 != null) {
                w3lVar2.notifyVerticalEdgeReached(i2, getScrollRange(), this.y);
            }
        }
        scrollTo(i, i2);
        n();
        awakenScrollBars();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || r(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        COUISavedState cOUISavedState = (COUISavedState) parcelable;
        super.onRestoreInstanceState(cOUISavedState.getSuperState());
        this.I = cOUISavedState;
        requestLayout();
    }

    @Override // android.widget.ScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.scrollPosition = getScrollY();
        return cOUISavedState;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i = getContext().getResources().getDisplayMetrics().heightPixels;
        jd2 jd2Var = this.l;
        if (jd2Var != null) {
            jd2Var.abortAnimation();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !u(viewFindFocus, 0, i4)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.k);
        offsetDescendantRectToMyCoords(viewFindFocus, this.k);
        d(computeScrollDeltaToGetChildRectOnScreen(this.k));
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x019c  */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i;
        int iB;
        int scrollY;
        m();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.F = 0;
        }
        motionEventObtain.offsetLocation(0.0f, this.F);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                boolean zS = s();
                boolean z2 = this.d0 && this.R;
                if (this.e0 && this.W && zS) {
                    z = true;
                }
                if (z2 || z) {
                    g(motionEvent);
                }
                if (this.q) {
                    m();
                    VelocityTracker velocityTracker = this.r;
                    velocityTracker.computeCurrentVelocity(1000, this.w);
                    int yVelocity = (int) velocityTracker.getYVelocity(this.C);
                    if (Math.abs(yVelocity) <= this.v) {
                        jd2 jd2Var = this.l;
                        if (jd2Var != null && jd2Var.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            postInvalidateOnAnimation();
                        }
                    } else if (getScrollY() < 0) {
                        if (yVelocity > -1500) {
                            jd2 jd2Var2 = this.l;
                            if (jd2Var2 != null) {
                                jd2Var2.j(-yVelocity);
                            }
                            jd2 jd2Var3 = this.l;
                            if (jd2Var3 != null && jd2Var3.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                                postInvalidateOnAnimation();
                            }
                        } else {
                            h(-yVelocity);
                        }
                    } else if (getScrollY() <= getScrollRange() || yVelocity >= 1500) {
                        h(-yVelocity);
                    } else {
                        jd2 jd2Var4 = this.l;
                        if (jd2Var4 != null) {
                            jd2Var4.j(-yVelocity);
                        }
                        jd2 jd2Var5 = this.l;
                        if (jd2Var5 != null && jd2Var5.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            postInvalidateOnAnimation();
                        }
                    }
                    if (getScrollY() < 0 || getScrollY() > getScrollRange()) {
                        w();
                    }
                    this.C = -1;
                    e();
                } else {
                    jd2 jd2Var6 = this.l;
                    if (jd2Var6 != null && jd2Var6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
            } else if (actionMasked == 2) {
                jd2 jd2Var7 = this.l;
                if ((jd2Var7 instanceof w3l) && this.o0) {
                    ((w3l) jd2Var7).J();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.C);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIScrollView", "Invalid pointerId=" + this.C + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i2 = this.n - y;
                    if (dispatchNestedPreScroll(0, i2, this.E, this.D)) {
                        i2 -= this.E[1];
                        motionEventObtain.offsetLocation(0.0f, this.D[1]);
                        this.F += this.D[1];
                    }
                    if (!this.q && Math.abs(i2) > this.u) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.q = true;
                        i2 = i2 > 0 ? i2 - this.u : i2 + this.u;
                    }
                    int i3 = i2;
                    if (this.q) {
                        this.n = y - this.D[1];
                        int scrollY2 = getScrollY();
                        int scrollRange = getScrollRange();
                        getOverScrollMode();
                        if (getScrollY() < 0) {
                            iB = le2.b(i3, getScrollY(), this.x);
                        } else if (getScrollY() > getScrollRange()) {
                            iB = le2.b(i3, getScrollY() - getScrollRange(), this.x);
                        } else {
                            i = i3;
                            if (overScrollBy(0, i, 0, getScrollY(), 0, scrollRange, 0, this.x, true) && !hasNestedScrollingParent()) {
                                this.r.clear();
                            }
                            scrollY = getScrollY() - scrollY2;
                            if (dispatchNestedScroll(0, scrollY, 0, i3 - scrollY, this.D)) {
                                int i4 = this.n;
                                int i5 = this.D[1];
                                this.n = i4 - i5;
                                motionEventObtain.offsetLocation(0.0f, i5);
                                this.F += this.D[1];
                            }
                        }
                        i = iB;
                        if (overScrollBy(0, i, 0, getScrollY(), 0, scrollRange, 0, this.x, true)) {
                            this.r.clear();
                        }
                        scrollY = getScrollY() - scrollY2;
                        if (dispatchNestedScroll(0, scrollY, 0, i3 - scrollY, this.D)) {
                        }
                    }
                }
            } else if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.M = (int) motionEvent.getX(actionIndex);
                    int y2 = (int) motionEvent.getY(actionIndex);
                    this.n = y2;
                    this.Q = y2;
                    this.C = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    v(motionEvent);
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.C);
                    if (iFindPointerIndex2 == -1) {
                        Log.e("COUIScrollView", "Invalid pointerId=" + this.C + " in onTouchEvent ACTION_POINTER_UP");
                    } else {
                        this.n = (int) motionEvent.getY(iFindPointerIndex2);
                    }
                }
            } else if (this.q && getChildCount() > 0) {
                jd2 jd2Var8 = this.l;
                if (jd2Var8 != null && jd2Var8.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.C = -1;
                e();
            }
        } else {
            if (getChildCount() == 0) {
                motionEventObtain.recycle();
                return false;
            }
            jd2 jd2Var9 = this.l;
            if (jd2Var9 != null && !jd2Var9.f() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            jd2 jd2Var10 = this.l;
            if (jd2Var10 != null && !jd2Var10.f()) {
                this.m0 = this.l.h() != 0.0f ? this.f0 : 0.0f;
                this.l.abortAnimation();
                if (this.H) {
                    this.H = false;
                }
            }
            this.M = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            this.n = y3;
            this.Q = y3;
            this.C = motionEvent.getPointerId(0);
            startNestedScroll(2);
        }
        VelocityTracker velocityTracker2 = this.r;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        w3l w3lVar = this.m;
        if (w3lVar == null || i == 0) {
            return;
        }
        w3lVar.abortAnimation();
        this.m.u();
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        onOverScrolled(i3 + i, i4 + i2, false, false);
        return false;
    }

    public final Boolean p() {
        if (this.q0 == null) {
            this.q0 = Boolean.valueOf(th2.e());
        }
        return this.q0;
    }

    @Override // android.widget.ScrollView
    public boolean pageScroll(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.k.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                if (this.k.top + height > childAt.getBottom()) {
                    this.k.top = childAt.getBottom() - height;
                }
            }
        } else {
            this.k.top = getScrollY() - height;
            Rect rect = this.k;
            if (rect.top < 0) {
                rect.top = 0;
            }
        }
        Rect rect2 = this.k;
        int i2 = rect2.top;
        int i3 = height + i2;
        rect2.bottom = i3;
        return y(i, i2, i3);
    }

    public final boolean q(float f, float f2) {
        return !this.n0 || Math.abs(f) > this.l0 || Math.abs(f2) > this.l0;
    }

    public final boolean r(View view) {
        return !u(view, 0, getHeight());
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null && view2.getRevealOnFocusHint()) {
            if (this.o) {
                this.p = view2;
            } else {
                scrollToDescendant(view2);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return z(rect, z);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            x();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.widget.ScrollView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.o = true;
        super.requestLayout();
    }

    public final boolean s() {
        return getScrollY() < 0 || getScrollY() > getScrollRange();
    }

    @Override // android.widget.ScrollView, android.view.View
    public void scrollTo(int i, int i2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (getChildCount() > 0) {
            if (getScrollX() == i && getScrollY() == i2) {
                return;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (p().booleanValue()) {
                glo.b(this, i);
                glo.c(this, i2);
                onScrollChanged(i, i2, scrollX, scrollY);
            } else {
                super.scrollTo(i, i2);
            }
            if (awakenScrollBars()) {
                return;
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.ScrollView
    public void scrollToDescendant(View view) {
        if (this.o) {
            this.p = view;
            return;
        }
        view.getDrawingRect(this.k);
        offsetDescendantRectToMyCoords(view, this.k);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(this.k);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
    }

    public void setAvoidAccidentalTouch(boolean z) {
        this.n0 = z;
    }

    public void setCustomOverScrollDistFactor(float f) {
        int i = (int) (this.A * f);
        this.x = i;
        this.y = i;
    }

    public void setDispatchEventWhileOverScrolling(boolean z) {
        this.i0 = z;
    }

    public void setDispatchEventWhileScrolling(boolean z) {
        this.h0 = z;
    }

    public void setDispatchEventWhileScrollingThreshold(int i) {
        this.j0 = i;
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        w3l w3lVar = this.m;
        if (w3lVar != null) {
            w3lVar.D(z);
        }
    }

    public void setEnableVibrator(boolean z) {
        this.p0 = z;
    }

    public void setEventFilterTangent(float f) {
        this.k0 = f;
    }

    public void setFastFlingThreshold(float f) {
        this.l0 = Math.max(f, 0.0f);
    }

    @Override // android.widget.ScrollView
    public void setFillViewport(boolean z) {
        if (z != this.s) {
            this.s = z;
            requestLayout();
        }
    }

    public void setIsUseOptimizedScroll(boolean z) {
        this.o0 = z;
    }

    public void setItemClickableWhileOverScrolling(boolean z) {
        this.e0 = z;
    }

    public void setItemClickableWhileSlowScrolling(boolean z) {
        this.d0 = z;
    }

    @Override // android.widget.ScrollView
    public void setSmoothScrollingEnabled(boolean z) {
        this.t = z;
    }

    public void setSpringOverScrollerDebug(boolean z) {
        w3l w3lVar = this.m;
        if (w3lVar != null) {
            w3lVar.C(z);
        }
    }

    public final boolean u(View view, int i, int i2) {
        view.getDrawingRect(this.k);
        offsetDescendantRectToMyCoords(view, this.k);
        return this.k.bottom + i >= getScrollY() && this.k.top - i <= getScrollY() + i2;
    }

    public final void v(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.C) {
            int i = action == 0 ? 1 : 0;
            this.M = (int) motionEvent.getX(i);
            int y = (int) motionEvent.getY(i);
            this.n = y;
            this.Q = y;
            this.C = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.r;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final void w() {
        if (this.p0) {
            performHapticFeedback(307);
        }
    }

    public final void x() {
        VelocityTracker velocityTracker = this.r;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.r = null;
        }
    }

    public final boolean y(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View viewF = f(z2, i2, i3);
        if (viewF == null) {
            viewF = this;
        }
        if (i2 < scrollY || i3 > i4) {
            d(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (viewF != findFocus()) {
            viewF.requestFocus(i);
        }
        return z;
    }

    public final boolean z(Rect rect, boolean z) {
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        boolean z2 = iComputeScrollDeltaToGetChildRectOnScreen != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
                return z2;
            }
            B(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
        return z2;
    }

    public COUIScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIScrollView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = 0;
        this.k = new Rect();
        this.l = null;
        this.m = null;
        this.o = true;
        this.p = null;
        this.q = false;
        this.t = true;
        this.B = 1.0f;
        this.C = -1;
        this.D = new int[2];
        this.E = new int[2];
        this.G = false;
        this.H = false;
        this.d0 = true;
        this.e0 = true;
        this.g0 = new Paint();
        this.h0 = false;
        this.i0 = false;
        this.j0 = 2500;
        this.k0 = 20.0f;
        this.l0 = 1500.0f;
        this.n0 = true;
        this.o0 = true;
        this.p0 = true;
        this.q0 = null;
        k(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIScrollView, i, 0);
        this.p0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
