package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
public final class jds {
    public static final jds c = new jds();
    public final ConcurrentMap<Class<?>, yds<?>> b = new ConcurrentHashMap();
    public final jes a = new j8s();

    public static jds a() {
        return c;
    }

    public final <T> yds<T> b(Class<T> cls) {
        p4s.f(cls, "messageType");
        yds<T> ydsVarZza = (yds) this.b.get(cls);
        if (ydsVarZza == null) {
            ydsVarZza = this.a.zza(cls);
            p4s.f(cls, "messageType");
            p4s.f(ydsVarZza, "schema");
            yds<T> ydsVar = (yds) this.b.putIfAbsent(cls, ydsVarZza);
            if (ydsVar != null) {
                return ydsVar;
            }
        }
        return ydsVarZza;
    }

    public final <T> yds<T> c(T t) {
        return b(t.getClass());
    }
}
