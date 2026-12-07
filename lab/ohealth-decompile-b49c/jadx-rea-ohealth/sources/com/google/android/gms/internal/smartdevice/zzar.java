package com.google.android.gms.internal.smartdevice;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
final class zzar extends zzat {
    final /* synthetic */ ea1 zza;

    public zzar(zzau zzauVar, ea1 ea1Var) {
        this.zza = ea1Var;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzat, com.google.android.gms.internal.smartdevice.zzr
    public final void zza(Status status) {
        ((zzp) this.zza).setResult(status);
    }
}
