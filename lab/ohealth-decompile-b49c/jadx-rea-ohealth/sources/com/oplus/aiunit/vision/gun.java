package com.oplus.aiunit.vision;

import java.util.Set;

/* loaded from: classes9.dex */
public final class gun implements fun {
    public final Set<hx6> a;
    public final eun b;
    public final jun c;

    public gun(Set<hx6> set, eun eunVar, jun junVar) {
        this.a = set;
        this.b = eunVar;
        this.c = junVar;
    }

    @Override // com.oplus.aiunit.vision.fun
    public <T> bun<T> a(String str, Class<T> cls, hx6 hx6Var, ltn<T, byte[]> ltnVar) {
        if (this.a.contains(hx6Var)) {
            return new iun(this.b, str, hx6Var, ltnVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", hx6Var, this.a));
    }
}
