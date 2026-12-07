package com.coui.appcompat.scrollview;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import com.oplus.aiunit.vision.glo;
import com.oplus.aiunit.vision.jd2;
import com.oplus.aiunit.vision.le2;
import com.oplus.aiunit.vision.th2;
import com.oplus.aiunit.vision.w3l;
import com.support.scrollview.R$styleable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class COUINestedScrollView extends NestedScrollView {
    public ArrayList<a> A;
    public boolean B;
    public final Rect C;
    public jd2 D;
    public w3l E;
    public int F;
    public boolean G;
    public boolean H;
    public View I;
    public boolean L;
    public VelocityTracker M;
    public boolean Q;
    public int R;
    public int W;
    public int d0;
    public int e0;
    public final int[] f0;
    public final int[] g0;
    public int h0;
    public int i;
    public int i0;
    public long j;
    public int j0;
    public int k;
    public int k0;
    public int l;
    public COUISavedState l0;
    public boolean m;
    public float m0;
    public boolean n;
    public boolean n0;
    public boolean o;
    public Boolean o0;
    public boolean p;
    public float q;
    public Paint r;
    public boolean s;
    public boolean t;
    public int u;
    public float v;
    public float w;
    public float x;
    public boolean y;
    public boolean z;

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

        @NonNull
        public String toString() {
            return "NestedScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.scrollPosition + "}";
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

        public COUISavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.scrollPosition = parcel.readInt();
        }
    }

    public interface a {
        void a(int i, int i2, int i3, int i4);
    }

    public interface b {
    }

    public COUINestedScrollView(@NonNull Context context) {
        this(context, null);
    }

    private static int clamp(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.D == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.D.h();
    }

    private float getVerticalScrollFactorCompat() {
        if (this.m0 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.m0 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.m0;
    }

    public static boolean isViewDescendantOf(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && isViewDescendantOf((View) parent, view2);
    }

    private void k() {
        if (this.B) {
            performHapticFeedback(307);
        }
    }

    public final boolean a(@NonNull View view, @NonNull MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = true;
        int[] iArr = {0, 1};
        for (int i = 0; i < 2; i++) {
            motionEvent.setAction(iArr[i]);
            zDispatchTouchEvent &= view.dispatchTouchEvent(motionEvent);
        }
        return zDispatchTouchEvent;
    }

    public final void abortAnimatedScroll() {
        jd2 jd2Var = this.D;
        if (jd2Var != null) {
            jd2Var.abortAnimation();
        }
        stopNestedScroll(1);
    }

    @Override // androidx.core.widget.NestedScrollView
    public boolean arrowScroll(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !isWithinDeltaOfScreen(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            doScrollY(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.C);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.C);
            doScrollY(computeScrollDeltaToGetChildRectOnScreen(this.C));
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || !isOffScreen(viewFindFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    public final void b() {
        this.L = false;
        recycleVelocityTracker();
        stopNestedScroll(0);
    }

    public final View c(MotionEvent motionEvent) {
        View view = null;
        if (!g(motionEvent)) {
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
                if (zContains && a(childAt, motionEventObtain)) {
                    view = childAt;
                }
                motionEventObtain.recycle();
            }
        }
        Log.d("COUINestedScrollView", "findViewToDispatchClickEvent: target: " + view);
        return view;
    }

    public final boolean canScroll() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void computeScroll() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        jd2 jd2Var = this.D;
        if (jd2Var == null || !jd2Var.computeScrollOffset()) {
            if (this.n0) {
                this.n0 = false;
                return;
            }
            return;
        }
        int iD = this.D.d();
        if (!canScroll() && getOverScrollMode() != 0 && (iD < 0 || iD > getScrollRange())) {
            abortAnimatedScroll();
            this.D.abortAnimation();
            return;
        }
        int i = iD - this.i0;
        this.i0 = iD;
        int[] iArr = this.g0;
        iArr[1] = 0;
        dispatchNestedPreScroll(0, i, iArr, null, 1);
        int i2 = i - this.g0[1];
        int scrollRange = getScrollRange();
        if (i2 != 0) {
            int scrollY = getScrollY();
            overScrollByCompat(0, i2, getScrollX(), scrollY, 0, scrollRange, 0, this.k0, false);
            int scrollY2 = getScrollY() - scrollY;
            int[] iArr2 = this.g0;
            iArr2[1] = 0;
            dispatchNestedScroll(0, scrollY2, 0, i2 - scrollY2, this.f0, 1, iArr2);
            int i3 = this.g0[1];
        }
        if (this.D.f()) {
            stopNestedScroll(1);
        } else {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public final boolean d(float f, float f2) {
        return !(this.s || (this.t && j())) || f == 0.0f || ((double) Math.abs(f2 / f)) > Math.tan(((double) this.v) * 0.017453292519943295d);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jd2 jd2Var;
        if (this.s || (this.t && j())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            Log.d("COUINestedScrollView", "dispatchTouchEvent: current velocity " + velocityAlongScrollableDirection + " threshold " + this.u);
            if (motionEvent.getActionMasked() == 0 && this.u >= Math.abs(velocityAlongScrollableDirection)) {
                jd2 jd2Var2 = this.D;
                float f = 0.0f;
                if (jd2Var2 != null && jd2Var2.h() != 0.0f) {
                    f = this.q;
                }
                this.x = f;
                jd2 jd2Var3 = this.D;
                if (jd2Var3 != null) {
                    jd2Var3.abortAnimation();
                }
                stopNestedScroll();
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (jd2Var = this.D) != null && jd2Var.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void doScrollY(int i) {
        if (i != 0) {
            if (this.Q) {
                smoothScrollBy(0, i);
            } else {
                scrollBy(0, i);
            }
        }
    }

    public final void e(Context context) {
        if (this.D == null) {
            w3l w3lVar = new w3l(context);
            this.E = w3lVar;
            w3lVar.H(2.15f);
            this.E.E(true);
            this.D = this.E;
            setEnableFlingSpeedIncrease(true);
        }
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.R = viewConfiguration.getScaledTouchSlop();
        this.W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.d0 = viewConfiguration.getScaledMaximumFlingVelocity();
        int i = displayMetrics.heightPixels;
        this.j0 = i;
        this.k0 = i;
        this.i = i;
    }

    @Override // androidx.core.widget.NestedScrollView
    public boolean executeKeyEvent(@NonNull KeyEvent keyEvent) {
        this.C.setEmpty();
        if (canScroll()) {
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
        if (isFocused() && keyEvent.getKeyCode() != 4) {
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

    public void f() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View findFocusableViewInBounds(boolean z, int i, int i2) {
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

    @Override // androidx.core.widget.NestedScrollView
    public void fling(int i) {
        this.q = i;
        if (getChildCount() > 0) {
            jd2 jd2Var = this.D;
            if (jd2Var != null) {
                jd2Var.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            }
            runAnimatedScroll(true);
            if (this.n0) {
                return;
            }
            this.n0 = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public boolean fullScroll(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.C;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.C.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.C;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.C;
        return scrollAndFocus(i, rect3.top, rect3.bottom);
    }

    public final boolean g(MotionEvent motionEvent) {
        int y = (int) (motionEvent.getY() - this.l);
        return System.currentTimeMillis() - this.j < 100 && ((int) Math.sqrt((double) (y * y))) < 10;
    }

    public int getCOUIScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public int getScrollableRange() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final Boolean h() {
        if (this.o0 == null) {
            this.o0 = Boolean.valueOf(th2.e());
        }
        return this.o0;
    }

    public final boolean i(float f, float f2) {
        return !this.y || Math.abs(f) > this.w || Math.abs(f2) > this.w;
    }

    public final boolean inChild(int i, int i2) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    public final void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.M;
        if (velocityTracker == null) {
            this.M = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public final void initVelocityTrackerIfNotExists() {
        if (this.M == null) {
            this.M = VelocityTracker.obtain();
        }
    }

    public final boolean isOffScreen(View view) {
        return !isWithinDeltaOfScreen(view, 0, getHeight());
    }

    @Override // androidx.core.widget.NestedScrollView
    public boolean isSmoothScrollingEnabled() {
        return this.Q;
    }

    public final boolean isWithinDeltaOfScreen(View view, int i, int i2) {
        view.getDrawingRect(this.C);
        offsetDescendantRectToMyCoords(view, this.C);
        return this.C.bottom + i >= getScrollY() && this.C.top - i <= getScrollY() + i2;
    }

    public final boolean j() {
        return getScrollY() < 0 || getScrollY() > getScrollRange();
    }

    public final void l(int i, int i2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            int iClamp = clamp(i, (getWidth() - getPaddingRight()) - getPaddingLeft(), childAt.getWidth());
            int iClamp2 = clamp(i2, (getHeight() - getPaddingBottom()) - getPaddingTop(), childAt.getHeight());
            if (iClamp == getScrollX() && iClamp2 == getScrollY()) {
                return;
            }
            scrollTo(iClamp, iClamp2);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w3l w3lVar = this.E;
        if (w3lVar != null) {
            w3lVar.u();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.L) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i = scrollY - verticalScrollFactorCompat;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != scrollY) {
                    scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.L) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            jd2 jd2Var = this.D;
            float fH = jd2Var != null ? jd2Var.h() : 0.0f;
            boolean zI = i(this.q, this.x);
            this.m = Math.abs(fH) > 0.0f && Math.abs(fH) < 250.0f && zI;
            this.n = j();
            this.j = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            sb.append("onInterceptTouchEvent: ACTION_DOWN, isFastFlingY = ");
            sb.append(zI);
            sb.append(", isSlowScrolling = ");
            sb.append(this.m);
            sb.append(", \nMath.abs(scrollVelocityY) > 0 = ");
            sb.append(Math.abs(fH) > 0.0f);
            sb.append(", \nscrollVelocityY = ");
            sb.append(fH);
            sb.append(", \nMath.abs(scrollVelocityY) < SLOW_SCROLL_THRESHOLD = ");
            sb.append(Math.abs(fH) < 250.0f);
            sb.append(", \nisOverScrolling = ");
            sb.append(this.n);
            sb.append(", scrollVelocityY = ");
            sb.append(Math.abs(fH));
            sb.append(", mFlingVelocityY = ");
            sb.append(this.q);
            Log.d("COUINestedScrollView", sb.toString());
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (inChild((int) motionEvent.getX(), y)) {
                this.k = x;
                this.F = y;
                this.l = y;
                this.e0 = motionEvent.getPointerId(0);
                initOrResetVelocityTracker();
                this.M.addMovement(motionEvent);
                jd2 jd2Var2 = this.D;
                if (jd2Var2 != null) {
                    jd2Var2.computeScrollOffset();
                }
                jd2 jd2Var3 = this.D;
                this.L = (jd2Var3 == null || jd2Var3.f()) ? false : true;
                startNestedScroll(2, 0);
            } else {
                this.L = false;
                recycleVelocityTracker();
            }
        } else if (i == 1) {
            this.L = false;
            this.e0 = -1;
            recycleVelocityTracker();
            jd2 jd2Var4 = this.D;
            if (jd2Var4 != null && jd2Var4.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            stopNestedScroll(0);
        } else if (i == 2) {
            int i2 = this.e0;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                } else {
                    int x2 = (int) motionEvent.getX(iFindPointerIndex);
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x2 - this.k);
                    int iAbs2 = Math.abs(y2 - this.l);
                    if (iAbs2 > this.R && (2 & getNestedScrollAxes()) == 0 && d(iAbs, iAbs2)) {
                        this.L = true;
                        this.F = y2;
                        initVelocityTrackerIfNotExists();
                        this.M.addMovement(motionEvent);
                        this.h0 = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i != 3) {
            if (i == 5) {
                this.k = (int) motionEvent.getX(0);
                this.l = (int) motionEvent.getY(0);
            } else if (i == 6) {
                onSecondaryPointerUp(motionEvent);
            }
        }
        return this.L;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int scrollY = getScrollY();
        super.onLayout(z, i, i2, i3, i4);
        this.G = false;
        View view = this.I;
        if (view != null && isViewDescendantOf(view, this)) {
            scrollToChild(this.I);
        }
        this.I = null;
        if (!this.H) {
            if (this.l0 != null) {
                scrollTo(getScrollX(), this.l0.scrollPosition);
                this.l0 = null;
            }
            glo.c(this, scrollY);
        }
        glo.c(this, scrollY);
        l(getScrollX(), getScrollY());
        this.H = true;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
        onNestedScrollInternal(i4, i5, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onNestedScrollInternal(int i, int i2, @Nullable int[] iArr) {
        int scrollRange;
        int scrollY = getScrollY();
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getHeight())) {
            scrollRange = getScrollY() + i < 0 ? -getScrollY() : getScrollY() + i > getScrollRange() ? getScrollRange() - getScrollY() : i;
        }
        scrollBy(0, scrollRange);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        dispatchNestedScroll(0, scrollY2, 0, scrollRange - scrollY2, null, i2, iArr);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (getScrollY() == i2 && getScrollX() == i) {
            return;
        }
        if ((i2 < 0 || i2 > getScrollRange()) && this.n0) {
            int scrollRange = i2 >= getScrollRange() ? getScrollRange() : 0;
            i2 = le2.a(scrollRange, i2 - scrollRange, this.i);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getScrollableRange())) {
            i2 = Math.min(Math.max(i2, 0), getScrollRange());
        }
        if (getScrollY() >= 0 && i2 < 0 && this.n0) {
            k();
            w3l w3lVar = this.E;
            if (w3lVar != null) {
                w3lVar.notifyVerticalEdgeReached(i2, 0, this.k0);
            }
        }
        if (getScrollY() <= getScrollRange() && i2 > getScrollRange() && this.n0) {
            k();
            w3l w3lVar2 = this.E;
            if (w3lVar2 != null) {
                w3lVar2.notifyVerticalEdgeReached(i2, getScrollRange(), this.k0);
            }
        }
        this.i0 = i2;
        scrollTo(i, i2);
        f();
        awakenScrollBars();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || isOffScreen(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof COUISavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        COUISavedState cOUISavedState = (COUISavedState) parcelable;
        super.onRestoreInstanceState(cOUISavedState.getSuperState());
        this.l0 = cOUISavedState;
        requestLayout();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.scrollPosition = getScrollY();
        return cOUISavedState;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        for (int i5 = 0; i5 < this.A.size(); i5++) {
            this.A.get(i5).a(i, i2, i3, i4);
        }
    }

    public final void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.e0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.k = (int) motionEvent.getX(i);
            int y = (int) motionEvent.getY(i);
            this.F = y;
            this.l = y;
            this.e0 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.M;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onSizeChanged(i, i2, i3, i4);
        this.i = getContext().getResources().getDisplayMetrics().heightPixels;
        if (getScrollY() > getScrollRange()) {
            glo.c(this, getScrollRange());
            scrollTo(getScrollX(), getScrollY());
        }
        jd2 jd2Var = this.D;
        if (jd2Var != null) {
            jd2Var.abortAnimation();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !isWithinDeltaOfScreen(viewFindFocus, 0, i4)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.C);
        offsetDescendantRectToMyCoords(viewFindFocus, this.C);
        doScrollY(computeScrollDeltaToGetChildRectOnScreen(this.C));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        jd2 jd2Var;
        initVelocityTrackerIfNotExists();
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.h0 = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.h0);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                boolean zJ = j();
                boolean z2 = this.o && this.m;
                if (this.p && this.n && zJ) {
                    z = true;
                }
                if (z2 || z) {
                    c(motionEvent);
                }
                if (this.L) {
                    initVelocityTrackerIfNotExists();
                    VelocityTracker velocityTracker = this.M;
                    velocityTracker.computeCurrentVelocity(1000, this.d0);
                    int yVelocity = (int) velocityTracker.getYVelocity(this.e0);
                    if (Math.abs(yVelocity) <= this.W) {
                        jd2 jd2Var2 = this.D;
                        if (jd2Var2 != null && jd2Var2.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            ViewCompat.postInvalidateOnAnimation(this);
                        }
                    } else if (getScrollY() < 0) {
                        if (yVelocity > -1500) {
                            jd2 jd2Var3 = this.D;
                            if (jd2Var3 != null) {
                                jd2Var3.j(-yVelocity);
                            }
                            jd2 jd2Var4 = this.D;
                            if (jd2Var4 != null && jd2Var4.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                                ViewCompat.postInvalidateOnAnimation(this);
                            }
                        } else {
                            int i = -yVelocity;
                            float f = i;
                            if (!dispatchNestedPreFling(0.0f, f)) {
                                dispatchNestedFling(0.0f, f, true);
                                fling(i);
                            }
                        }
                    } else if (getScrollY() <= getScrollRange()) {
                        int i2 = -yVelocity;
                        float f2 = i2;
                        if (!dispatchNestedPreFling(0.0f, f2)) {
                            dispatchNestedFling(0.0f, f2, true);
                            fling(i2);
                        }
                    } else if (yVelocity < 1500) {
                        jd2 jd2Var5 = this.D;
                        if (jd2Var5 != null) {
                            jd2Var5.j(-yVelocity);
                        }
                        jd2 jd2Var6 = this.D;
                        if (jd2Var6 != null && jd2Var6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            ViewCompat.postInvalidateOnAnimation(this);
                        }
                    } else {
                        int i3 = -yVelocity;
                        float f3 = i3;
                        if (!dispatchNestedPreFling(0.0f, f3)) {
                            dispatchNestedFling(0.0f, f3, true);
                            fling(i3);
                        }
                    }
                    if (getScrollY() < 0 || getScrollY() > getScrollRange()) {
                        k();
                    }
                    this.e0 = -1;
                    b();
                }
            } else if (actionMasked == 2) {
                jd2 jd2Var7 = this.D;
                if ((jd2Var7 instanceof w3l) && this.z) {
                    ((w3l) jd2Var7).J();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.e0);
                if (iFindPointerIndex == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + this.e0 + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i4 = this.F - y;
                    if (!this.L && Math.abs(i4) > this.R) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.L = true;
                        i4 = i4 > 0 ? i4 - this.R : i4 + this.R;
                    }
                    int iB = i4;
                    if (this.L) {
                        if (dispatchNestedPreScroll(0, iB, this.g0, this.f0, 0)) {
                            iB -= this.g0[1];
                            this.h0 += this.f0[1];
                        }
                        this.F = y - this.f0[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        if (getScrollY() < 0) {
                            iB = le2.b(iB, getScrollY(), this.j0);
                        } else if (getScrollY() > getScrollRange()) {
                            iB = le2.b(iB, getScrollY() - getScrollRange(), this.j0);
                        }
                        if (overScrollByCompat(0, iB, 0, getScrollY(), 0, scrollRange, 0, this.k0, true) && !hasNestedScrollingParent(0)) {
                            this.M.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.g0;
                        iArr[1] = 0;
                        dispatchNestedScroll(0, scrollY2, 0, iB - scrollY2, this.f0, 0, iArr);
                        int i5 = this.F;
                        int i6 = this.f0[1];
                        this.F = i5 - i6;
                        this.h0 += i6;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.L && getChildCount() > 0 && (jd2Var = this.D) != null && jd2Var.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
                this.e0 = -1;
                b();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.k = (int) motionEvent.getX(actionIndex);
                int y2 = (int) motionEvent.getY(actionIndex);
                this.F = y2;
                this.l = y2;
                this.e0 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                onSecondaryPointerUp(motionEvent);
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.e0);
                if (iFindPointerIndex2 == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + this.e0 + " in onTouchEvent ACTION_POINTER_UP");
                } else {
                    this.F = (int) motionEvent.getY(iFindPointerIndex2);
                }
            }
        } else {
            if (getChildCount() == 0) {
                motionEventObtain.recycle();
                return false;
            }
            jd2 jd2Var8 = this.D;
            boolean z3 = (jd2Var8 == null || jd2Var8.f()) ? false : true;
            this.L = z3;
            if (z3 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            jd2 jd2Var9 = this.D;
            if (jd2Var9 != null && !jd2Var9.f()) {
                this.x = this.D.h() != 0.0f ? this.q : 0.0f;
                this.D.abortAnimation();
                if (this.n0) {
                    this.n0 = false;
                }
            }
            this.k = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            this.F = y3;
            this.l = y3;
            this.e0 = motionEvent.getPointerId(0);
            startNestedScroll(2, 0);
        }
        VelocityTracker velocityTracker2 = this.M;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        w3l w3lVar;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (w3lVar = this.E) == null) {
            return;
        }
        w3lVar.abortAnimation();
        this.E.u();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean overScrollByCompat(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z2;
        boolean z3;
        int i9;
        int overScrollMode = getOverScrollMode();
        boolean z4 = computeHorizontalScrollRange() > (computeHorizontalScrollExtent() - getPaddingLeft()) - getPaddingRight();
        boolean z5 = computeVerticalScrollRange() > (computeVerticalScrollExtent() - getPaddingTop()) - getPaddingBottom();
        boolean z6 = overScrollMode == 0 || (overScrollMode == 1 && z4);
        boolean z7 = overScrollMode == 0 || (overScrollMode == 1 && z5);
        int i10 = i3 + i;
        int i11 = !z6 ? 0 : i7;
        int i12 = i4 + i2;
        int i13 = !z7 ? 0 : i8;
        int i14 = -i11;
        int i15 = i11 + i5;
        int i16 = -i13;
        int i17 = i13 + i6;
        if (z6) {
            z2 = false;
        } else if (i10 > i15) {
            z2 = true;
            i10 = i15;
        } else if (i10 < i14) {
            z2 = true;
            i10 = i14;
        }
        if (z7) {
            z3 = false;
        } else if (i12 > i17) {
            z3 = true;
            i12 = i17;
        } else if (i12 < i16) {
            z3 = true;
            i12 = i16;
        }
        if (this.D == null || !z3 || hasNestedScrollingParent(1)) {
            i9 = i10;
        } else {
            int i18 = i10;
            this.D.springBack(i18, i12, 0, 0, 0, getScrollRange());
            i9 = i18;
        }
        onOverScrolled(i9, i12, z2, z3);
        return z2 || z3;
    }

    @Override // androidx.core.widget.NestedScrollView
    public boolean pageScroll(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.C.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.C;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.C.top = getScrollY() - height;
            Rect rect2 = this.C;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.C;
        int i2 = rect3.top;
        int i3 = height + i2;
        rect3.bottom = i3;
        return scrollAndFocus(i, i2, i3);
    }

    public final void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.M;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.M = null;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.G) {
            this.I = view2;
        } else {
            scrollToChild(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            recycleVelocityTracker();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.G = true;
        super.requestLayout();
    }

    public final void runAnimatedScroll(boolean z) {
        if (z) {
            startNestedScroll(2, 1);
        } else {
            stopNestedScroll(1);
        }
        this.i0 = getScrollY();
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public final boolean scrollAndFocus(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View viewFindFocusableViewInBounds = findFocusableViewInBounds(z2, i2, i3);
        if (viewFindFocusableViewInBounds == null) {
            viewFindFocusableViewInBounds = this;
        }
        if (i2 < scrollY || i3 > i4) {
            doScrollY(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (viewFindFocusableViewInBounds != findFocus()) {
            viewFindFocusableViewInBounds.requestFocus(i);
        }
        return z;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void scrollTo(int i, int i2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (getChildCount() > 0) {
            if (getScrollX() == i && getScrollY() == i2) {
                return;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (h().booleanValue()) {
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

    public final void scrollToChild(View view) {
        view.getDrawingRect(this.C);
        offsetDescendantRectToMyCoords(view, this.C);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(this.C);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
    }

    public void setAvoidAccidentalTouch(boolean z) {
        this.y = z;
    }

    public void setDispatchEventWhileOverScrolling(boolean z) {
        this.t = z;
    }

    public void setDispatchEventWhileScrolling(boolean z) {
        this.s = z;
    }

    public void setDispatchEventWhileScrollingThreshold(int i) {
        this.u = i;
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        w3l w3lVar = this.E;
        if (w3lVar != null) {
            w3lVar.D(z);
        }
    }

    public void setEnableVibrator(boolean z) {
        this.B = z;
    }

    public void setEventFilterTangent(float f) {
        this.v = f;
    }

    public void setFastFlingThreshold(float f) {
        this.w = Math.max(f, 0.0f);
    }

    public void setIsUseOptimizedScroll(boolean z) {
        this.z = z;
    }

    public void setItemClickableWhileOverScrolling(boolean z) {
        this.p = z;
    }

    public void setItemClickableWhileSlowScrolling(boolean z) {
        this.o = z;
    }

    public void setOnScrollChangeListener(@Nullable b bVar) {
    }

    @Override // androidx.core.widget.NestedScrollView
    public void setSmoothScrollingEnabled(boolean z) {
        this.Q = z;
    }

    public void setSpringOverScrollerDebug(boolean z) {
        w3l w3lVar = this.E;
        if (w3lVar != null) {
            w3lVar.C(z);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        super.stopNestedScroll(i);
    }

    public COUINestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4, int i5) {
        onNestedScrollInternal(i4, i5, null);
    }

    public COUINestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.o = true;
        this.p = true;
        this.r = new Paint();
        this.s = false;
        this.t = false;
        this.u = 2500;
        this.v = 20.0f;
        this.w = 1500.0f;
        this.y = true;
        this.z = true;
        this.A = new ArrayList<>();
        this.B = true;
        this.C = new Rect();
        this.D = null;
        this.E = null;
        this.G = true;
        this.H = false;
        this.I = null;
        this.L = false;
        this.Q = true;
        this.e0 = -1;
        this.f0 = new int[2];
        this.g0 = new int[2];
        this.n0 = false;
        this.o0 = null;
        e(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUINestedScrollView, i, 0);
        this.B = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUINestedScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        onNestedScrollInternal(i4, 0, null);
        this.i0 += i4;
    }
}
