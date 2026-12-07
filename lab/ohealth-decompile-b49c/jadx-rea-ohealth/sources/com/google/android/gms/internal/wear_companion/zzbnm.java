package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes3.dex */
final class zzbnm {
    private long zza;
    private long zzb;

    public zzbnm() {
        this(0L, 0L, 3, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbnm)) {
            return false;
        }
        zzbnm zzbnmVar = (zzbnm) obj;
        return this.zza == zzbnmVar.zza && this.zzb == zzbnmVar.zzb;
    }

    public final int hashCode() {
        return (Long.hashCode(this.zza) * 31) + Long.hashCode(this.zzb);
    }

    public final String toString() {
        long j = this.zza;
        long j2 = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 19 + String.valueOf(j2).length() + 1);
        sb.append("Bucket(end=");
        sb.append(j);
        sb.append(", count=");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }

    public final long zza() {
        return this.zza;
    }

    public final void zzb(long j) {
        this.zza = j;
    }

    public final long zzc() {
        return this.zzb;
    }

    public final void zzd(long j) {
        this.zzb = j;
    }

    public /* synthetic */ zzbnm(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = 1 == (i & 1) ? 0L : j;
        this.zzb = 0L;
    }
}
