package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
class zzor extends zza {
    private ea1 zza;

    public zzor(ea1 ea1Var) {
        this.zza = ea1Var;
    }

    public final void zzR(Object obj) {
        ea1 ea1Var = this.zza;
        if (ea1Var != null) {
            ea1Var.setResult(obj);
            this.zza = null;
        }
    }
}
