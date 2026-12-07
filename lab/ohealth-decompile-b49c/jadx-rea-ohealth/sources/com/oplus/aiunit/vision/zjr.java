package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
public final class zjr {
    public static final zjr c = new zjr();
    public final ConcurrentMap b = new ConcurrentHashMap();
    public final jnr a = new nhr();

    public static zjr a() {
        return c;
    }

    public final dnr b(Class cls) {
        pdr.c(cls, "messageType");
        dnr dnrVar = (dnr) this.b.get(cls);
        if (dnrVar != null) {
            return dnrVar;
        }
        dnr dnrVarZza = this.a.zza(cls);
        pdr.c(cls, "messageType");
        dnr dnrVar2 = (dnr) this.b.putIfAbsent(cls, dnrVarZza);
        return dnrVar2 == null ? dnrVarZza : dnrVar2;
    }
}
