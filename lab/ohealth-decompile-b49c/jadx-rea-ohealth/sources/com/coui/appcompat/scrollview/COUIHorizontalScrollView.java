package com.coui.appcompat.scrollview;

import android.content.Context;
import android.content.res.TypedArray;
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
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.glo;
import com.oplus.aiunit.vision.jd2;
import com.oplus.aiunit.vision.le2;
import com.oplus.aiunit.vision.th2;
import com.oplus.aiunit.vision.w3l;
import com.support.scrollview.R$styleable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class COUIHorizontalScrollView extends HorizontalScrollView {
    public int A;
    public long B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public float I;
    public boolean L;
    public boolean M;
    public int Q;
    public float R;
    public float W;
    public float d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public int i;
    public boolean i0;
    public long j;
    public Boolean j0;
    public final Rect k;
    public jd2 l;
    public w3l m;
    public int n;
    public boolean o;
    public View p;
    public boolean q;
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
        public int scrollOffsetFromStart;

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
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.scrollOffsetFromStart + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.scrollOffsetFromStart);
        }

        public COUISavedState(Parcel parcel) {
            super(parcel);
            this.scrollOffsetFromStart = parcel.readInt();
        }

        public COUISavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.scrollOffsetFromStart = parcel.readInt();
        }
    }

    public COUIHorizontalScrollView(Context context) {
        this(context, null);
    }

    private int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingLeft()) - getPaddingRight()));
        }
        return 0;
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.l == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.l.g();
    }

    public final boolean a() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (getWidth() < childAt.getWidth() + getPaddingLeft() + getPaddingRight()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public boolean arrowScroll(int i) {
        int right;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !q(viewFindNextFocus, maxScrollAmount)) {
            if (i == 17 && getScrollX() < maxScrollAmount) {
                maxScrollAmount = getScrollX();
            } else if (i == 66 && getChildCount() > 0 && (right = getChildAt(0).getRight() - (getScrollX() + getWidth())) < maxScrollAmount) {
                maxScrollAmount = right;
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 66) {
                maxScrollAmount = -maxScrollAmount;
            }
            c(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.k);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.k);
            c(computeScrollDeltaToGetChildRectOnScreen(this.k));
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || !o(viewFindFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    public final boolean b(@NonNull View view, @NonNull MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = true;
        int[] iArr = {0, 1};
        for (int i = 0; i < 2; i++) {
            motionEvent.setAction(iArr[i]);
            zDispatchTouchEvent &= view.dispatchTouchEvent(motionEvent);
        }
        return zDispatchTouchEvent;
    }

    public final void c(int i) {
        if (i != 0) {
            if (this.t) {
                x(i, 0);
            } else {
                scrollBy(i, 0);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void computeScroll() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        COUIHorizontalScrollView cOUIHorizontalScrollView;
        jd2 jd2Var = this.l;
        if (jd2Var == null || !jd2Var.computeScrollOffset()) {
            if (this.g0) {
                this.g0 = false;
                return;
            }
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int iA = this.l.a();
        int iD = this.l.d();
        if (scrollX == iA && scrollY == iD) {
            cOUIHorizontalScrollView = this;
        } else {
            int i = iD - scrollY;
            cOUIHorizontalScrollView = this;
            cOUIHorizontalScrollView.overScrollBy(iA - scrollX, i, scrollX, scrollY, getScrollRange(), 0, this.y, 0, false);
            cOUIHorizontalScrollView.onScrollChanged(cOUIHorizontalScrollView.getScrollX(), cOUIHorizontalScrollView.getScrollY(), scrollX, scrollY);
        }
        if (cOUIHorizontalScrollView.awakenScrollBars()) {
            return;
        }
        cOUIHorizontalScrollView.postInvalidateOnAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View d(boolean z, int i, int i2) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = focusables.get(i3);
            int left = view2.getLeft();
            int right = view2.getRight();
            if (i < right && left < i2) {
                boolean z3 = i < left && right < i2;
                if (view == null) {
                    view = view2;
                    z2 = z3;
                } else {
                    boolean z4 = (z && left < view.getLeft()) || (!z && right > view.getRight());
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

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jd2 jd2Var;
        if (this.L || (this.M && p())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.Q >= Math.abs(velocityAlongScrollableDirection)) {
                jd2 jd2Var2 = this.l;
                float f = 0.0f;
                if (jd2Var2 != null && jd2Var2.g() != 0.0f) {
                    f = this.I;
                }
                this.d0 = f;
                jd2 jd2Var3 = this.l;
                if (jd2Var3 != null) {
                    jd2Var3.abortAnimation();
                }
                stopNestedScroll();
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (jd2Var = this.l) != null && jd2Var.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final View e(boolean z, int i, View view) {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength() / 2;
        int i2 = i + horizontalFadingEdgeLength;
        int width = (i + getWidth()) - horizontalFadingEdgeLength;
        return (view == null || view.getLeft() >= width || view.getRight() <= i2) ? d(z, i2, width) : view;
    }

    @Override // android.widget.HorizontalScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        this.k.setEmpty();
        if (a()) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 21) {
                    return !keyEvent.isAltPressed() ? arrowScroll(17) : fullScroll(17);
                }
                if (keyCode == 22) {
                    return !keyEvent.isAltPressed() ? arrowScroll(66) : fullScroll(66);
                }
                if (keyCode == 62) {
                    pageScroll(keyEvent.isShiftPressed() ? 17 : 66);
                    return false;
                }
            }
            return false;
        }
        if (isFocused()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 66);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(66)) {
                return true;
            }
        }
        return false;
    }

    public final View f(MotionEvent motionEvent) {
        View view = null;
        if (!m(motionEvent)) {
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
                if (zContains && b(childAt, motionEventObtain)) {
                    view = childAt;
                }
                motionEventObtain.recycle();
            }
        }
        return view;
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i) {
        int i2;
        this.I = i;
        if (getChildCount() > 0) {
            int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
            int iMax = Math.max(0, (getChildAt(0).getRight() - getPaddingLeft()) - width);
            jd2 jd2Var = this.l;
            if (jd2Var != null) {
                i2 = i;
                jd2Var.fling(getScrollX(), getScrollY(), i2, 0, 0, iMax, 0, 0, width / 2, 0);
            } else {
                i2 = i;
            }
            if (!this.g0) {
                this.g0 = true;
            }
            boolean z = i2 > 0;
            View viewFindFocus = findFocus();
            jd2 jd2Var2 = this.l;
            View viewE = e(z, jd2Var2 != null ? jd2Var2.c() : 0, viewFindFocus);
            if (viewE == null) {
                viewE = this;
            }
            if (viewE != viewFindFocus) {
                viewE.requestFocus(z ? 66 : 17);
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.HorizontalScrollView
    public boolean fullScroll(int i) {
        boolean z = i == 66;
        int width = getWidth();
        Rect rect = this.k;
        rect.left = 0;
        rect.right = width;
        if (z && getChildCount() > 0) {
            this.k.right = getChildAt(0).getRight();
            Rect rect2 = this.k;
            rect2.left = rect2.right - width;
        }
        Rect rect3 = this.k;
        return u(i, rect3.left, rect3.right);
    }

    public final boolean g(float f, float f2) {
        return !(this.L || (this.M && p())) || f2 == 0.0f || ((double) Math.abs(f / f2)) > Math.tan(((double) this.R) * 0.017453292519943295d);
    }

    public int getScrollableRange() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final boolean h(int i, int i2) {
        if (getChildCount() > 0) {
            int scrollX = getScrollX();
            View childAt = getChildAt(0);
            if (i2 >= childAt.getTop() && i2 < childAt.getBottom() && i >= childAt.getLeft() - scrollX && i < childAt.getRight() - scrollX) {
                return true;
            }
        }
        return false;
    }

    public final void i(Context context) {
        if (this.l == null) {
            w3l w3lVar = new w3l(context);
            this.m = w3lVar;
            w3lVar.H(3.2f);
            this.m.E(true);
            this.l = this.m;
            setEnableFlingSpeedIncrease(true);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.u = viewConfiguration.getScaledTouchSlop();
        this.v = viewConfiguration.getScaledMinimumFlingVelocity();
        this.w = viewConfiguration.getScaledMaximumFlingVelocity();
        int i = displayMetrics.widthPixels;
        this.x = i;
        this.y = i;
        this.i = i;
        this.z = viewConfiguration.getScaledHorizontalScrollFactor();
        setOverScrollMode(0);
    }

    @Override // android.widget.HorizontalScrollView
    public boolean isFillViewport() {
        return this.s;
    }

    @Override // android.widget.HorizontalScrollView
    public boolean isSmoothScrollingEnabled() {
        return this.t;
    }

    public final void j() {
        VelocityTracker velocityTracker = this.r;
        if (velocityTracker == null) {
            this.r = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public final void k() {
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
    }

    public void l() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean m(MotionEvent motionEvent) {
        int x = (int) (motionEvent.getX() - this.C);
        return System.currentTimeMillis() - this.B < 100 && ((int) Math.sqrt((double) (x * x))) < 10;
    }

    public final Boolean n() {
        if (this.j0 == null) {
            this.j0 = Boolean.valueOf(th2.e());
        }
        return this.j0;
    }

    public final boolean o(View view) {
        return !q(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f0) {
            this.f0 = false;
        }
        if (this.g0) {
            this.g0 = false;
        }
        w3l w3lVar = this.m;
        if (w3lVar != null) {
            w3lVar.u();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 8 && !this.q) {
            int iRound = Math.round((motionEvent.isFromSource(2) ? (motionEvent.getMetaState() & 1) != 0 ? -motionEvent.getAxisValue(9) : motionEvent.getAxisValue(10) : motionEvent.isFromSource(4194304) ? motionEvent.getAxisValue(26) : 0.0f) * this.z);
            if (iRound != 0) {
                int scrollRange = getScrollRange();
                int scrollX = getScrollX();
                int i = iRound + scrollX;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != scrollX) {
                    super.scrollTo(scrollRange, getScrollY());
                    return true;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e2  */
    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.q) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            jd2 jd2Var = this.l;
            float fG = jd2Var != null ? jd2Var.g() : 0.0f;
            this.E = Math.abs(fG) > 0.0f && Math.abs(fG) < 250.0f && ((Math.abs(this.I) > 1500.0f ? 1 : (Math.abs(this.I) == 1500.0f ? 0 : -1)) > 0);
            this.F = p();
            this.B = System.currentTimeMillis();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (h(x, (int) motionEvent.getY())) {
                this.n = x;
                this.C = x;
                this.D = y;
                this.A = motionEvent.getPointerId(0);
                j();
                this.r.addMovement(motionEvent);
                jd2 jd2Var2 = this.l;
                this.q = (jd2Var2 == null || jd2Var2.f()) ? false : true;
            } else {
                this.q = false;
                t();
            }
        } else if (i == 1) {
            this.q = false;
            this.A = -1;
            jd2 jd2Var3 = this.l;
            if (jd2Var3 != null && jd2Var3.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
        } else if (i == 2) {
            int i2 = this.A;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIHorScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                } else {
                    int x2 = (int) motionEvent.getX(iFindPointerIndex);
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x2 - this.C);
                    int iAbs2 = Math.abs(y2 - this.D);
                    if (iAbs > this.u && (getNestedScrollAxes() & 1) == 0 && g(iAbs, iAbs2)) {
                        this.q = true;
                        this.n = x2;
                        k();
                        this.r.addMovement(motionEvent);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i != 3) {
            if (i == 5) {
                int actionIndex = motionEvent.getActionIndex();
                int x3 = (int) motionEvent.getX(actionIndex);
                this.n = x3;
                this.C = x3;
                this.D = (int) motionEvent.getY(actionIndex);
                this.A = motionEvent.getPointerId(actionIndex);
            } else if (i == 6) {
                r(motionEvent);
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.A);
                if (iFindPointerIndex2 == -1) {
                    Log.e("COUIHorScrollView", "Invalid pointerId=" + this.A + " in onInterceptTouchEvent ACTION_POINTER_UP");
                } else {
                    int x4 = (int) motionEvent.getX(iFindPointerIndex2);
                    this.n = x4;
                    this.C = x4;
                    this.D = (int) motionEvent.getY(iFindPointerIndex2);
                }
            }
        }
        return this.q;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.s && View.MeasureSpec.getMode(i) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int paddingLeft = getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin;
            int paddingTop = getPaddingTop() + getPaddingBottom() + layoutParams.topMargin + layoutParams.bottomMargin;
            int measuredWidth = getMeasuredWidth() - paddingLeft;
            if (childAt.getMeasuredWidth() < measuredWidth) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), ViewGroup.getChildMeasureSpec(i2, paddingTop, layoutParams.height));
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (getScrollY() == i2 && getScrollX() == i) {
            return;
        }
        if ((i < 0 || i > getScrollRange()) && this.g0) {
            int scrollRange = i >= getScrollRange() ? getScrollRange() : 0;
            i = le2.a(scrollRange, i - scrollRange, this.i);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getWidth() <= getScrollableRange())) {
            i = Math.min(Math.max(i, 0), getScrollRange());
        }
        if (getScrollX() >= 0 && i < 0 && this.g0) {
            s();
            w3l w3lVar = this.m;
            if (w3lVar != null) {
                w3lVar.notifyHorizontalEdgeReached(i, 0, this.y);
            }
        }
        if (getScrollX() <= getScrollRange() && i > getScrollRange() && this.g0) {
            s();
            w3l w3lVar2 = this.m;
            if (w3lVar2 != null) {
                w3lVar2.notifyHorizontalEdgeReached(i, getScrollRange(), this.y);
            }
        }
        if (n().booleanValue()) {
            glo.b(this, i);
            glo.c(this, i2);
        } else {
            super.scrollTo(i, i2);
        }
        l();
        awakenScrollBars();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 66;
        } else if (i == 1) {
            i = 17;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || o(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = getContext().getResources().getDisplayMetrics().widthPixels;
        this.x = i5;
        this.y = i5;
        this.i = i5;
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !q(viewFindFocus, getRight() - getLeft())) {
            return;
        }
        viewFindFocus.getDrawingRect(this.k);
        offsetDescendantRectToMyCoords(viewFindFocus, this.k);
        c(computeScrollDeltaToGetChildRectOnScreen(this.k));
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        k();
        this.r.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                boolean zP = p();
                boolean z = this.G && this.E;
                boolean z2 = this.H && this.F && zP;
                if (z || z2) {
                    f(motionEvent);
                }
                if (this.q) {
                    k();
                    VelocityTracker velocityTracker = this.r;
                    velocityTracker.computeCurrentVelocity(1000, this.w);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.A);
                    if (Math.abs(xVelocity) <= this.v) {
                        jd2 jd2Var = this.l;
                        if (jd2Var != null && jd2Var.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                            postInvalidateOnAnimation();
                        }
                    } else if (getScrollX() < 0) {
                        if (xVelocity > -1500) {
                            jd2 jd2Var2 = this.l;
                            if (jd2Var2 != null) {
                                jd2Var2.i(-xVelocity);
                            }
                            jd2 jd2Var3 = this.l;
                            if (jd2Var3 != null && jd2Var3.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                                postInvalidateOnAnimation();
                            }
                        } else {
                            fling(-xVelocity);
                        }
                    } else if (getScrollX() > getScrollRange()) {
                        if (xVelocity < 1500) {
                            jd2 jd2Var4 = this.l;
                            if (jd2Var4 != null) {
                                jd2Var4.i(-xVelocity);
                            }
                            jd2 jd2Var5 = this.l;
                            if (jd2Var5 != null && jd2Var5.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                                postInvalidateOnAnimation();
                            }
                        } else {
                            fling(-xVelocity);
                        }
                    } else if (getScrollX() > 0 && getScrollX() < getScrollRange()) {
                        fling(-xVelocity);
                    }
                    if (getScrollX() < 0 || getScrollX() > getScrollRange()) {
                        s();
                    }
                    this.A = -1;
                    this.q = false;
                    t();
                } else {
                    jd2 jd2Var6 = this.l;
                    if (jd2Var6 != null && jd2Var6.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                        postInvalidateOnAnimation();
                    }
                }
            } else if (action == 2) {
                jd2 jd2Var7 = this.l;
                if ((jd2Var7 instanceof w3l) && this.h0) {
                    ((w3l) jd2Var7).J();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.A);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIHorScrollView", "Invalid pointerId=" + this.A + " in onTouchEvent");
                } else {
                    int x = (int) motionEvent.getX(iFindPointerIndex);
                    int iB = this.n - x;
                    if (!this.q && Math.abs(iB) > this.u) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.q = true;
                        iB = iB > 0 ? iB - this.u : iB + this.u;
                    }
                    if (this.q) {
                        this.n = x;
                        int scrollRange = getScrollRange();
                        if (getScrollX() < 0) {
                            iB = le2.b(iB, getScrollX(), this.x);
                        } else if (getScrollX() > getScrollRange()) {
                            iB = le2.b(iB, getScrollX() - getScrollRange(), this.x);
                        }
                        if (overScrollBy(iB, 0, getScrollX(), 0, scrollRange, 0, this.x, 0, true) && !hasNestedScrollingParent()) {
                            this.r.clear();
                        }
                    }
                }
            } else if (action != 3) {
                if (action == 6) {
                    r(motionEvent);
                }
            } else if (this.q && getChildCount() > 0) {
                jd2 jd2Var8 = this.l;
                if (jd2Var8 != null && jd2Var8.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                    postInvalidateOnAnimation();
                }
                this.A = -1;
                this.q = false;
                t();
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            jd2 jd2Var9 = this.l;
            if (jd2Var9 != null && !jd2Var9.f() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            jd2 jd2Var10 = this.l;
            if (jd2Var10 != null && !jd2Var10.f()) {
                this.d0 = this.l.g() != 0.0f ? this.I : 0.0f;
                this.l.abortAnimation();
                if (this.g0) {
                    this.g0 = false;
                }
            }
            int x2 = (int) motionEvent.getX();
            this.n = x2;
            this.C = x2;
            this.D = (int) motionEvent.getY();
            this.A = motionEvent.getPointerId(0);
        }
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        w3l w3lVar;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (w3lVar = this.m) == null) {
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

    public final boolean p() {
        return getScrollX() < 0 || getScrollX() > getScrollRange();
    }

    @Override // android.widget.HorizontalScrollView
    public boolean pageScroll(int i) {
        boolean z = i == 66;
        int width = getWidth();
        if (z) {
            this.k.left = getScrollX() + width;
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (this.k.left + width > childAt.getRight()) {
                    this.k.left = childAt.getRight() - width;
                }
            }
        } else {
            this.k.left = getScrollX() - width;
            Rect rect = this.k;
            if (rect.left < 0) {
                rect.left = 0;
            }
        }
        Rect rect2 = this.k;
        int i2 = rect2.left;
        int i3 = width + i2;
        rect2.right = i3;
        return u(i, i2, i3);
    }

    public final boolean q(View view, int i) {
        view.getDrawingRect(this.k);
        offsetDescendantRectToMyCoords(view, this.k);
        return this.k.right + i >= getScrollX() && this.k.left - i <= getScrollX() + getWidth();
    }

    public final void r(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.A) {
            int i = action == 0 ? 1 : 0;
            int x = (int) motionEvent.getX(i);
            this.n = x;
            this.C = x;
            this.D = (int) motionEvent.getY(i);
            this.A = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.r;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null && view2.getRevealOnFocusHint()) {
            if (this.o) {
                this.p = view2;
            } else {
                v(view2);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return w(rect, z);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            t();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.o = true;
        super.requestLayout();
    }

    public final void s() {
        if (this.i0) {
            performHapticFeedback(307);
        }
    }

    public void setAvoidAccidentalTouch(boolean z) {
        this.e0 = z;
    }

    public void setDispatchEventWhileOverScrolling(boolean z) {
        this.M = z;
    }

    public void setDispatchEventWhileScrolling(boolean z) {
        this.L = z;
    }

    public void setDispatchEventWhileScrollingThreshold(int i) {
        this.Q = i;
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        w3l w3lVar = this.m;
        if (w3lVar != null) {
            w3lVar.D(z);
        }
    }

    public void setEnableVibrator(boolean z) {
        this.i0 = z;
    }

    public void setEventFilterTangent(float f) {
        this.R = f;
    }

    public void setFastFlingThreshold(float f) {
        this.W = Math.max(f, 0.0f);
    }

    @Override // android.widget.HorizontalScrollView
    public void setFillViewport(boolean z) {
        if (z != this.s) {
            this.s = z;
            requestLayout();
        }
    }

    public void setIsUseOptimizedScroll(boolean z) {
        this.h0 = z;
    }

    public void setItemClickableWhileOverScrolling(boolean z) {
        this.H = z;
    }

    public void setItemClickableWhileSlowScrolling(boolean z) {
        this.G = z;
    }

    @Override // android.widget.HorizontalScrollView
    public void setSmoothScrollingEnabled(boolean z) {
        this.t = z;
    }

    public void setSpringOverScrollerDebug(boolean z) {
        w3l w3lVar = this.m;
        if (w3lVar != null) {
            w3lVar.C(z);
        }
    }

    public final void t() {
        VelocityTracker velocityTracker = this.r;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.r = null;
        }
    }

    public final boolean u(int i, int i2, int i3) {
        int width = getWidth();
        int scrollX = getScrollX();
        int i4 = width + scrollX;
        boolean z = false;
        boolean z2 = i == 17;
        View viewD = d(z2, i2, i3);
        if (viewD == null) {
            viewD = this;
        }
        if (i2 < scrollX || i3 > i4) {
            c(z2 ? i2 - scrollX : i3 - i4);
            z = true;
        }
        if (viewD != findFocus()) {
            viewD.requestFocus(i);
        }
        return z;
    }

    public final void v(View view) {
        view.getDrawingRect(this.k);
        offsetDescendantRectToMyCoords(view, this.k);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(this.k);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(iComputeScrollDeltaToGetChildRectOnScreen, 0);
        }
    }

    public final boolean w(Rect rect, boolean z) {
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        boolean z2 = iComputeScrollDeltaToGetChildRectOnScreen != 0;
        if (z2) {
            if (z) {
                scrollBy(iComputeScrollDeltaToGetChildRectOnScreen, 0);
                return z2;
            }
            x(iComputeScrollDeltaToGetChildRectOnScreen, 0);
        }
        return z2;
    }

    public final void x(int i, int i2) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.j > 250) {
            int iMax = Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
            int scrollX = getScrollX();
            int iMax2 = Math.max(0, Math.min(i + scrollX, iMax)) - scrollX;
            jd2 jd2Var = this.l;
            if (jd2Var != null) {
                jd2Var.startScroll(scrollX, getScrollY(), iMax2, 0);
            }
            postInvalidateOnAnimation();
        } else {
            jd2 jd2Var2 = this.l;
            if (jd2Var2 != null && !jd2Var2.f()) {
                this.d0 = this.l.g() != 0.0f ? this.I : 0.0f;
                this.l.abortAnimation();
                if (this.g0) {
                    this.g0 = false;
                }
            }
            scrollBy(i, i2);
        }
        this.j = AnimationUtils.currentAnimationTimeMillis();
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.k = new Rect();
        this.l = null;
        this.m = null;
        this.o = true;
        this.p = null;
        this.q = false;
        this.t = true;
        this.A = -1;
        this.G = true;
        this.H = true;
        this.L = false;
        this.M = false;
        this.Q = 2500;
        this.R = 20.0f;
        this.W = 1500.0f;
        this.e0 = true;
        this.f0 = false;
        this.g0 = false;
        this.h0 = true;
        this.i0 = true;
        this.j0 = null;
        i(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHorizontalScrollView, i, 0);
        this.i0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIHorizontalScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = 0;
        this.k = new Rect();
        this.l = null;
        this.m = null;
        this.o = true;
        this.p = null;
        this.q = false;
        this.t = true;
        this.A = -1;
        this.G = true;
        this.H = true;
        this.L = false;
        this.M = false;
        this.Q = 2500;
        this.R = 20.0f;
        this.W = 1500.0f;
        this.e0 = true;
        this.f0 = false;
        this.g0 = false;
        this.h0 = true;
        this.i0 = true;
        this.j0 = null;
        i(context);
    }
}
