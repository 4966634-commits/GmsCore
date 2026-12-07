package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class mjr {
    public xjr a;
    public Integer b;
    public jus c;

    public final mjr a(Integer num) {
        this.b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final mjr b(jus jusVar) {
        this.c = jusVar;
        return this;
    }

    public final mjr c(xjr xjrVar) {
        this.a = xjrVar;
        return this;
    }

    public final ekr e() {
        return new ekr(this, null);
    }
}
