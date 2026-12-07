package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.libraries.wear.companion.watch.impl.PairedWatchesBroadcastReceiver;

/* loaded from: classes4.dex */
final class zzgj implements com.google.android.libraries.wear.companion.watch.impl.zzf {
    private final zzhv zza;
    private final zzgj zzb = this;

    public zzgj(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        PairedWatchesBroadcastReceiver pairedWatchesBroadcastReceiver = (PairedWatchesBroadcastReceiver) obj;
        pairedWatchesBroadcastReceiver.zzb = (com.google.android.libraries.wear.companion.watch.impl.zzbr) this.zza.zzcM.zzb();
        pairedWatchesBroadcastReceiver.zzc = zzbmu.zzd(zzbmt.zzc());
    }
}
