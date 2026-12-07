package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
final class zzjfe extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        String strZzj = zzjgwVar.zzj();
        try {
            return zzjdc.zza(strZzj);
        } catch (NumberFormatException e) {
            throw new zzjba(zzjep.zzd((byte) 41, strZzj, zzjgwVar, "Failed parsing '", "' as BigDecimal; at path "), e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjgyVar.zzr((BigDecimal) obj);
    }
}
