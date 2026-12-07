package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdlx {
    private final String zza;
    private final List zzb;
    private final int zzc;
    private final int zzd;

    public zzdlx(String peerId, List iccIdList, int i, int i2) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(iccIdList, "iccIdList");
        this.zza = peerId;
        this.zzb = iccIdList;
        this.zzc = i;
        this.zzd = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdlx)) {
            return false;
        }
        zzdlx zzdlxVar = (zzdlx) obj;
        return Intrinsics.areEqual(this.zza, zzdlxVar.zza) && Intrinsics.areEqual(this.zzb, zzdlxVar.zzb) && this.zzc == zzdlxVar.zzc && this.zzd == zzdlxVar.zzd;
    }

    public final int hashCode() {
        return (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + Integer.hashCode(this.zzc)) * 31) + Integer.hashCode(this.zzd);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        List list = this.zzb;
        int length2 = String.valueOf(list).length();
        int i = this.zzc;
        int length3 = String.valueOf(i).length();
        int i2 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 36 + length2 + 12 + length3 + 12 + String.valueOf(i2).length() + 1);
        sb.append("ConfigDescriptor(peerId=");
        sb.append(str);
        sb.append(", iccIdList=");
        sb.append(list);
        sb.append(", carriedId=");
        sb.append(i);
        sb.append(", slotIndex=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzd;
    }
}
