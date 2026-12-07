package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class zzcu extends zzjx {
    private final Object zza = new Object();
    private zzcv zzb;
    private zzby zzc;

    public final void zzb(zzcv zzcvVar) {
        zzby zzbyVar;
        synchronized (this.zza) {
            this.zzb = (zzcv) ise.l(zzcvVar);
            zzbyVar = this.zzc;
        }
        if (zzbyVar != null) {
            zzcvVar.zza(zzbyVar);
        }
    }

    @Override // com.google.android.gms.wearable.internal.zzjy
    public final void zzc(int i, int i2) {
        zzcv zzcvVar;
        zzby zzbyVar;
        synchronized (this.zza) {
            zzcvVar = this.zzb;
            zzbyVar = new zzby(i, i2);
            this.zzc = zzbyVar;
        }
        if (zzcvVar != null) {
            zzcvVar.zza(zzbyVar);
        }
    }
}
