package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class jcq implements cfq {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ ii5 d;

    public jcq(ii5 ii5Var, Activity activity, Bundle bundle, Bundle bundle2) {
        this.a = activity;
        this.b = bundle;
        this.c = bundle2;
        Objects.requireNonNull(ii5Var);
        this.d = ii5Var;
    }

    @Override // com.oplus.aiunit.vision.cfq
    public final void a(uta utaVar) {
        this.d.o().a(this.a, this.b, this.c);
    }

    @Override // com.oplus.aiunit.vision.cfq
    public final int zaa() {
        return 0;
    }
}
