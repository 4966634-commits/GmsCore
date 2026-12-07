package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes3.dex */
public final class acq extends dgq {
    public final ArraySet n;
    public final uh8 o;

    @VisibleForTesting
    public acq(vta vtaVar, uh8 uh8Var, com.google.android.gms.common.a aVar) {
        super(vtaVar, aVar);
        this.n = new ArraySet();
        this.o = uh8Var;
        this.i.B("ConnectionlessLifecycleHelper", this);
    }

    @MainThread
    public static void t(Activity activity, uh8 uh8Var, bg0 bg0Var) {
        vta vtaVarC = sta.c(activity);
        acq acqVar = (acq) vtaVarC.m("ConnectionlessLifecycleHelper", acq.class);
        if (acqVar == null) {
            acqVar = new acq(vtaVarC, uh8Var, com.google.android.gms.common.a.m());
        }
        ise.m(bg0Var, "ApiKey cannot be null");
        acqVar.n.add(bg0Var);
        uh8Var.q(acqVar);
    }

    @Override // com.oplus.aiunit.vision.sta
    public final void h() {
        super.h();
        v();
    }

    @Override // com.oplus.aiunit.vision.dgq, com.oplus.aiunit.vision.sta
    public final void j() {
        super.j();
        v();
    }

    @Override // com.oplus.aiunit.vision.dgq, com.oplus.aiunit.vision.sta
    public final void k() {
        super.k();
        this.o.r(this);
    }

    @Override // com.oplus.aiunit.vision.dgq
    public final void o(ConnectionResult connectionResult, int i) {
        this.o.B(connectionResult, i);
    }

    @Override // com.oplus.aiunit.vision.dgq
    public final void p() {
        this.o.t();
    }

    public final ArraySet u() {
        return this.n;
    }

    public final void v() {
        if (this.n.isEmpty()) {
            return;
        }
        this.o.q(this);
    }
}
