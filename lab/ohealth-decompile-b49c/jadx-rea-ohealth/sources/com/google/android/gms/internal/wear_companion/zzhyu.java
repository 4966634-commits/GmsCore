package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhyu {
    private final String zza;
    private final zzbpu zzb;

    public zzhyu(String photoId, zzbpu photoByteArray) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoByteArray, "photoByteArray");
        this.zza = photoId;
        this.zzb = photoByteArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhyu)) {
            return false;
        }
        zzhyu zzhyuVar = (zzhyu) obj;
        return Intrinsics.areEqual(this.zza, zzhyuVar.zza) && Intrinsics.areEqual(this.zzb, zzhyuVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        zzbpu zzbpuVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 44 + String.valueOf(zzbpuVar).length() + 1);
        sb.append("WatchFacePhotoInfo(photoId=");
        sb.append(str);
        sb.append(", photoByteArray=");
        sb.append(zzbpuVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final zzbpu zzb() {
        return this.zzb;
    }
}
