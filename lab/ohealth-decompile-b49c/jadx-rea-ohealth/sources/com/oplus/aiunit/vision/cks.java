package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class cks {
    public final y93 a;
    public long b;

    public cks(y93 y93Var) {
        ise.l(y93Var);
        this.a = y93Var;
    }

    public final void a() {
        this.b = 0L;
    }

    public final boolean b(long j) {
        return this.b == 0 || this.a.elapsedRealtime() - this.b >= 3600000;
    }

    public final void c() {
        this.b = this.a.elapsedRealtime();
    }
}
