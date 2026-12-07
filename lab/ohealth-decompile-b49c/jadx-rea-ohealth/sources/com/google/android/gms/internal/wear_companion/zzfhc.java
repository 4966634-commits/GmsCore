package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfhc implements zzfiu {
    final /* synthetic */ zzfhd zza;

    public zzfhc(zzfhd zzfhdVar) {
        this.zza = zzfhdVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfiu
    public final void zza(int i) {
        OdsaLog.d("onPushTokenReady : " + i);
        zzfhd.zzj.zzbE(i);
        if (i == 1 || zzfhd.zzj.zzax() == null) {
            return;
        }
        OdsaLog.d("send pending INIT_RESPONSE");
        this.zza.zzc.obtainMessage(2, zzfhd.zzj.zzax()).sendToTarget();
        zzfhd.zzj.zzbJ(null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfiu
    public final void zzb() {
        OdsaLog.d("onPushTokenRefreshed");
        this.zza.zzb.sendEmptyMessage(23);
    }
}
