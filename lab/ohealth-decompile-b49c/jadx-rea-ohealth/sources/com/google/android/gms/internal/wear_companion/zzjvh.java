package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
final class zzjvh extends zzjvc {
    public zzjvh(itl itlVar) {
        super(itlVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtb
    public final void zza(Object obj) {
        long j;
        if (this.zzb.zze()) {
            return;
        }
        if (obj == null) {
            zzd(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        this.zza.onNext(obj);
        do {
            j = get();
            if (j == 0) {
                return;
            }
        } while (!compareAndSet(j, (-1) + j));
    }
}
