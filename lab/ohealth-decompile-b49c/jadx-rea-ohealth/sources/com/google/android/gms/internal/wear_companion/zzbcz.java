package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbcz extends zzbee {
    private final long zzf;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zzbee) && this.zzf == ((zzbee) obj).zza();
    }

    public final int hashCode() {
        long j = this.zzf;
        return ((int) (j ^ (j >>> 32))) ^ 1000003;
    }

    public final String toString() {
        long j = this.zzf;
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 35);
        sb.append("GroupMembershipDataRow{groupRowId=");
        sb.append(j);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbee
    public final long zza() {
        return this.zzf;
    }
}
