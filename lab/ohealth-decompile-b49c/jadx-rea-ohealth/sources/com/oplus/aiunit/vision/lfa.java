package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class lfa {
    public static final AtomicLong d = new AtomicLong();
    public final String a;
    public final String b;
    public final long c;

    public lfa(String str, String str2, long j) {
        jse.t(str, "typeName");
        jse.e(!str.isEmpty(), "empty type");
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public static lfa a(Class<?> cls, String str) {
        return b(c(cls), str);
    }

    public static lfa b(String str, String str2) {
        return new lfa(str, str2, e());
    }

    public static String c(Class<?> cls) {
        String simpleName = ((Class) jse.t(cls, "type")).getSimpleName();
        return !simpleName.isEmpty() ? simpleName : cls.getName().substring(cls.getPackage().getName().length() + 1);
    }

    public static long e() {
        return d.incrementAndGet();
    }

    public long d() {
        return this.c;
    }

    public String f() {
        return this.a + "<" + this.c + ">";
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f());
        if (this.b != null) {
            sb.append(": (");
            sb.append(this.b);
            sb.append(')');
        }
        return sb.toString();
    }
}
