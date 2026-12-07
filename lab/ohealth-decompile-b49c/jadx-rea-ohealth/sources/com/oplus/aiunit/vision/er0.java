package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;

/* loaded from: classes9.dex */
public abstract class er0 implements Comparable<er0> {
    public static final bn0<String> k = new bn0<>();
    public final long i;
    public final int j;

    public er0(long j) {
        this.i = j;
        this.j = Long.numberOfTrailingZeros(j);
    }

    public static final String c(long j) {
        int i = -1;
        while (j != 0 && (i = i + 1) < 63 && ((j >> i) & 1) == 0) {
        }
        if (i < 0) {
            return null;
        }
        bn0<String> bn0Var = k;
        if (i < bn0Var.j) {
            return bn0Var.get(i);
        }
        return null;
    }

    public static final long f(String str) {
        int i = 0;
        while (true) {
            bn0<String> bn0Var = k;
            if (i >= bn0Var.j) {
                return 0L;
            }
            if (bn0Var.get(i).compareTo(str) == 0) {
                return 1 << i;
            }
            i++;
        }
    }

    public static final long h(String str) {
        long jF = f(str);
        if (jF > 0) {
            return jF;
        }
        bn0<String> bn0Var = k;
        if (bn0Var.j < 64) {
            bn0Var.a(str);
            return 1 << (bn0Var.j - 1);
        }
        throw new GdxRuntimeException("Cannot register " + str + ", maximum registered attribute count reached.");
    }

    public boolean a(er0 er0Var) {
        return er0Var.hashCode() == hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof er0)) {
            return false;
        }
        er0 er0Var = (er0) obj;
        if (this.i != er0Var.i) {
            return false;
        }
        return a(er0Var);
    }

    public int hashCode() {
        return this.j * 7489;
    }

    public String toString() {
        return c(this.i);
    }
}
