package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes3.dex */
final class zzjey extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        zzjgwVar.zzc();
        while (zzjgwVar.zzg()) {
            try {
                arrayList.add(Integer.valueOf(zzjgwVar.zzo()));
            } catch (NumberFormatException e) {
                throw new zzjba(e);
            }
        }
        zzjgwVar.zzd();
        int size = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
        for (int i = 0; i < size; i++) {
            atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
        }
        return atomicIntegerArray;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjgyVar.zzh();
        int length = ((AtomicIntegerArray) obj).length();
        for (int i = 0; i < length; i++) {
            zzjgyVar.zzq(r5.get(i));
        }
        zzjgyVar.zzi();
    }
}
