package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class xhj<T> extends bn0<T> {
    public T[] m;
    public T[] n;
    public int o;

    public xhj(in0<T[]> in0Var) {
        super(in0Var);
    }

    @Override // com.oplus.aiunit.vision.bn0
    public void clear() {
        r();
        super.clear();
    }

    @Override // com.oplus.aiunit.vision.bn0
    public void f(int i, T t) {
        r();
        super.f(i, t);
    }

    @Override // com.oplus.aiunit.vision.bn0
    public boolean h(bn0<? extends T> bn0Var, boolean z) {
        r();
        return super.h(bn0Var, z);
    }

    @Override // com.oplus.aiunit.vision.bn0
    public T i(int i) {
        r();
        return (T) super.i(i);
    }

    @Override // com.oplus.aiunit.vision.bn0
    public boolean j(T t, boolean z) {
        r();
        return super.j(t, z);
    }

    @Override // com.oplus.aiunit.vision.bn0
    public void l(int i, T t) {
        r();
        super.l(i, t);
    }

    @Override // com.oplus.aiunit.vision.bn0
    public void m() {
        r();
        super.m();
    }

    public T[] p() {
        r();
        T[] tArr = this.i;
        this.m = tArr;
        this.o++;
        return tArr;
    }

    @Override // com.oplus.aiunit.vision.bn0
    public T pop() {
        r();
        return (T) super.pop();
    }

    public void q() {
        int iMax = Math.max(0, this.o - 1);
        this.o = iMax;
        T[] tArr = this.m;
        if (tArr == null) {
            return;
        }
        if (tArr != this.i && iMax == 0) {
            this.n = tArr;
            Arrays.fill(tArr, (Object) null);
        }
        this.m = null;
    }

    public final void r() {
        T[] tArr;
        T[] tArr2 = this.m;
        if (tArr2 == null || tArr2 != (tArr = this.i)) {
            return;
        }
        T[] tArr3 = this.n;
        if (tArr3 != null) {
            int length = tArr3.length;
            int i = this.j;
            if (length >= i) {
                System.arraycopy(tArr, 0, tArr3, 0, i);
                this.i = this.n;
                this.n = null;
                return;
            }
        }
        k(tArr.length);
    }

    @Override // com.oplus.aiunit.vision.bn0
    public void sort(Comparator<? super T> comparator) {
        r();
        super.sort(comparator);
    }
}
