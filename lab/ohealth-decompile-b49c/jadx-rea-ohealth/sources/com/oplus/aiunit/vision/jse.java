package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class jse {
    public static void A(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalStateException(cql.c(str, Integer.valueOf(i)));
        }
    }

    public static void B(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalStateException(cql.c(str, Long.valueOf(j)));
        }
    }

    public static void C(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalStateException(cql.c(str, obj));
        }
    }

    public static void D(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalStateException(cql.c(str, obj, obj2));
        }
    }

    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return cql.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return cql.c("%s (%s) must be less than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    public static String b(int i, int i2, String str) {
        if (i < 0) {
            return cql.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return cql.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    public static String c(int i, int i2, int i3) {
        return (i < 0 || i > i3) ? b(i, i3, "start index") : (i2 < 0 || i2 > i3) ? b(i2, i3, "end index") : cql.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
    }

    public static void d(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void e(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void f(boolean z, String str, char c) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, Character.valueOf(c)));
        }
    }

    public static void g(boolean z, String str, char c, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, Character.valueOf(c), obj));
        }
    }

    public static void h(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, Integer.valueOf(i)));
        }
    }

    public static void i(boolean z, String str, int i, int i2) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    public static void j(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, Long.valueOf(j)));
        }
    }

    public static void k(boolean z, String str, long j, long j2) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, Long.valueOf(j), Long.valueOf(j2)));
        }
    }

    public static void l(boolean z, String str, long j, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, Long.valueOf(j), obj));
        }
    }

    public static void m(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, obj));
        }
    }

    public static void n(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, obj, obj2));
        }
    }

    public static void o(boolean z, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, obj, obj2, obj3, obj4));
        }
    }

    public static void p(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(cql.c(str, objArr));
        }
    }

    public static int q(int i, int i2) {
        return r(i, i2, "index");
    }

    public static int r(int i, int i2, String str) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(a(i, i2, str));
        }
        return i;
    }

    public static <T> T s(T t) {
        t.getClass();
        return t;
    }

    public static <T> T t(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static <T> T u(T t, String str, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(cql.c(str, obj));
    }

    public static int v(int i, int i2) {
        return w(i, i2, "index");
    }

    public static int w(int i, int i2, String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(b(i, i2, str));
        }
        return i;
    }

    public static void x(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException(c(i, i2, i3));
        }
    }

    public static void y(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void z(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }
}
