package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzgfv {
    private final long zza;

    public zzgfv(long j) {
        this.zza = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzgfv) && this.zza == ((zzgfv) obj).zza;
    }

    public final int hashCode() {
        return Long.hashCode(this.zza);
    }

    public final String toString() {
        long j = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 46);
        sb.append("HeartbeatLostEvent(lastReceivedHeartbeatTime=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    public final long zza() {
        return this.zza;
    }
}
