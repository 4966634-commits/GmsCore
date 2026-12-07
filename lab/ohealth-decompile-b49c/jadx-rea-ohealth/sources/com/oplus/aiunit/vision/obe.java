package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class obe {
    public static final l5a a;

    static {
        Object obj;
        Class<?> cls;
        l5a l5aVar;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th) {
            obj = th;
            cls = null;
        }
        if (cls != null) {
            try {
                l5aVar = (l5a) cls.asSubclass(l5a.class).getConstructor(sjm.class).newInstance(l5a.a);
            } catch (Throwable th2) {
                obj = th2;
            }
        } else {
            l5aVar = null;
        }
        if (l5aVar != null) {
            a = l5aVar;
        } else {
            a = new l5a(l5a.a);
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, obe.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(sjm sjmVar) {
        a.a(sjmVar);
    }

    public static sjm b(String str, long j) {
        return a.b(str, j);
    }

    public static void c(String str, sjm sjmVar) {
        a.c(str, sjmVar);
    }

    public static void d(wua wuaVar) {
        a.d(wuaVar);
    }

    public static wua e() {
        return a.e();
    }

    public static void f() {
        a.g();
    }

    public static llm g(String str) {
        a.f(str);
        return llm.i;
    }
}
