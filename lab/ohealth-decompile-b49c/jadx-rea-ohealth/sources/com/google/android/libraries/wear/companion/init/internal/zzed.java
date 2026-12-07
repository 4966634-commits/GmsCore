package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.libraries.wear.companion.init.boot.WearBootReceiver;

/* loaded from: classes4.dex */
final class zzed implements com.google.android.libraries.wear.companion.init.boot.zzc {
    private final zzbg zza;
    private final zzed zzb = this;

    public zzed(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        WearBootReceiver wearBootReceiver = (WearBootReceiver) obj;
        zzbg zzbgVar = this.zza;
        wearBootReceiver.zza = zzbgVar.zzf();
        wearBootReceiver.zzb = zzbmt.zzc();
        wearBootReceiver.zzc = (zzbpj) zzbgVar.zzx.zzb();
    }
}
