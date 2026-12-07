package com.google.android.gms.internal.wear_companion;

import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes3.dex */
final class zzjgp implements zzjbn {
    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        if (zzjguVar.zza() == Timestamp.class) {
            return new zzjgq(zzjalVar.zzb(zzjgu.zzd(Date.class)), null);
        }
        return null;
    }
}
