package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzhxi;
import com.google.android.libraries.wear.companion.bondloss.receiver.AppProcessBondLossReceiver;

/* loaded from: classes4.dex */
final class zzo implements com.google.android.libraries.wear.companion.bondloss.receiver.zzb {
    private final zzbg zza;
    private final zzo zzb = this;

    public zzo(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        AppProcessBondLossReceiver appProcessBondLossReceiver = (AppProcessBondLossReceiver) obj;
        appProcessBondLossReceiver.zza = zzbmt.zzc();
        zzbg zzbgVar = this.zza;
        appProcessBondLossReceiver.zzb = (com.google.android.libraries.wear.companion.bondloss.zzb) zzbgVar.zzaB.zzb();
        appProcessBondLossReceiver.zzc = (zzhxi) zzbgVar.zzbt.zzb();
        appProcessBondLossReceiver.zzd = (zzbpj) zzbgVar.zzx.zzb();
    }
}
