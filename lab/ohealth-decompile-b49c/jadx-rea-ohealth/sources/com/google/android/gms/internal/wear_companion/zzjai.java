package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes3.dex */
final class zzjai extends zzjbm {
    final /* synthetic */ zzjbm zza;

    public zzjai(zzjbm zzjbmVar) {
        this.zza = zzjbmVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        zzjgwVar.zzc();
        while (zzjgwVar.zzg()) {
            arrayList.add(Long.valueOf(((Number) this.zza.zza(zzjgwVar)).longValue()));
        }
        zzjgwVar.zzd();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i = 0; i < size; i++) {
            atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
        }
        return atomicLongArray;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        zzjgyVar.zzh();
        int length = atomicLongArray.length();
        for (int i = 0; i < length; i++) {
            this.zza.zzb(zzjgyVar, Long.valueOf(atomicLongArray.get(i)));
        }
        zzjgyVar.zzi();
    }
}
