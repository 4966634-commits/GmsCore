package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjgc extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        try {
            return Integer.valueOf(zzjgwVar.zzo());
        } catch (NumberFormatException e) {
            throw new zzjba(e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        if (((Number) obj) == null) {
            zzjgyVar.zzs();
        } else {
            zzjgyVar.zzq(r4.intValue());
        }
    }
}
