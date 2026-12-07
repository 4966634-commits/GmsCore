package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzdxq {
    private final zzekp zza;
    private final Integer zzb;

    public zzdxq(zzekp mediaControllerWrapper, Integer num) {
        Intrinsics.checkNotNullParameter(mediaControllerWrapper, "mediaControllerWrapper");
        this.zza = mediaControllerWrapper;
        this.zzb = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdxq)) {
            return false;
        }
        zzdxq zzdxqVar = (zzdxq) obj;
        return Intrinsics.areEqual(this.zza, zzdxqVar.zza) && Intrinsics.areEqual(this.zzb, zzdxqVar.zzb);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        Integer num = this.zzb;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        zzekp zzekpVar = this.zza;
        int length = String.valueOf(zzekpVar).length();
        Integer num = this.zzb;
        StringBuilder sb = new StringBuilder(length + 66 + String.valueOf(num).length() + 1);
        sb.append("MediaControllerWrapperItem(mediaControllerWrapper=");
        sb.append(zzekpVar);
        sb.append(", playbackState=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public final zzekp zza() {
        return this.zza;
    }

    public final Integer zzb() {
        return this.zzb;
    }
}
