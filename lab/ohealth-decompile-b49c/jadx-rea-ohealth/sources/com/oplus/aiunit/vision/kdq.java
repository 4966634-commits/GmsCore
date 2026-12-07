package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class kdq implements cfq {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ ii5 b;

    public kdq(ii5 ii5Var, Bundle bundle) {
        this.a = bundle;
        Objects.requireNonNull(ii5Var);
        this.b = ii5Var;
    }

    @Override // com.oplus.aiunit.vision.cfq
    public final void a(uta utaVar) {
        this.b.o().onCreate(this.a);
    }

    @Override // com.oplus.aiunit.vision.cfq
    public final int zaa() {
        return 1;
    }
}
