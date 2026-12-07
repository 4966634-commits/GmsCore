package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;

/* loaded from: classes3.dex */
final class zzbcc extends zzbcj {
    private final String zza;
    private final ImmutableList zzb;

    public zzbcc(String str, ImmutableList immutableList) {
        this.zza = str;
        if (immutableList == null) {
            throw new NullPointerException("Null advertisers");
        }
        this.zzb = immutableList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbcj) {
            zzbcj zzbcjVar = (zzbcj) obj;
            if (this.zza.equals(zzbcjVar.zza()) && this.zzb.equals(zzbcjVar.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzb.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zzb.toString();
        int length = string.length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 40 + length + 1);
        sb.append("CapabilitySpec{capability=");
        sb.append(str);
        sb.append(", advertisers=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcj
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcj
    public final ImmutableList zzb() {
        return this.zzb;
    }
}
