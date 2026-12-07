package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzdbw;
import com.google.android.libraries.wear.companion.emergency.listener.CarrierChangedReceiver;

/* loaded from: classes4.dex */
final class zzbl implements com.google.android.libraries.wear.companion.emergency.listener.zzc {
    private final zzbg zza;
    private final zzbl zzb = this;

    public zzbl(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ((CarrierChangedReceiver) obj).zzb = (zzdbw) this.zza.zzfn.zzb();
    }
}
