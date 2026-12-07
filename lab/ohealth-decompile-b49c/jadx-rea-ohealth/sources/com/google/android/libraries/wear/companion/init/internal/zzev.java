package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzdbw;
import com.google.android.libraries.wear.companion.emergency.listener.CarrierChangedReceiver;

/* loaded from: classes4.dex */
final class zzev implements com.google.android.libraries.wear.companion.emergency.listener.zzc {
    private final zzhv zza;
    private final zzev zzb = this;

    public zzev(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ((CarrierChangedReceiver) obj).zzb = (zzdbw) this.zza.zzdH.zzb();
    }
}
