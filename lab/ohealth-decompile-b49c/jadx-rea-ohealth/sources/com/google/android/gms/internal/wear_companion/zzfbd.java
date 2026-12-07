package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbd {
    public static final zzfbc zza = new zzfbc(null);
    private final int zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final zzaco zzf;

    public zzfbd(int i, String str, String packageName, String key, zzaco notification) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.zzb = i;
        this.zzc = str;
        this.zzd = packageName;
        this.zze = key;
        this.zzf = notification;
    }

    public static /* synthetic */ zzfbd zzh(zzfbd zzfbdVar, int i, String str, String str2, String str3, zzaco notification, int i2, Object obj) {
        int i3 = zzfbdVar.zzb;
        String str4 = zzfbdVar.zzc;
        String packageName = zzfbdVar.zzd;
        String key = zzfbdVar.zze;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(notification, "notification");
        return new zzfbd(i3, str4, packageName, key, notification);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfbd)) {
            return false;
        }
        zzfbd zzfbdVar = (zzfbd) obj;
        return this.zzb == zzfbdVar.zzb && Intrinsics.areEqual(this.zzc, zzfbdVar.zzc) && Intrinsics.areEqual(this.zzd, zzfbdVar.zzd) && Intrinsics.areEqual(this.zze, zzfbdVar.zze) && Intrinsics.areEqual(this.zzf, zzfbdVar.zzf);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.zzb) * 31;
        String str = this.zzc;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode()) * 31) + this.zzf.hashCode();
    }

    public final String toString() {
        int i = this.zzb;
        int length = String.valueOf(i).length();
        String str = this.zzc;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzd;
        int length3 = String.valueOf(str2).length();
        String str3 = this.zze;
        int length4 = String.valueOf(str3).length();
        zzaco zzacoVar = this.zzf;
        StringBuilder sb = new StringBuilder(length + 30 + length2 + 14 + length3 + 6 + length4 + 15 + String.valueOf(zzacoVar).length() + 1);
        sb.append("NotificationDataItem(id=");
        sb.append(i);
        sb.append(", tag=");
        sb.append(str);
        sb.append(", packageName=");
        sb.append(str2);
        sb.append(", key=");
        sb.append(str3);
        sb.append(", notification=");
        sb.append(zzacoVar);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zze;
    }

    public final zzaco zze() {
        return this.zzf;
    }

    public final String zzf(String phoneNodeId) {
        Intrinsics.checkNotNullParameter(phoneNodeId, "phoneNodeId");
        return zza.zzd(phoneNodeId, this.zzd, this.zzb, this.zzc, this.zze);
    }

    public final boolean zzg(zzfbd other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(this.zze, other.zze)) {
            return this.zzf.zze() == other.zzf.zze();
        }
        return false;
    }
}
