package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class tho {
    public static final Boolean a = Boolean.valueOf(ml0.n());

    public static void a(String str, String str2) {
        f2b.c("VLog." + str, "[" + Thread.currentThread().getName() + "]" + str2);
    }

    public static void b(String str, String str2) {
        f2b.g("VLog." + str, "[" + Thread.currentThread().getName() + "]" + str2);
    }

    public static void c(String str, String str2, Throwable th) {
        f2b.g("VLog." + str, "[" + Thread.currentThread().getName() + "]" + str2);
    }

    public static void d(String str, String str2) {
        f2b.o("VLog." + str, "[" + Thread.currentThread().getName() + "]" + str2);
    }

    public static void e(String str, String str2) {
        f2b.v("VLog." + str, "[" + Thread.currentThread().getName() + "]" + str2);
    }

    public static void f(String str, String str2, Throwable th) {
        f2b.v("VLog." + str, "[" + Thread.currentThread().getName() + "]" + str2);
    }
}
