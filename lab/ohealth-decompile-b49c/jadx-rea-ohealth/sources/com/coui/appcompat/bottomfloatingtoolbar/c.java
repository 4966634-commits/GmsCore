package com.coui.appcompat.bottomfloatingtoolbar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class c {
    public final ValueAnimator a;
    public final ArrayList<View> b;
    public ArrayList<View> c;
    public float d;
    public com.coui.appcompat.animation.dynamicanimation.b e;
    public Runnable f;
    public Runnable g;
    public int h;
    public boolean i;
    public boolean j;
    public float k;
    public HashMap<View, Integer> l;
    public int m;
    public float n;
    public boolean o;
    public boolean p;
    public View q;
    public View r;
    public View s;
    public View t;
    public COUIBottomFloatingToolbarMenuView u;

    public class a extends FloatPropertyCompat<c> {
        public a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(c cVar) {
            return c.this.d;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(c cVar, float f) {
            c.this.V(f);
        }
    }

    public class b implements Animator.AnimatorListener {
        public b() {
        }

        public final void a() {
            c.this.a.setFloatValues(7500.0f, 0.0f);
            c.this.a.start();
        }

        public final void b() {
            c.this.P(false, "GapScaleAnimator from gapScaleAnimBack");
            a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NonNull Animator animator) {
            c.this.n = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator) {
            if (c.this.n == 0.75f) {
                if (c.this.h == 1) {
                    c.this.h = 2;
                    ViewParent parent = c.this.u.getParent();
                    if (parent instanceof COUIBottomFloatingToolbar) {
                        ((COUIBottomFloatingToolbar) parent).getAnimationCounter().k();
                    }
                }
                if (!c.this.u.B) {
                    c.this.J();
                }
                b();
            } else if (c.this.n == 0.0f) {
                c.this.u.B = false;
                if (!c.this.e.i()) {
                    c.this.p = true;
                    c.this.h = 0;
                }
            }
            c cVar = c.this;
            cVar.R(((Float) cVar.a.getAnimatedValue()).floatValue());
            c.this.O(false, "GapScaleAnimator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NonNull Animator animator) {
        }
    }

    /* renamed from: com.coui.appcompat.bottomfloatingtoolbar.c$c, reason: collision with other inner class name */
    public class C0168c implements Map.Entry<View, View> {
        public final /* synthetic */ View i;
        public final /* synthetic */ View j;

        public C0168c(View view, View view2) {
            this.i = view;
            this.j = view2;
        }

        @Override // java.util.Map.Entry
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public View getKey() {
            return this.i;
        }

        @Override // java.util.Map.Entry
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public View getValue() {
            return this.j;
        }

        @Override // java.util.Map.Entry
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public View setValue(View view) {
            throw new UnsupportedOperationException("This entry is immutable");
        }
    }

    public c(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 7500.0f);
        this.a = valueAnimatorOfFloat;
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
        this.f = null;
        this.g = null;
        this.h = 0;
        this.i = false;
        this.j = false;
        this.l = new HashMap<>();
        this.m = 0;
        this.n = 0.0f;
        this.o = false;
        this.p = false;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = cOUIBottomFloatingToolbarMenuView;
        a aVar = new a("progress");
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.l(0.5f);
        cVar.i(0.4f);
        com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, aVar);
        this.e = bVar;
        bVar.E(cVar);
        this.e.a(new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.cha
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                com.coui.appcompat.bottomfloatingtoolbar.c.a(this.a, cOUIDynamicAnimation, z, f, f2);
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.dha
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.coui.appcompat.bottomfloatingtoolbar.c.c(this.i, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b());
    }

    public static /* synthetic */ void a(c cVar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        cVar.E(f);
        cVar.O(true, "TransitionAnimation");
    }

    public static /* synthetic */ void b(c cVar, Runnable runnable) {
        cVar.getClass();
        runnable.run();
        cVar.g = null;
    }

    public static /* synthetic */ void c(c cVar, ValueAnimator valueAnimator) {
        cVar.getClass();
        cVar.R(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void d(c cVar, Runnable runnable) {
        cVar.getClass();
        runnable.run();
        cVar.g = null;
    }

    public final void A() {
        this.h = 1;
        this.i = false;
        this.o = false;
        this.a.setFloatValues(0.0f, 7500.0f);
        this.a.start();
    }

    public void B() {
        Runnable runnable = this.f;
        if (runnable != null) {
            runnable.run();
            this.f = null;
        }
    }

    public List<View> C() {
        return this.c;
    }

    public int D() {
        return this.h;
    }

    public final void E(float f) {
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.u;
        cOUIBottomFloatingToolbarMenuView.A = false;
        cOUIBottomFloatingToolbarMenuView.z = false;
        if ((f == 10000.0f || f == 0.0f) && !this.a.isRunning()) {
            this.p = true;
        }
        if (f == 10000.0f) {
            L();
        } else if (f == 0.0f) {
            K();
        }
    }

    public final float F(View view, float f, float f2) {
        if (this.h == 2) {
            Integer num = this.l.get(view);
            if (num != null && num.intValue() == 0) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
                return f;
            }
            if (num != null) {
                if (num.intValue() != 1) {
                    f2 = 1.0f - f2;
                }
                float fMax = Math.max(0.0f, f2);
                view.setScaleX(fMax);
                view.setScaleY(fMax);
                view.setAlpha(fMax);
                return f2;
            }
        }
        return f;
    }

    public final void G() {
        if (this.u.getParent() instanceof View) {
            ((View) this.u.getParent()).invalidate();
        }
    }

    public boolean H() {
        com.coui.appcompat.animation.dynamicanimation.b bVar = this.e;
        if (bVar != null && bVar.i()) {
            return true;
        }
        ValueAnimator valueAnimator = this.a;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public void I(int i, int i2) {
        if (this.h == 0 && this.j) {
            this.j = false;
            ViewParent parent = this.u.getParent();
            if (parent instanceof COUIBottomFloatingToolbar) {
                ((COUIBottomFloatingToolbar) parent).getAnimationCounter().l();
            }
            P(false, "GapScaleAnimator from onMenuViewWidthChanged");
            if (i2 >= i) {
                A();
            } else {
                z();
            }
        }
    }

    public final void J() {
        this.d = 0.0f;
        if (!this.e.i()) {
            P(true, "TransitionAnimation from onPendingAnimationFinished");
        }
        this.k = 10000.0f;
        this.e.r(this.d);
        this.e.x(10000.0f);
        this.u.k.clear();
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.u;
        cOUIBottomFloatingToolbarMenuView.k.addAll(cOUIBottomFloatingToolbarMenuView.j);
    }

    public final void K() {
        this.h = 0;
        for (Map.Entry<View, Integer> entry : this.l.entrySet()) {
            if ((entry.getValue().intValue() == 1 && this.i) || (entry.getValue().intValue() == -1 && !this.i)) {
                this.u.l(entry.getKey());
            }
        }
        if (this.u.getRight() != this.u.t.y().right) {
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.u;
            cOUIBottomFloatingToolbarMenuView.setRight((int) cOUIBottomFloatingToolbarMenuView.t.y().right);
        }
        this.u.i.clear();
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.u;
        cOUIBottomFloatingToolbarMenuView2.i.addAll(cOUIBottomFloatingToolbarMenuView2.k);
    }

    public final void L() {
        this.h = 0;
        for (Map.Entry<View, Integer> entry : this.l.entrySet()) {
            if ((entry.getValue().intValue() == 1 && this.i) || (entry.getValue().intValue() == -1 && !this.i)) {
                this.u.l(entry.getKey());
            }
        }
        if (this.u.getRight() != this.u.t.y().right) {
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.u;
            cOUIBottomFloatingToolbarMenuView.setRight((int) cOUIBottomFloatingToolbarMenuView.t.y().right);
        }
        this.u.i.clear();
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.u;
        cOUIBottomFloatingToolbarMenuView2.i.addAll(cOUIBottomFloatingToolbarMenuView2.k);
    }

    public final void M() {
        int i = this.u.v() ? -1 : 1;
        for (int size = this.u.v() ? this.c.size() - 1 : 0; size >= 0 && size < this.c.size(); size += i) {
            View view = this.c.get(size);
            view.setPivotX(view.getWidth() / 2.0f);
            view.setPivotY(view.getHeight() / 2.0f);
            if (this.h == 2) {
                Integer num = this.l.get(view);
                if (this.u.k.contains(view) && num != null && num.intValue() == 0) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                } else if (num != null) {
                    float f = num.intValue() == 1 ? 1 : 0;
                    view.setScaleX(f);
                    view.setScaleY(f);
                }
            }
        }
    }

    public final boolean N(ArrayList<View> arrayList) {
        if (this.c.isEmpty()) {
            return false;
        }
        int i = this.h;
        if (i == 2) {
            t();
            this.b.clear();
            this.b.addAll(arrayList);
            this.u.k.clear();
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.u;
            cOUIBottomFloatingToolbarMenuView.k.addAll(cOUIBottomFloatingToolbarMenuView.j);
        } else if (i == 1) {
            this.b.clear();
            this.b.addAll(arrayList);
            this.q = this.u.getChildAt(0);
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.u;
            this.s = cOUIBottomFloatingToolbarMenuView2.getChildAt(cOUIBottomFloatingToolbarMenuView2.getChildCount() - 1);
            if (!arrayList.isEmpty()) {
                this.r = arrayList.get(0);
                this.t = arrayList.get(arrayList.size() - 1);
            }
            if (this.q == this.r) {
                this.q = null;
                this.r = null;
            }
            if (this.s == this.t) {
                this.s = null;
                this.t = null;
            }
        }
        this.i = !this.i;
        return true;
    }

    public final void O(boolean z, String str) {
        ViewParent parent = this.u.getParent();
        if (parent instanceof COUIBottomFloatingToolbar) {
            ((COUIBottomFloatingToolbar) parent).getAnimationCounter().g(z, str);
        }
    }

    public final void P(boolean z, String str) {
        ViewParent parent = this.u.getParent();
        if (parent instanceof COUIBottomFloatingToolbar) {
            ((COUIBottomFloatingToolbar) parent).getAnimationCounter().h(z, str);
        }
    }

    public void Q(final Runnable runnable) {
        int i = this.h;
        if (i == 1) {
            if (this.i) {
                this.g = new Runnable() { // from class: com.oplus.aiunit.vision.eha
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.coui.appcompat.bottomfloatingtoolbar.c.d(this.i, runnable);
                    }
                };
                return;
            } else {
                this.u.removeCallbacks(this.g);
                this.g = null;
                return;
            }
        }
        if (i == 2) {
            runnable.run();
        } else if (i == 0) {
            this.g = new Runnable() { // from class: com.oplus.aiunit.vision.fha
                @Override // java.lang.Runnable
                public final void run() {
                    com.coui.appcompat.bottomfloatingtoolbar.c.b(this.i, runnable);
                }
            };
        }
    }

    public final void R(float f) {
        this.n = f / 10000.0f;
        this.u.invalidate();
        G();
    }

    public final void S(ArrayList<View> arrayList) {
        this.d = 0.0f;
        this.m = this.u.getChildCount();
        this.b.clear();
        this.b.addAll(arrayList);
        x();
        if (this.u.k.isEmpty()) {
            this.q = null;
            this.s = null;
        } else {
            this.q = this.u.k.get(0);
            this.s = this.u.k.get(r0.size() - 1);
        }
        if (!arrayList.isEmpty()) {
            this.r = arrayList.get(0);
            this.t = arrayList.get(arrayList.size() - 1);
        }
        if (this.q == this.r) {
            this.q = null;
            this.r = null;
        }
        if (this.s == this.t) {
            this.s = null;
            this.t = null;
        }
    }

    public void T(ArrayList<View> arrayList) {
        if (N(arrayList)) {
            return;
        }
        S(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            s(i, arrayList.get(i), 1);
        }
        LinkedList linkedList = new LinkedList();
        View view = null;
        for (int i2 = 0; i2 < this.u.k.size(); i2++) {
            View view2 = this.u.k.get(i2);
            if (arrayList.contains(view2)) {
                s(-1, view2, 0);
                view = view2;
            } else {
                linkedList.addLast(new C0168c(this.u.k.get(i2), view));
            }
        }
        for (int size = linkedList.size() - 1; size >= 0; size--) {
            Map.Entry entry = (Map.Entry) linkedList.get(size);
            s(this.c.indexOf(entry.getValue()) + 1, (View) entry.getKey(), -1);
        }
        if (this.c.remove(this.u.x)) {
            this.c.add(this.u.x);
        }
        for (Map.Entry<View, Integer> entry2 : this.l.entrySet()) {
            if (entry2.getValue().intValue() == 1) {
                entry2.getKey().setScaleX(0.0f);
                entry2.getKey().setScaleY(0.0f);
            }
        }
        if (!this.u.isAttachedToWindow() || this.c.isEmpty()) {
            return;
        }
        this.j = true;
    }

    public void U(Runnable runnable) {
        this.f = runnable;
    }

    public final void V(float f) {
        this.d = f;
        this.u.invalidate();
        G();
    }

    public void W() {
        if (this.e.y()) {
            this.e.F();
        }
        if (this.a.isRunning()) {
            this.a.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void X() {
        boolean zV = this.u.v();
        View view = zV ? this.t : this.r;
        View view2 = zV ? this.s : this.q;
        View view3 = zV ? this.r : this.t;
        View view4 = zV ? this.q : this.s;
        float f = (this.o ? 1 : -1) * this.n;
        float f2 = r9.w * (f + 1.0f);
        float f3 = this.u.w * f * (this.m - 1);
        float f4 = 2.0f;
        float paddingLeft = this.u.getPaddingLeft() - (f3 / 2.0f);
        int size = zV ? this.c.size() - 1 : 0;
        int i = zV ? -1 : 1;
        int size2 = zV ? 0 : this.c.size() - 1;
        int i2 = size;
        while (i2 >= 0 && i2 < this.c.size()) {
            View view5 = this.c.get(i2);
            view5.setPivotX(view5.getWidth() / f4);
            view5.setPivotY(view5.getHeight() / f4);
            float f5 = this.d / 10000.0f;
            float F = F(view5, 1.0f, f5);
            float scaleX = (view5.getScaleX() * f2) / f4;
            float scaleX2 = (view5.getScaleX() * f2) / f4;
            float f6 = f4;
            if (F < 0.0f) {
                scaleX = 5.0f * F * f2;
                scaleX2 = scaleX;
            }
            float fMax = Math.max(0.0f, Math.min(f5, 1.0f));
            if (view5 == view) {
                fMax = 1.0f - fMax;
            } else {
                if (view5 != view2) {
                    if (view5 == view3) {
                        fMax = 1.0f - fMax;
                    } else if (view5 == view4) {
                    }
                    scaleX2 *= fMax;
                }
                float f7 = paddingLeft + scaleX;
                if (i2 == size) {
                    f7 -= scaleX;
                }
                float measuredWidth = f7 - ((view5.getMeasuredWidth() * (1.0f - view5.getScaleX())) / f6);
                view5.setX(measuredWidth);
                paddingLeft = f7 + (view5.getMeasuredWidth() * view5.getScaleX()) + scaleX2;
                if (i2 != size2 && F < 0.0f) {
                    view5.setX(measuredWidth + scaleX2);
                }
                i2 += i;
                f4 = f6;
            }
            scaleX *= fMax;
            float f72 = paddingLeft + scaleX;
            if (i2 == size) {
            }
            float measuredWidth2 = f72 - ((view5.getMeasuredWidth() * (1.0f - view5.getScaleX())) / f6);
            view5.setX(measuredWidth2);
            paddingLeft = f72 + (view5.getMeasuredWidth() * view5.getScaleX()) + scaleX2;
            if (i2 != size2) {
            }
            i2 += i;
            f4 = f6;
        }
        if (this.p) {
            this.c.clear();
            this.p = false;
        }
    }

    public final void s(int i, View view, int i2) {
        if (!this.c.contains(view)) {
            this.c.add(i, view);
        }
        this.l.put(view, Integer.valueOf(i2));
    }

    public void t() {
        if (!this.e.i()) {
            P(true, "TransitionAnimation from animationRollBack");
        }
        if (this.i) {
            this.k = 10000.0f;
            this.e.x(10000.0f);
        } else {
            this.k = 0.0f;
            this.e.x(0.0f);
        }
    }

    public void u() {
        if (this.a.isRunning()) {
            this.a.cancel();
            R(0.0f);
        }
    }

    public void v() {
        u();
        M();
        w();
    }

    public void w() {
        if (this.e.i()) {
            this.e.c();
            V(this.k);
            E(this.k);
        }
    }

    public final void x() {
        this.l.clear();
        this.c.clear();
    }

    public void y() {
        Runnable runnable = this.g;
        if (runnable != null) {
            runnable.run();
            this.g = null;
        }
    }

    public final void z() {
        this.h = 1;
        this.i = false;
        this.o = true;
        this.a.setFloatValues(0.0f, 7500.0f);
        this.a.start();
    }
}
