package com.coui.appcompat.snackbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.ac2;
import com.oplus.aiunit.vision.sg2;
import com.oplus.aiunit.vision.tg2;
import com.oplus.aiunit.vision.ue2;
import com.oplus.aiunit.vision.ug2;
import com.oplus.aiunit.vision.vg2;

/* loaded from: classes9.dex */
public class COUICustomSnackBar extends FrameLayout {
    public final Runnable A;
    public ViewGroup i;
    public View j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public View o;
    public AnimatorSet p;
    public AnimatorSet q;
    public boolean r;
    public long s;
    public boolean t;
    public boolean u;
    public float v;
    public boolean w;
    public int x;
    public int y;
    public final ue2 z;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUICustomSnackBar.a(COUICustomSnackBar.this);
            COUICustomSnackBar.this.setVisibility(8);
            if (COUICustomSnackBar.this.i != null) {
                COUICustomSnackBar.this.i.removeView(COUICustomSnackBar.this);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            COUICustomSnackBar.a(COUICustomSnackBar.this);
        }
    }

    public static /* synthetic */ sg2 a(COUICustomSnackBar cOUICustomSnackBar) {
        cOUICustomSnackBar.getClass();
        return null;
    }

    public final void c() {
        if (this.q == null) {
            this.q = ac2.a(this);
        }
        this.q.addListener(new a());
        this.q.start();
    }

    public void d() {
        if (this.k) {
            c();
            return;
        }
        this.j.setVisibility(8);
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        g();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.x = getTop();
            this.y = getBottom();
            this.v = motionEvent.getY();
            if (f()) {
                this.z.e(true);
            }
        } else if (action == 1) {
            if (f()) {
                this.z.e(false);
            }
            if (this.w) {
                d();
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (this.u) {
            float y = motionEvent.getY() - this.v;
            int top = (int) (getTop() + y);
            int bottom = (int) (getBottom() + y);
            if (top < this.x || bottom < this.y) {
                layout(getLeft(), this.x, getRight(), this.y);
                this.w = false;
            } else {
                layout(getLeft(), top, getRight(), bottom);
                this.w = true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean e() {
        return this.r;
    }

    public boolean f() {
        return this.t;
    }

    public void g() {
        removeCallbacks(this.A);
        if (e()) {
            postDelayed(this.A, getAutoDismissTime());
        }
    }

    public long getAutoDismissTime() {
        return this.s;
    }

    public View getCustomView() {
        return this.j;
    }

    public AnimatorSet getDismissAnimSet() {
        return this.q;
    }

    public AnimatorSet getShowAnimSet() {
        return this.p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i = null;
        removeCallbacks(this.A);
    }

    public void setAutoDismiss(boolean z) {
        this.r = z;
    }

    public void setAutoDismissTime(long j) {
        this.s = j;
    }

    public void setDismissAnimSet(AnimatorSet animatorSet) {
        this.q = animatorSet;
    }

    public void setDismissWithAnim(boolean z) {
        this.k = z;
    }

    public void setHeight(int i) {
        this.n = i;
    }

    public void setOnDismissAnimListener(sg2 sg2Var) {
    }

    public void setOnDismissListener(tg2 tg2Var) {
    }

    public void setOnShowAnimListener(ug2 ug2Var) {
    }

    public void setOnShowListener(vg2 vg2Var) {
    }

    public void setParent(ViewGroup viewGroup) {
        this.i = viewGroup;
    }

    public void setPressFeedBack(boolean z) {
        this.t = z;
    }

    public void setShowAnimSet(AnimatorSet animatorSet) {
        this.p = animatorSet;
    }

    public void setShowWithAnim(boolean z) {
        this.l = z;
    }

    public void setTouchSlidable(boolean z) {
        this.u = z;
    }

    public void setView(View view) {
        this.o = view;
    }

    public void setWidth(int i) {
        this.m = i;
    }
}
