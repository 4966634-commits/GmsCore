package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzbim {
    private final String zza;
    private final String zzb;

    public zzbim(String str, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.zza = str;
        this.zzb = path;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbim)) {
            return false;
        }
        zzbim zzbimVar = (zzbim) obj;
        return Intrinsics.areEqual(this.zza, zzbimVar.zza) && Intrinsics.areEqual(this.zzb, zzbimVar.zzb);
    }

    public final int hashCode() {
        String str = this.zza;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 28 + String.valueOf(str2).length() + 1);
        sb.append("RpcServiceKey(nodeId=");
        sb.append(str);
        sb.append(", path=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
