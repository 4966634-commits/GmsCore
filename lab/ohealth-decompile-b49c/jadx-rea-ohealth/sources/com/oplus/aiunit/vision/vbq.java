package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class vbq implements ofd {
    public final /* synthetic */ ii5 a;

    public vbq(ii5 ii5Var) {
        Objects.requireNonNull(ii5Var);
        this.a = ii5Var;
    }

    @Override // com.oplus.aiunit.vision.ofd
    public final void a(uta utaVar) {
        ii5 ii5Var = this.a;
        ii5Var.p(utaVar);
        Iterator it = ii5Var.r().iterator();
        while (it.hasNext()) {
            ((cfq) it.next()).a(ii5Var.o());
        }
        ii5Var.r().clear();
        ii5Var.q(null);
    }
}
