package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
abstract class zzjvi extends zzjvc {
    public zzjvi(itl itlVar) {
        super(itlVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtb
    public final void zza(Object obj) {
        if (this.zzb.zze()) {
            return;
        }
        if (obj == null) {
            zzd(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else if (get() == 0) {
            zzi();
        } else {
            this.zza.onNext(obj);
            zzjwu.zzc(this, 1L);
        }
    }

    public abstract void zzi();
}
