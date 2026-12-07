package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzhwh;
import com.google.android.libraries.wear.companion.timesync.impl.TimeSyncBroadcastReceiver;

/* loaded from: classes4.dex */
final class zzib implements com.google.android.libraries.wear.companion.timesync.impl.zzf {
    private final zzhv zza;
    private final zzib zzb = this;

    public zzib(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        TimeSyncBroadcastReceiver timeSyncBroadcastReceiver = (TimeSyncBroadcastReceiver) obj;
        timeSyncBroadcastReceiver.zza = (zzhwh) zzhvVar.zzfp.zzb();
        timeSyncBroadcastReceiver.zzc = zzhvVar.zzC();
        timeSyncBroadcastReceiver.zzb = zzbmt.zzc();
    }
}
