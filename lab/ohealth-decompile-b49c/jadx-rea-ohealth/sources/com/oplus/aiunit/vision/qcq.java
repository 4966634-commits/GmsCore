package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sz0;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class qcq implements sz0.a {
    public final /* synthetic */ uh8 a;

    public qcq(uh8 uh8Var) {
        Objects.requireNonNull(uh8Var);
        this.a = uh8Var;
    }

    @Override // com.oplus.aiunit.vision.sz0.a
    public final void a(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        uh8 uh8Var = this.a;
        uh8Var.g().sendMessage(uh8Var.g().obtainMessage(1, boolValueOf));
    }
}
