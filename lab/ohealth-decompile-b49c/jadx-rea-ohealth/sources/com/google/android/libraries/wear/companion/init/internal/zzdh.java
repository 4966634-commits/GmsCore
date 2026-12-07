package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.libraries.wear.companion.watch.impl.PairedWatchesBroadcastReceiver;

/* loaded from: classes4.dex */
final class zzdh implements com.google.android.libraries.wear.companion.watch.impl.zzf {
    private final zzbg zza;
    private final zzdh zzb = this;

    public zzdh(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        PairedWatchesBroadcastReceiver pairedWatchesBroadcastReceiver = (PairedWatchesBroadcastReceiver) obj;
        pairedWatchesBroadcastReceiver.zzb = (com.google.android.libraries.wear.companion.watch.impl.zzbr) this.zza.zzbt.zzb();
        pairedWatchesBroadcastReceiver.zzc = zzbmu.zzd(zzbmt.zzc());
    }
}
