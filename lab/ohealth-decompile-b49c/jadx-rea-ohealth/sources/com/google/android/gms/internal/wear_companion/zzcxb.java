package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcxb {
    private final long zza;
    private zzjom zzb;
    private zzjoj zzc;
    private zzjop zzd;
    private final zzcwz zze;
    private final zzcxa zzf;

    public zzcxb(long j, zzjom syncType, zzjoj syncStatus, zzjop syncVersion, zzcwz zzcwzVar, zzcxa zzcxaVar) {
        Intrinsics.checkNotNullParameter(syncType, "syncType");
        Intrinsics.checkNotNullParameter(syncStatus, "syncStatus");
        Intrinsics.checkNotNullParameter(syncVersion, "syncVersion");
        this.zza = j;
        this.zzb = syncType;
        this.zzc = syncStatus;
        this.zzd = syncVersion;
        this.zze = null;
        this.zzf = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcxb)) {
            return false;
        }
        zzcxb zzcxbVar = (zzcxb) obj;
        return this.zza == zzcxbVar.zza && this.zzb == zzcxbVar.zzb && this.zzc == zzcxbVar.zzc && this.zzd == zzcxbVar.zzd && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return ((((((Long.hashCode(this.zza) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode()) * 961;
    }

    public final String toString() {
        zzjom zzjomVar = this.zzb;
        zzjoj zzjojVar = this.zzc;
        zzjop zzjopVar = this.zzd;
        long j = this.zza;
        int length = String.valueOf(j).length();
        int length2 = String.valueOf(zzjomVar).length();
        StringBuilder sb = new StringBuilder(length + 32 + length2 + 13 + String.valueOf(zzjojVar).length() + 14 + String.valueOf(zzjopVar).length() + 48);
        sb.append("SyncInfo(startTimeMs=");
        sb.append(j);
        sb.append(", syncType=");
        sb.append(zzjomVar);
        sb.append(", syncStatus=");
        sb.append(zzjojVar);
        sb.append(", syncVersion=");
        sb.append(zzjopVar);
        sb.append(", contactsMetadata=");
        sb.append((Object) null);
        sb.append(", pairedWatchStatus=");
        sb.append((Object) null);
        sb.append(")");
        return sb.toString();
    }

    public final long zza() {
        return this.zza;
    }

    public final zzjom zzb() {
        return this.zzb;
    }

    public final void zzc(zzjom zzjomVar) {
        Intrinsics.checkNotNullParameter(zzjomVar, "<set-?>");
        this.zzb = zzjomVar;
    }

    public final zzjoj zzd() {
        return this.zzc;
    }

    public final void zze(zzjoj zzjojVar) {
        Intrinsics.checkNotNullParameter(zzjojVar, "<set-?>");
        this.zzc = zzjojVar;
    }

    public final zzjop zzf() {
        return this.zzd;
    }

    public final void zzg(zzjop zzjopVar) {
        Intrinsics.checkNotNullParameter(zzjopVar, "<set-?>");
        this.zzd = zzjopVar;
    }
}
