package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgag {
    private final zzgab zza;
    private final long zzb;
    private final int zzc;

    public zzgag(zzgab appKey, long j, int i) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        this.zza = appKey;
        this.zzb = j;
        this.zzc = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgag)) {
            return false;
        }
        zzgag zzgagVar = (zzgag) obj;
        return Intrinsics.areEqual(this.zza, zzgagVar.zza) && this.zzb == zzgagVar.zzb && this.zzc == zzgagVar.zzc;
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + Long.hashCode(this.zzb)) * 31) + Integer.hashCode(this.zzc);
    }

    public final String toString() {
        zzgab zzgabVar = this.zza;
        int length = zzgabVar.toString().length();
        long j = this.zzb;
        int length2 = String.valueOf(j).length();
        int i = this.zzc;
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 12 + String.valueOf(i).length() + 1);
        sb.append("RecentlyNotifiedApp(appKey=");
        sb.append(zzgabVar);
        sb.append(", timestamp=");
        sb.append(j);
        sb.append(", frequency=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final zzgab zza() {
        return this.zza;
    }

    public final long zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }
}
