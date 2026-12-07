package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
final class zzow extends zzor {
    public zzow(ea1 ea1Var) {
        super(ea1Var);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzA(zzij zzijVar) {
        Status statusZza = zznn.zza(zzijVar.zza);
        zzbb zzbbVar = zzijVar.zzb;
        zzR(new zzas(statusZza, zzbbVar == null ? null : new zzaq(zzbbVar)));
    }
}
