package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public abstract class zzitg {
    private final int zza;
    private final zziqu zzb;

    public zzitg(zziqu zziquVar, int i) {
        if (zziquVar == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i >= 0) {
            this.zza = i;
            this.zzb = zziquVar;
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 15);
            sb.append("invalid index: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public abstract void zzb(zzith zzithVar, Object obj);

    public final int zzc() {
        return this.zza;
    }

    public final zziqu zzd() {
        return this.zzb;
    }

    public final void zze(zzith zzithVar, Object[] objArr) {
        if (this.zza > 0) {
            zzithVar.zze();
            return;
        }
        Object obj = objArr[0];
        if (obj != null) {
            zzb(zzithVar, obj);
        } else {
            zzithVar.zzf();
        }
    }
}
