package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes3.dex */
final class zzjgq extends zzjbm {
    static final zzjbn zza = new zzjgp();
    private final zzjbm zzb;

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        Date date = (Date) this.zzb.zza(zzjgwVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        this.zzb.zzb(zzjgyVar, (Timestamp) obj);
    }
}
