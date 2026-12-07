package com.coui.appcompat.lifecycle;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.coui.appcompat.sidepane.COUISidePaneLayout;
import com.oplus.aiunit.vision.qg2;

/* loaded from: classes9.dex */
public class COUISidePaneLifeCycleObserver implements LifecycleObserver {
    public boolean i;
    public COUISidePaneLayout j;
    public View k;
    public View l;
    public View m;
    public Activity n;
    public int o;
    public final View.OnLayoutChangeListener p;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (COUISidePaneLifeCycleObserver.this.j.q()) {
                return;
            }
            qg2.d(COUISidePaneLifeCycleObserver.this.l, COUISidePaneLifeCycleObserver.this.n);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private void componentCreate() {
        d(true);
        this.j.addOnLayoutChangeListener(this.p);
        this.j.setLifeCycleObserverListener(null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private void componentDestroy() {
        this.j.removeOnLayoutChangeListener(this.p);
        this.j.setPanelSlideListener(null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private void componentRestore() {
        c();
    }

    public final void c() {
        if (qg2.b(this.n) || qg2.c(this.n)) {
            View view = this.m;
            if (view != null) {
                view.setVisibility(this.j.q() ? 0 : 8);
            }
            if (this.l == null || this.j.q()) {
                return;
            }
            qg2.d(this.l, this.n);
            return;
        }
        View view2 = this.m;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.l;
        if (view3 == null || !(view3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams) this.l.getLayoutParams(), 0);
    }

    public void d(boolean z) {
        if (qg2.b(this.n) || qg2.c(this.n)) {
            View view = this.k;
            if (view != null) {
                view.setVisibility(8);
            }
            if (this.i) {
                this.j.setFirstViewWidth(this.o);
                this.j.getChildAt(0).getLayoutParams().width = this.o;
            }
            this.j.setCoverStyle(false);
            this.j.setDefaultShowPane(Boolean.TRUE);
            View view2 = this.m;
            if (view2 != null) {
                view2.setVisibility(this.j.q() ? 0 : 8);
            }
            if (this.l != null) {
                if (!this.j.q()) {
                    qg2.d(this.l, this.n);
                }
                if (z) {
                    return;
                }
                this.j.post(new a());
                return;
            }
            return;
        }
        View view3 = this.m;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.k;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        if (z) {
            this.j.setCreateIcon(false);
            this.j.g();
            this.j.getChildAt(0).setVisibility(8);
            this.j.setIconViewVisible(8);
        } else {
            this.j.setDefaultShowPane(Boolean.FALSE);
        }
        View view5 = this.l;
        if (view5 == null || !(view5.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || z) {
            return;
        }
        MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams) this.l.getLayoutParams(), 0);
    }
}
