package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzt extends zza {
    final /* synthetic */ nlm zza;

    public zzt(zzz zzzVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzzVar);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzH(zzac zzacVar) {
        Status statusZza = zznn.zza(zzacVar.zza);
        zzx zzxVar = null;
        if (statusZza.isSuccess()) {
            zzqm zzqmVar = zzacVar.zzc;
            zzy zzyVarZza = zzqmVar == null ? null : zzy.zza(zzqmVar);
            List<zzaa> list = zzacVar.zzb;
            ise.m(list, "App list is required for successful results");
            com.google.android.gms.internal.wearable_oem.zzau zzauVarZzh = com.google.android.gms.internal.wearable_oem.zzax.zzh(list.size());
            for (zzaa zzaaVar : list) {
                String str = zzaaVar.zza;
                String str2 = zzaaVar.zzb;
                zzy zzyVarZza2 = zzy.zza(zzaaVar.zzc);
                String str3 = zzaaVar.zzd;
                String str4 = zzaaVar.zze;
                Float f = zzaaVar.zzf;
                zzae zzaeVar = zzaaVar.zzg;
                zzauVarZzh.zza(new zzw(str, str2, zzyVarZza2, str3, str4, f, zzaeVar == null ? null : new zzv(zzaeVar.zza, zzaeVar.zzb)));
            }
            zzxVar = new zzx(zzauVarZzh.zzb(), zzyVarZza);
        }
        kmm.b(statusZza, zzxVar, this.zza);
    }
}
