package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfwe {
    private final zzbnn zza;
    private final zzbnn zzb;

    public zzfwe(zzbnn sendStats, zzbnn recvStats) {
        Intrinsics.checkNotNullParameter(sendStats, "sendStats");
        Intrinsics.checkNotNullParameter(recvStats, "recvStats");
        this.zza = sendStats;
        this.zzb = recvStats;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfwe)) {
            return false;
        }
        zzfwe zzfweVar = (zzfwe) obj;
        return Intrinsics.areEqual(this.zza, zzfweVar.zza) && Intrinsics.areEqual(this.zzb, zzfweVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzbnn zzbnnVar = this.zza;
        int length = zzbnnVar.toString().length();
        zzbnn zzbnnVar2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 32 + zzbnnVar2.toString().length() + 1);
        sb.append("NodeStats(sendStats=");
        sb.append(zzbnnVar);
        sb.append(", recvStats=");
        sb.append(zzbnnVar2);
        sb.append(")");
        return sb.toString();
    }

    public final zzbnn zza() {
        return this.zza;
    }

    public final zzbnn zzb() {
        return this.zzb;
    }
}
