package com.google.android.gms.internal.location;

import com.google.android.gms.location.LocationSettingsResult;
import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
final class zzcr extends zzr {
    final /* synthetic */ ea1 zza;

    public zzcr(ea1 ea1Var) {
        this.zza = ea1Var;
    }

    @Override // com.google.android.gms.internal.location.zzs
    public final void zzb(LocationSettingsResult locationSettingsResult) {
        this.zza.setResult(locationSettingsResult);
    }
}
