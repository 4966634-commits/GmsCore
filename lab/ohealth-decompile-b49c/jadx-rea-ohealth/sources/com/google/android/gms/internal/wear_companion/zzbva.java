package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbva {
    private final String zza;
    private final String zzb;
    private final boolean zzc;

    public zzbva(String node, String account, boolean z) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(account, "account");
        this.zza = node;
        this.zzb = account;
        this.zzc = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbva)) {
            return false;
        }
        zzbva zzbvaVar = (zzbva) obj;
        return Intrinsics.areEqual(this.zza, zzbvaVar.zza) && Intrinsics.areEqual(this.zzb, zzbvaVar.zzb) && this.zzc == zzbvaVar.zzc;
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + Boolean.hashCode(this.zzc);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        boolean z = this.zzc;
        StringBuilder sb = new StringBuilder(length + 28 + length2 + 22 + String.valueOf(z).length() + 1);
        sb.append("BackupHolder(node=");
        sb.append(str);
        sb.append(", account=");
        sb.append(str2);
        sb.append(", hasAvailableBackups=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zzc;
    }
}
