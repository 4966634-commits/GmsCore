package com.google.android.gms.internal.wear_companion;

import com.heytap.accessory.constant.FastPairConstants;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes3.dex */
final class zzjfn extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        String strZzj = zzjgwVar.zzj();
        try {
            return UUID.fromString(strZzj);
        } catch (IllegalArgumentException e) {
            throw new zzjba(zzjep.zzd(FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_SEEKER, strZzj, zzjgwVar, "Failed parsing '", "' as UUID; at path "), e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        UUID uuid = (UUID) obj;
        zzjgyVar.zzm(uuid == null ? null : uuid.toString());
    }
}
