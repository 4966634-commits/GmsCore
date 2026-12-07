package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjae extends zzjbm {
    public zzjae(zzjal zzjalVar) {
        Objects.requireNonNull(zzjalVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() != zzjgx.zzi) {
            return Double.valueOf(zzjgwVar.zzm());
        }
        zzjgwVar.zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            zzjgyVar.zzs();
            return;
        }
        double dDoubleValue = number.doubleValue();
        zzjal.zza(dDoubleValue);
        zzjgyVar.zzp(dDoubleValue);
    }
}
