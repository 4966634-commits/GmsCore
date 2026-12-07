package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjfy extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        int iZzu = zzjgwVar.zzu();
        if (iZzu != zzjgx.zzi) {
            return iZzu == zzjgx.zzf ? Boolean.valueOf(Boolean.parseBoolean(zzjgwVar.zzj())) : Boolean.valueOf(zzjgwVar.zzk());
        }
        zzjgwVar.zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjgyVar.zzo((Boolean) obj);
    }
}
