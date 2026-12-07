package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzhwh;
import com.google.android.libraries.wear.companion.timesync.impl.TimeSyncBroadcastReceiver;

/* loaded from: classes4.dex */
final class zzdp implements com.google.android.libraries.wear.companion.timesync.impl.zzf {
    private final zzbg zza;
    private final zzdp zzb = this;

    public zzdp(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbg zzbgVar = this.zza;
        TimeSyncBroadcastReceiver timeSyncBroadcastReceiver = (TimeSyncBroadcastReceiver) obj;
        timeSyncBroadcastReceiver.zza = (zzhwh) zzbgVar.zzbZ.zzb();
        timeSyncBroadcastReceiver.zzc = zzbgVar.zzb();
        timeSyncBroadcastReceiver.zzb = zzbmt.zzc();
    }
}
