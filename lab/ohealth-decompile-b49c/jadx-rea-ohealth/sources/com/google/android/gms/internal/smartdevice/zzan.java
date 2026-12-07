package com.google.android.gms.internal.smartdevice;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
final class zzan extends zzap {
    final /* synthetic */ ea1 zza;

    public zzan(zzaq zzaqVar, ea1 ea1Var) {
        this.zza = ea1Var;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzap, com.google.android.gms.internal.smartdevice.zzr
    public final void zza(Status status) {
        ((zzac) this.zza).setResult(status);
    }
}
