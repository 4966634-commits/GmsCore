package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Log;

/* loaded from: classes9.dex */
public class mre extends eh6 {
    public static final boolean n;
    public Rect a = new Rect();
    public Rect b = new Rect();
    public Rect c = new Rect();
    public Rect d = new Rect();
    public Rect e = new Rect();
    public Rect f = new Rect();
    public Rect g = new Rect();
    public Rect h = new Rect();
    public Rect i = new Rect();
    public int j = 0;
    public int k = 0;
    public boolean l = false;
    public boolean m = false;

    static {
        n = sd2.b || sd2.e("PopupMenuDomain", 3);
    }

    public void a() {
        Log.d("PopupMenuDomain", "mWindow = " + this.a + " mAnchor = " + this.b + " mAnchorOutsets = " + this.h + " mWindowBarriers = " + this.i + " mMainMenu = " + this.c + " mMainMenuRelocated = " + this.d + " mSubMenu = " + this.e + " mSubMenuAnchor = " + this.g + " mGlobalOffsetX = " + this.j + " mGlobalOffsetY = " + this.k);
    }

    public void b(Rect rect) {
        Rect rect2 = this.b;
        int i = rect2.left;
        Rect rect3 = this.h;
        rect.set(i - rect3.left, rect2.top - rect3.top, rect2.right + rect3.right, rect2.bottom + rect3.bottom);
    }

    public void c(Rect rect) {
        Rect rect2 = this.a;
        int i = rect2.left;
        Rect rect3 = this.i;
        rect.set(i + rect3.left, rect2.top + rect3.top, rect2.right - rect3.right, rect2.bottom - rect3.bottom);
        if (n) {
            Log.d("PopupMenuDomain", "PopupMenuDomain getAvailableRect mWindow.left " + this.a.left + " mWindowBarriers.left " + this.i.left + " mWindow.top " + this.a.top + " mWindowBarriers.top " + this.i.top + " mWindow.right " + this.a.right + " mWindowBarriers.right " + this.i.right + " mWindow.bottom " + this.a.bottom + " mWindowBarriers.bottom " + this.i.bottom);
        }
    }

    public int d() {
        Rect rect = this.a;
        int i = rect.bottom;
        Rect rect2 = this.i;
        return (i - rect2.bottom) - (rect.top + rect2.top);
    }

    public int e() {
        return this.m ? this.c.centerX() : Math.min(Math.max(this.b.centerX(), this.c.left), this.c.right);
    }

    public int f() {
        return this.m ? this.c.centerY() : this.c.centerY() > this.b.centerY() ? this.c.top : this.c.bottom;
    }

    public int g() {
        Rect rect = this.e;
        if (rect.left > this.c.left) {
            return 0;
        }
        return rect.width();
    }

    public int h() {
        return this.g.centerY() - this.e.top;
    }

    public void i() {
        this.a.setEmpty();
        this.b.setEmpty();
        this.c.setEmpty();
        this.e.setEmpty();
        this.f.setEmpty();
        this.h.setEmpty();
        this.i.setEmpty();
        this.d.setEmpty();
        this.g.setEmpty();
    }
}
