package com.oplus.aiunit.vision;

import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class gr0 implements Iterable<er0>, Comparator<er0>, Comparable<gr0> {
    public long i;
    public final bn0<er0> j = new bn0<>();
    public boolean k = true;

    public int a() {
        m();
        int i = this.j.j;
        long jHashCode = this.i + 71;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 7) & 65535;
            jHashCode += this.i * this.j.get(i3).hashCode() * i2;
        }
        return (int) ((jHashCode >> 32) ^ jHashCode);
    }

    @Override // java.util.Comparator
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compare(er0 er0Var, er0 er0Var2) {
        return (int) (er0Var.i - er0Var2.i);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (!(obj instanceof gr0)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return k((gr0) obj, true);
    }

    @Override // java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(gr0 gr0Var) {
        if (gr0Var == this) {
            return 0;
        }
        long j = this.i;
        long j2 = gr0Var.i;
        if (j != j2) {
            return j < j2 ? -1 : 1;
        }
        m();
        gr0Var.m();
        int i = 0;
        while (true) {
            bn0<er0> bn0Var = this.j;
            if (i >= bn0Var.j) {
                return 0;
            }
            int iCompareTo = bn0Var.get(i).compareTo(gr0Var.j.get(i));
            if (iCompareTo != 0) {
                if (iCompareTo < 0) {
                    return -1;
                }
                return iCompareTo > 0 ? 1 : 0;
            }
            i++;
        }
    }

    public final void h(long j) {
        this.i = j | this.i;
    }

    public int hashCode() {
        return a();
    }

    public final boolean i(long j) {
        return j != 0 && (this.i & j) == j;
    }

    @Override // java.lang.Iterable
    public final Iterator<er0> iterator() {
        return this.j.iterator();
    }

    public int j(long j) {
        if (!i(j)) {
            return -1;
        }
        int i = 0;
        while (true) {
            bn0<er0> bn0Var = this.j;
            if (i >= bn0Var.j) {
                return -1;
            }
            if (bn0Var.get(i).i == j) {
                return i;
            }
            i++;
        }
    }

    public final boolean k(gr0 gr0Var, boolean z) {
        if (gr0Var == this) {
            return true;
        }
        if (gr0Var == null || this.i != gr0Var.i) {
            return false;
        }
        if (!z) {
            return true;
        }
        m();
        gr0Var.m();
        int i = 0;
        while (true) {
            bn0<er0> bn0Var = this.j;
            if (i >= bn0Var.j) {
                return true;
            }
            if (!bn0Var.get(i).a(gr0Var.j.get(i))) {
                return false;
            }
            i++;
        }
    }

    public final void l(er0 er0Var) {
        int iJ = j(er0Var.i);
        if (iJ < 0) {
            h(er0Var.i);
            this.j.a(er0Var);
            this.k = false;
        } else {
            this.j.l(iJ, er0Var);
        }
        m();
    }

    public final void m() {
        if (this.k) {
            return;
        }
        this.j.sort(this);
        this.k = true;
    }
}
