package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes9.dex */
public class oo0<T> {
    public final String a;
    public final Class<T> b;
    public final ro0 c;
    public rm7 d;

    public oo0(String str, Class<T> cls) {
        this(str, cls, (ro0) null);
    }

    public String toString() {
        return this.a + Consistents.SPLIT_DOS + this.b.getName();
    }

    public oo0(rm7 rm7Var, Class<T> cls) {
        this(rm7Var, cls, (ro0) null);
    }

    public oo0(String str, Class<T> cls, ro0<T> ro0Var) {
        this.a = str;
        this.b = cls;
        this.c = ro0Var;
    }

    public oo0(rm7 rm7Var, Class<T> cls, ro0<T> ro0Var) {
        this.a = rm7Var.j();
        this.d = rm7Var;
        this.b = cls;
        this.c = ro0Var;
    }
}
