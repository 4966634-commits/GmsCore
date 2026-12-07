package com.oplus.aiunit.vision;

import android.R;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public final class al6 implements bl6 {
    public final String i;
    public final SparseIntArray j;
    public final bl6 k;
    public int l;
    public int m;
    public boolean n;
    public int o;
    public int p;

    public al6(String str, @NonNull bl6 bl6Var) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.j = sparseIntArray;
        this.l = 0;
        this.m = 0;
        this.n = true;
        this.o = 0;
        this.p = 0;
        this.i = str;
        this.k = bl6Var;
        sparseIntArray.put(R.attr.state_focused, 2);
        sparseIntArray.put(R.attr.state_hovered, 4);
        sparseIntArray.put(1, 1);
        sparseIntArray.put(R.attr.state_selected, 8);
        sparseIntArray.put(R.attr.state_pressed, 16);
        sparseIntArray.put(R.attr.state_enabled, 32);
    }

    public void A() {
        this.l = 1;
        w(1, false);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void a() {
        this.l = 0;
        w(1, true);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void b() {
        w(R.attr.state_focused, false);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void c() {
        w(R.attr.state_hovered, true);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void d(int i, boolean z, boolean z2, boolean z3) {
        if (z) {
            this.p = this.j.get(i) | this.p;
        } else {
            this.p = (~this.j.get(i)) & this.p;
        }
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void e(int i) {
        this.k.e(i);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void f() {
        this.l = 0;
        w(1, false);
    }

    public final void g(int[] iArr, int i) {
        int length = iArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            if (iArr[i2] == i) {
                z = true;
                break;
            }
            i2++;
        }
        if (!(z && (this.o & this.j.get(i)) == 0) && (z || (this.o & this.j.get(i)) == 0)) {
            return;
        }
        w(i, z);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void h() {
        w(R.attr.state_hovered, false);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void i() {
        w(R.attr.state_focused, true);
    }

    public String j(int i) {
        switch (i) {
            case 1:
                return "touch entered #" + l();
            case R.attr.state_focused:
                return "focused";
            case R.attr.state_enabled:
                return "enabled";
            case R.attr.state_selected:
                return "selected";
            case R.attr.state_pressed:
                return "pressed";
            case R.attr.state_hovered:
                return "hovered";
            default:
                return "Unknown";
        }
    }

    public int k() {
        return this.l;
    }

    public final String l() {
        int i = this.l;
        return i != 0 ? i != 1 ? "Unknown" : "selected" : "pressed";
    }

    public boolean m() {
        return this.n;
    }

    public boolean n() {
        return (this.j.get(R.attr.state_enabled) & this.o) != 0;
    }

    public boolean o() {
        return (this.j.get(R.attr.state_focused) & this.o) != 0;
    }

    public boolean p() {
        return (this.j.get(R.attr.state_hovered) & this.o) != 0;
    }

    public boolean q(int i) {
        return (this.m & i) == 0;
    }

    public boolean r() {
        return (this.j.get(R.attr.state_pressed) & this.o) != 0;
    }

    public boolean s() {
        return (this.j.get(R.attr.state_selected) & this.o) != 0;
    }

    public boolean t(int i) {
        return (this.j.get(i) & this.p) != 0;
    }

    public boolean u() {
        return true;
    }

    public boolean v() {
        return (this.j.get(1) & this.o) != 0;
    }

    public final void w(int i, boolean z) {
        if (((this.o & this.j.get(i)) != 0 && z) || ((this.o & this.j.get(i)) == 0 && !z)) {
            sd2.d(this.i, "state " + j(i) + " not changed: " + z);
            if (i != 1) {
                return;
            }
        }
        boolean z2 = (this.o & this.j.get(i)) != 0;
        int i2 = this.o;
        int i3 = this.j.get(i);
        this.o = z ? i2 | i3 : i2 & (~i3);
        e(i);
        sd2.a(this.i, "state " + j(i) + " changed from " + z2 + " to " + z);
    }

    public void x(int[] iArr) {
        if (q(32)) {
            g(iArr, R.attr.state_enabled);
        }
        if (q(2)) {
            g(iArr, R.attr.state_focused);
        }
        if (q(4)) {
            g(iArr, R.attr.state_hovered);
        }
        if (q(8)) {
            g(iArr, R.attr.state_selected);
        }
        if (q(16)) {
            g(iArr, R.attr.state_pressed);
        }
    }

    public void y(boolean z) {
        this.n = z;
    }

    public void z() {
        this.l = 1;
        w(1, true);
    }
}
