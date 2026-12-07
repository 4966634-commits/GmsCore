package com.heytap.health.base.view.refreshlayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Scroller;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.ScrollingView;
import com.heytap.health.base.view.refreshlayout.header.BaseRefreshHeaderView;
import com.oplus.aiunit.vision.a58;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kv9;
import com.oplus.aiunit.vision.m4f;

/* loaded from: classes8.dex */
public class PullRefreshLayout extends FrameLayout {
    public boolean A;
    public boolean B;
    public a58 C;
    public m4f D;
    public Scroller i;
    public int j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public int p;
    public float q;
    public boolean r;
    public boolean s;
    public float t;
    public float u;
    public kv9 v;
    public View w;
    public BaseRefreshHeaderView x;
    public boolean y;
    public boolean z;

    public PullRefreshLayout(Context context) {
        this(context, null);
    }

    public final boolean b(float f) {
        boolean z = this.q < f;
        if (getScrollY() != 0) {
            return false;
        }
        if (z && this.v.b(this.w)) {
            return false;
        }
        if ((z || !this.v.a(this.w)) && this.q != f) {
            return !this.A || this.o == 0.0f;
        }
        return false;
    }

    public View c(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (e(childAt)) {
                return childAt;
            }
            if (childAt instanceof ViewGroup) {
                return c((ViewGroup) childAt);
            }
        }
        return viewGroup;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.s && this.i.computeScrollOffset()) {
            this.o = -this.i.getCurrY();
            scrollTo(0, this.i.getCurrY());
            invalidate();
            BaseRefreshHeaderView baseRefreshHeaderView = this.x;
            if (baseRefreshHeaderView != null) {
                baseRefreshHeaderView.c(this.o);
                if (!this.x.b() || this.z) {
                    return;
                }
                this.D.a();
                this.s = true;
                this.z = true;
            }
        }
    }

    public final void d(Context context, AttributeSet attributeSet, int i) {
        this.i = new Scroller(context);
        this.j = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.C == null || this.v == null || this.w == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.y = false;
            this.p = 0;
            this.k = motionEvent.getY();
            this.m = motionEvent.getX();
            this.l = motionEvent.getY();
            this.q = this.k;
        } else if (actionMasked == 1) {
            this.s = false;
            this.y = false;
            BaseRefreshHeaderView baseRefreshHeaderView = this.x;
            if (baseRefreshHeaderView == null || !baseRefreshHeaderView.a()) {
                this.i.startScroll(0, getScrollY(), 0, -getScrollY(), 500);
                invalidate();
            } else if (!this.A) {
                this.x.e();
                this.i.startScroll(0, getScrollY(), 0, -(getScrollY() + this.x.getHeaderHeight()), 500);
                invalidate();
            } else if (!this.z) {
                this.D.a();
                this.z = true;
            }
        } else {
            if (actionMasked == 2) {
                float y = motionEvent.getY(this.p);
                this.n = y;
                if (this.r) {
                    this.q = y;
                }
                if ((!this.C.a(this.m, this.k, motionEvent.getX(), motionEvent.getY()) || this.y) && !this.s) {
                    this.y = this.B;
                    this.q = this.n;
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (b(motionEvent.getY(this.p))) {
                    this.q = this.n;
                    return super.dispatchTouchEvent(motionEvent);
                }
                g();
                this.q = this.n;
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.p = actionIndex;
                    this.q = motionEvent.getY(actionIndex);
                    this.r = true;
                } else if (actionMasked == 6) {
                    this.r = true;
                    if (motionEvent.getPointerCount() == 2 || this.p == motionEvent.getActionIndex()) {
                        this.p = 0;
                        this.q = this.l;
                    } else {
                        this.p = motionEvent.getPointerCount() - 2;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean e(View view) {
        return (view instanceof ScrollView) || (view instanceof NestedScrollingChild) || (view instanceof ListView) || (view instanceof ScrollingView);
    }

    public final /* synthetic */ void f() {
        this.i.startScroll(0, getScrollY(), 0, -getScrollY(), 300);
        invalidate();
    }

    public final void g() {
        this.s = true;
        float f = this.n - this.q;
        float fAbs = Math.abs(this.o / this.t);
        if (fAbs == 1.0f) {
            fAbs = -2.1474836E9f;
        }
        float f2 = f / (this.u * (1.0f / (1.0f - fAbs)));
        float f3 = this.o;
        float f4 = f2 + f3;
        if (f3 * f4 < 0.0f) {
            this.o = 0.0f;
        } else {
            this.o = f4;
        }
        if (!this.A) {
            scrollTo(0, (int) (-this.o));
        }
        this.r = false;
        BaseRefreshHeaderView baseRefreshHeaderView = this.x;
        if (baseRefreshHeaderView != null) {
            baseRefreshHeaderView.c(this.o);
        }
    }

    public void h() {
        BaseRefreshHeaderView baseRefreshHeaderView = this.x;
        if (baseRefreshHeaderView != null) {
            baseRefreshHeaderView.f();
        }
    }

    public void i(BaseRefreshHeaderView baseRefreshHeaderView, ViewGroup viewGroup) {
        this.x = baseRefreshHeaderView;
        if (baseRefreshHeaderView != null) {
            baseRefreshHeaderView.setParent(viewGroup);
            if (this.A) {
                baseRefreshHeaderView.setCanTranslation(false);
            }
        }
    }

    public void j(kv9 kv9Var, View view) {
        this.v = kv9Var;
        if (e(view)) {
            this.w = view;
        } else {
            this.w = c((ViewGroup) view);
        }
    }

    public void k() {
        this.x.d();
        this.z = false;
        this.s = false;
        if (!this.A) {
            this.x.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.o4f
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.f();
                }
            }, 800L);
        } else {
            this.o = 0.0f;
            this.x.c(0.0f);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = (action == 1 || action == 3) && Math.abs(this.o) >= ((float) this.j);
        f2b.c("PullRefreshLayout", "onInterceptTouchEvent() called with: ev = [" + motionEvent + "] intercept=" + z + " mTotalOffsetY=" + this.o + " mTouchSlop=" + this.j);
        return z || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        setClickable(true);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            if (!getChildAt(i5).isClickable()) {
                getChildAt(i5).setClickable(true);
            }
        }
        this.t = i2;
    }

    public void setBounceCallBack(m4f m4fVar) {
        this.D = m4fVar;
    }

    public void setEventForwardingHelper(a58 a58Var) {
        this.C = a58Var;
    }

    public void setmDampingCoefficient(float f) {
        this.u = f;
    }

    public void setmDisallowBounce(boolean z) {
        this.A = z;
    }

    public PullRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PullRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = 3.5f;
        this.B = true;
        d(context, attributeSet, i);
    }
}
