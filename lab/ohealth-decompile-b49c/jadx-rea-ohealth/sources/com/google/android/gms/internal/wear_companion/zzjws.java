package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjws {
    final Object[] zza;
    Object[] zzb;
    int zzc;

    public zzjws(int i) {
        Object[] objArr = new Object[5];
        this.zza = objArr;
        this.zzb = objArr;
    }

    public final void zza(Object obj) {
        int i = this.zzc;
        if (i == 4) {
            Object[] objArr = new Object[5];
            this.zzb[4] = objArr;
            this.zzb = objArr;
            i = 0;
        }
        this.zzb[i] = obj;
        this.zzc = i + 1;
    }

    public final void zzb(zzjwr zzjwrVar) {
        Object obj;
        for (Object[] objArr = this.zza; objArr != null; objArr = objArr[4]) {
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (zzjwrVar.zza(obj)) {
                    return;
                }
            }
        }
    }
}
