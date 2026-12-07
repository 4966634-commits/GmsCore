package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjez extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        try {
            return Long.valueOf(zzjgwVar.zzn());
        } catch (NumberFormatException e) {
            throw new zzjba(e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            zzjgyVar.zzs();
        } else {
            zzjgyVar.zzq(number.longValue());
        }
    }
}
