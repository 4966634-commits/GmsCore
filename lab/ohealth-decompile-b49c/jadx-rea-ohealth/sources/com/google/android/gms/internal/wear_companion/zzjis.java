package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjis {
    private final Object zza;
    private final int zzb;

    public zzjis(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzjis)) {
            return false;
        }
        zzjis zzjisVar = (zzjis) obj;
        return this.zza == zzjisVar.zza && this.zzb == zzjisVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
