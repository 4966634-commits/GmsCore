package com.oplus.aiunit.vision;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class xin<T> {
    public final int a;
    public final Comparator<? super T> b;
    public final T[] c;
    public int d;
    public T e;

    public xin(Comparator<? super T> comparator, int i) {
        this.b = (Comparator) jse.t(comparator, "comparator");
        this.a = i;
        jse.h(i >= 0, "k (%s) must be >= 0", i);
        jse.h(i <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i);
        this.c = (T[]) new Object[hda.b(i, 2)];
        this.d = 0;
        this.e = null;
    }

    public static <T> xin<T> a(int i, Comparator<? super T> comparator) {
        return new xin<>(comparator, i);
    }

    public void b(T t) {
        int i = this.a;
        if (i == 0) {
            return;
        }
        int i2 = this.d;
        if (i2 == 0) {
            this.c[0] = t;
            this.e = t;
            this.d = 1;
            return;
        }
        if (i2 < i) {
            T[] tArr = this.c;
            this.d = i2 + 1;
            tArr[i2] = t;
            if (this.b.compare(t, (Object) y2d.a(this.e)) > 0) {
                this.e = t;
                return;
            }
            return;
        }
        if (this.b.compare(t, (Object) y2d.a(this.e)) < 0) {
            T[] tArr2 = this.c;
            int i3 = this.d;
            int i4 = i3 + 1;
            this.d = i4;
            tArr2[i3] = t;
            if (i4 == this.a * 2) {
                g();
            }
        }
    }

    public void c(Iterator<? extends T> it) {
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public final int d(int i, int i2, int i3) {
        Object objA = y2d.a(this.c[i3]);
        T[] tArr = this.c;
        tArr[i3] = tArr[i2];
        int i4 = i;
        while (i < i2) {
            if (this.b.compare((Object) y2d.a(this.c[i]), objA) < 0) {
                e(i4, i);
                i4++;
            }
            i++;
        }
        T[] tArr2 = this.c;
        tArr2[i2] = tArr2[i4];
        tArr2[i4] = objA;
        return i4;
    }

    public final void e(int i, int i2) {
        T[] tArr = this.c;
        T t = tArr[i];
        tArr[i] = tArr[i2];
        tArr[i2] = t;
    }

    public List<T> f() {
        T[] tArr = this.c;
        Arrays.sort(tArr, 0, this.d, this.b);
        int i = this.d;
        int i2 = this.a;
        if (i > i2) {
            T[] tArr2 = this.c;
            Arrays.fill(tArr2, i2, tArr2.length, (Object) null);
            int i3 = this.a;
            this.d = i3;
            this.e = this.c[i3 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(tArr, this.d)));
    }

    public final void g() {
        int i = (this.a * 2) - 1;
        int iF = hda.f(i, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (iMax >= i) {
                break;
            }
            int iD = d(iMax, i, ((iMax + i) + 1) >>> 1);
            int i4 = this.a;
            if (iD <= i4) {
                if (iD >= i4) {
                    break;
                }
                iMax = Math.max(iD, iMax + 1);
                i3 = iD;
            } else {
                i = iD - 1;
            }
            i2++;
            if (i2 >= iF) {
                Arrays.sort(this.c, iMax, i + 1, this.b);
                break;
            }
        }
        this.d = this.a;
        this.e = (T) y2d.a(this.c[i3]);
        while (true) {
            i3++;
            if (i3 >= this.a) {
                return;
            }
            if (this.b.compare((Object) y2d.a(this.c[i3]), (Object) y2d.a(this.e)) > 0) {
                this.e = this.c[i3];
            }
        }
    }
}
