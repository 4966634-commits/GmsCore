package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.libraries.wear.companion.init.boot.WearBootReceiver;

/* loaded from: classes4.dex */
final class zzin implements com.google.android.libraries.wear.companion.init.boot.zzc {
    private final zzhv zza;
    private final zzin zzb = this;

    public zzin(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        WearBootReceiver wearBootReceiver = (WearBootReceiver) obj;
        zzhv zzhvVar = this.zza;
        wearBootReceiver.zza = zzhvVar.zzw();
        wearBootReceiver.zzb = zzbmt.zzc();
        wearBootReceiver.zzc = (zzbpj) zzhvVar.zzaN.zzb();
    }
}
