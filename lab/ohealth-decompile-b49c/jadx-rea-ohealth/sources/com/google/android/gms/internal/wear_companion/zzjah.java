package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
final class zzjah extends zzjbm {
    final /* synthetic */ zzjbm zza;

    public zzjah(zzjbm zzjbmVar) {
        this.zza = zzjbmVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        return new AtomicLong(((Number) this.zza.zza(zzjgwVar)).longValue());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        this.zza.zzb(zzjgyVar, Long.valueOf(((AtomicLong) obj).get()));
    }
}
