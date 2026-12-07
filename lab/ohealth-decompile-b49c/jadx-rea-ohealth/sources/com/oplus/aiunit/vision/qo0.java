package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ro0;

/* loaded from: classes9.dex */
public abstract class qo0<T, P extends ro0<T>> {
    public um7 a;

    public qo0(um7 um7Var) {
        this.a = um7Var;
    }

    public abstract bn0<oo0> a(String str, rm7 rm7Var, P p);

    public rm7 b(String str) {
        return this.a.resolve(str);
    }
}
