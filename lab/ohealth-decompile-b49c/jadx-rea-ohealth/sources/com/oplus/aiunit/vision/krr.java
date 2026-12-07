package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class krr {
    public final krr a;
    public ssq b;
    public Map<String, ioq> c = new HashMap();
    public Map<String, Boolean> d = new HashMap();

    public krr(krr krrVar, ssq ssqVar) {
        this.a = krrVar;
        this.b = ssqVar;
    }

    public final ioq a(tkq tkqVar) {
        ioq ioqVarA = ioq.P;
        Iterator<Integer> itL = tkqVar.l();
        while (itL.hasNext()) {
            ioqVarA = this.b.a(this, tkqVar.d(itL.next().intValue()));
            if (ioqVarA instanceof nmq) {
                break;
            }
        }
        return ioqVarA;
    }

    public final ioq b(ioq ioqVar) {
        return this.b.a(this, ioqVar);
    }

    public final ioq c(String str) {
        while (!this.c.containsKey(str)) {
            this = this.a;
            if (this == null) {
                throw new IllegalArgumentException(String.format("%s is not defined", str));
            }
        }
        return this.c.get(str);
    }

    public final krr d() {
        return new krr(this, this.b);
    }

    public final void e(String str, ioq ioqVar) {
        if (this.d.containsKey(str)) {
            return;
        }
        if (ioqVar == null) {
            this.c.remove(str);
        } else {
            this.c.put(str, ioqVar);
        }
    }

    public final void f(String str, ioq ioqVar) {
        e(str, ioqVar);
        this.d.put(str, Boolean.TRUE);
    }

    public final boolean g(String str) {
        while (!this.c.containsKey(str)) {
            this = this.a;
            if (this == null) {
                return false;
            }
        }
        return true;
    }

    public final void h(String str, ioq ioqVar) {
        krr krrVar;
        while (!this.c.containsKey(str) && (krrVar = this.a) != null && krrVar.g(str)) {
            this = this.a;
        }
        if (this.d.containsKey(str)) {
            return;
        }
        if (ioqVar == null) {
            this.c.remove(str);
        } else {
            this.c.put(str, ioqVar);
        }
    }
}
