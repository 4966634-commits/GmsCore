package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzezn {
    private final long zza;
    private final int zzb;

    public zzezn(long j, int i) {
        this.zza = j;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzezn)) {
            return false;
        }
        zzezn zzeznVar = (zzezn) obj;
        return this.zza == zzeznVar.zza && this.zzb == zzeznVar.zzb;
    }

    public final int hashCode() {
        return (Long.hashCode(this.zza) * 31) + Integer.hashCode(this.zzb);
    }

    public final String toString() {
        long j = this.zza;
        int length = String.valueOf(j).length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 43 + String.valueOf(i).length() + 1);
        sb.append("IntervalData(intervalStartMs=");
        sb.append(j);
        sb.append(", updateCount=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final long zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }
}
