package com.oplus.aiunit.vision;

import okhttp3.OkHttpClient;

/* loaded from: classes10.dex */
public class k3h {
    public static <T> T a(Class<T> cls) {
        f2b.o("RetrofitHelper", "getAiCommApi class = " + cls + " process=" + c0f.a());
        return (T) l3h.a().g().c(cls);
    }

    public static <T> T b(Class<T> cls) {
        f2b.o("RetrofitHelper", "getCommApi class = " + cls + " process=" + c0f.a());
        return zoh.INSTANCE.b(jf8.a()) ? (T) l3h.i().g().c(cls) : (T) l3h.h().g().c(cls);
    }

    public static <T> T c(Class<T> cls) {
        return (T) l3h.e().g().c(cls);
    }

    public static <T> T d(Class<T> cls) {
        return (T) l3h.d().g().c(cls);
    }

    public static OkHttpClient e() {
        f2b.o("RetrofitHelper", "getOkHttpClient process=" + c0f.a());
        return l3h.h().e();
    }

    public static <T> T f(Class<T> cls) {
        f2b.o("RetrofitHelper", "getWeatherApi class = " + cls + " process=" + c0f.a());
        return (T) l3h.f().g().c(cls);
    }

    public static <T> T g(Class<T> cls) {
        return (T) l3h.k().g().c(cls);
    }

    public static <T> T h(Class<T> cls, String str) {
        return (T) i3h.b(str).c(cls);
    }

    public static <T> T i(Class<T> cls) {
        f2b.o("RetrofitHelper", "getWeatherApi class = " + cls + " process=" + c0f.a());
        return (T) l3h.m().g().c(cls);
    }
}
