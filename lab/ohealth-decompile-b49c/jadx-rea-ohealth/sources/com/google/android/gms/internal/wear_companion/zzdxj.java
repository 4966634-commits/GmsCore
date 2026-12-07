package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdxj extends zzdxk {
    private final zzdzu zza;
    private final zzdww zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdxj(zzdzu media, zzdww type) {
        super(null);
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(type, "type");
        this.zza = media;
        this.zzb = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdxj)) {
            return false;
        }
        zzdxj zzdxjVar = (zzdxj) obj;
        return Intrinsics.areEqual(this.zza, zzdxjVar.zza) && this.zzb == zzdxjVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzdzu zzdzuVar = this.zza;
        int length = String.valueOf(zzdzuVar).length();
        zzdww zzdwwVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(zzdwwVar).length() + 1);
        sb.append("SyncData(media=");
        sb.append(zzdzuVar);
        sb.append(", type=");
        sb.append(zzdwwVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzdzu zza() {
        return this.zza;
    }

    public final zzdww zzb() {
        return this.zzb;
    }
}
