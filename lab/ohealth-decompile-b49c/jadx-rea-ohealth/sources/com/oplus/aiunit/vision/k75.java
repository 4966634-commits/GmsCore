package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes12.dex */
public final class k75 implements Comparable<k75> {
    public static final b l = new b();
    public static final long m;
    public static final long n;
    public static final long o;
    public final c i;
    public final long j;
    public volatile boolean k;

    public static class b extends c {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.k75.c
        public long a() {
            return System.nanoTime();
        }
    }

    public static abstract class c {
        public abstract long a();
    }

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        m = nanos;
        n = -nanos;
        o = TimeUnit.SECONDS.toNanos(1L);
    }

    public k75(c cVar, long j, boolean z) {
        this(cVar, cVar.a(), j, z);
    }

    public static k75 a(long j, TimeUnit timeUnit) {
        return c(j, timeUnit, l);
    }

    public static k75 c(long j, TimeUnit timeUnit, c cVar) {
        f(timeUnit, "units");
        return new k75(cVar, timeUnit.toNanos(j), true);
    }

    public static <T> T f(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static c j() {
        return l;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k75)) {
            return false;
        }
        k75 k75Var = (k75) obj;
        c cVar = this.i;
        if (cVar != null ? cVar == k75Var.i : k75Var.i == null) {
            return this.j == k75Var.j;
        }
        return false;
    }

    public final void h(k75 k75Var) {
        if (this.i == k75Var.i) {
            return;
        }
        throw new AssertionError("Tickers (" + this.i + " and " + k75Var.i + ") don't match. Custom Ticker should only be used in tests!");
    }

    public int hashCode() {
        return Arrays.asList(this.i, Long.valueOf(this.j)).hashCode();
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(k75 k75Var) {
        h(k75Var);
        long j = this.j - k75Var.j;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    public boolean k(k75 k75Var) {
        h(k75Var);
        return this.j - k75Var.j < 0;
    }

    public boolean l() {
        if (!this.k) {
            if (this.j - this.i.a() > 0) {
                return false;
            }
            this.k = true;
        }
        return true;
    }

    public k75 m(k75 k75Var) {
        h(k75Var);
        return k(k75Var) ? this : k75Var;
    }

    public long n(TimeUnit timeUnit) {
        long jA = this.i.a();
        if (!this.k && this.j - jA <= 0) {
            this.k = true;
        }
        return timeUnit.convert(this.j - jA, TimeUnit.NANOSECONDS);
    }

    public String toString() {
        long jN = n(TimeUnit.NANOSECONDS);
        long jAbs = Math.abs(jN);
        long j = o;
        long j2 = jAbs / j;
        long jAbs2 = Math.abs(jN) % j;
        StringBuilder sb = new StringBuilder();
        if (jN < 0) {
            sb.append(Soundex.SILENT_MARKER);
        }
        sb.append(j2);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        if (this.i != l) {
            sb.append(" (ticker=" + this.i + ")");
        }
        return sb.toString();
    }

    public k75(c cVar, long j, long j2, boolean z) {
        this.i = cVar;
        long jMin = Math.min(m, Math.max(n, j2));
        this.j = j + jMin;
        this.k = z && jMin <= 0;
    }
}
