package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjee extends zzjbm {
    final /* synthetic */ zzjef zza;
    private final zzjbm zzb;
    private final zzjbm zzc;
    private final zzjdd zzd;

    public zzjee(zzjef zzjefVar, zzjbm zzjbmVar, zzjbm zzjbmVar2, zzjdd zzjddVar) {
        Objects.requireNonNull(zzjefVar);
        this.zza = zzjefVar;
        this.zzb = zzjbmVar;
        this.zzc = zzjbmVar2;
        this.zzd = zzjddVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        int iZzu = zzjgwVar.zzu();
        if (iZzu == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        Map map = (Map) this.zzd.zza();
        if (iZzu != zzjgx.zza) {
            zzjgwVar.zze();
            while (zzjgwVar.zzg()) {
                zzjcs.zza.zza(zzjgwVar);
                Object objZza = this.zzb.zza(zzjgwVar);
                if (map.put(objZza, this.zzc.zza(zzjgwVar)) != null) {
                    throw new zzjba("duplicate key: ".concat(String.valueOf(objZza)));
                }
            }
            zzjgwVar.zzf();
            return map;
        }
        zzjgwVar.zzc();
        while (zzjgwVar.zzg()) {
            zzjgwVar.zzc();
            Object objZza2 = this.zzb.zza(zzjgwVar);
            if (map.put(objZza2, this.zzc.zza(zzjgwVar)) != null) {
                throw new zzjba("duplicate key: ".concat(String.valueOf(objZza2)));
            }
            zzjgwVar.zzd();
        }
        zzjgwVar.zzd();
        return map;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        Map map = (Map) obj;
        if (map == null) {
            zzjgyVar.zzs();
            return;
        }
        zzjgyVar.zzj();
        for (Map.Entry entry : map.entrySet()) {
            zzjgyVar.zzl(String.valueOf(entry.getKey()));
            this.zzc.zzb(zzjgyVar, entry.getValue());
        }
        zzjgyVar.zzk();
    }
}
