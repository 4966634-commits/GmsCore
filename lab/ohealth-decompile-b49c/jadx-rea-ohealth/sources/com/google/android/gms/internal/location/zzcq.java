package com.google.android.gms.internal.location;

import com.google.android.gms.location.LocationSettingsResult;
import com.oplus.aiunit.vision.h0b;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzcq extends zzr {
    final /* synthetic */ nlm zza;

    public zzcq(nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.internal.location.zzs
    public final void zzb(LocationSettingsResult locationSettingsResult) {
        kmm.b(locationSettingsResult.getStatus(), new h0b(locationSettingsResult), this.zza);
    }
}
