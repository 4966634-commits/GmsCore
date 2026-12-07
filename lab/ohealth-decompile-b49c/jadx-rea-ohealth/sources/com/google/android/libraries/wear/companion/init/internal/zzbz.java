package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzdbh;
import com.google.android.libraries.wear.companion.deviceusagemetrics.listener.DeviceUsageMetricsSyncWorker;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes4.dex */
final class zzbz implements com.google.android.libraries.wear.companion.deviceusagemetrics.listener.zzi {
    private final zzbg zza;
    private final zzbz zzb = this;

    public zzbz(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker = (DeviceUsageMetricsSyncWorker) obj;
        deviceUsageMetricsSyncWorker.zzb = zzbmq.zzc();
        deviceUsageMetricsSyncWorker.zzc = zzbmt.zzc();
        zzbg zzbgVar = this.zza;
        deviceUsageMetricsSyncWorker.zzd = zzbgVar.zzp();
        deviceUsageMetricsSyncWorker.zze = zzbgVar.zzo();
        deviceUsageMetricsSyncWorker.zzf = (WatchApi) zzbgVar.zzbt.zzb();
        deviceUsageMetricsSyncWorker.zzg = (zzdbh) zzbgVar.zzeG.zzb();
        deviceUsageMetricsSyncWorker.zzh = (zzbjj) zzbgVar.zzF.zzb();
        deviceUsageMetricsSyncWorker.zzi = (zzbjd) zzbgVar.zze.zzb();
        deviceUsageMetricsSyncWorker.zzj = zzbgVar.zzn();
    }
}
