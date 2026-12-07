package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzcd {
    private final Object zza;
    private final int zzb;

    public zzcd(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzcd)) {
            return false;
        }
        zzcd zzcdVar = (zzcd) obj;
        return this.zza == zzcdVar.zza && this.zzb == zzcdVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
