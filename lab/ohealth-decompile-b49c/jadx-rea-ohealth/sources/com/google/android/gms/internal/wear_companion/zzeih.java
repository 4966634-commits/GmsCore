package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeih {
    public static final zzeig zza = new zzeig(null);
    private static final zzeih zze = new zzeih(null, null, null);
    private final String zzb;
    private final String zzc;
    private final Integer zzd;

    public zzeih(String str, String str2, Integer num) {
        this.zzb = str;
        this.zzc = str2;
        this.zzd = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeih)) {
            return false;
        }
        zzeih zzeihVar = (zzeih) obj;
        return Intrinsics.areEqual(this.zzb, zzeihVar.zzb) && Intrinsics.areEqual(this.zzc, zzeihVar.zzc) && Intrinsics.areEqual(this.zzd, zzeihVar.zzd);
    }

    public final int hashCode() {
        String str = this.zzb;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzc;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode * 31;
        Integer num = this.zzd;
        return ((i + iHashCode2) * 31) + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zzc;
        int length2 = String.valueOf(str2).length();
        Integer num = this.zzd;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 12 + String.valueOf(num).length() + 1);
        sb.append("SelectedMediaRouteStateHolder(routeId=");
        sb.append(str);
        sb.append(", routeName=");
        sb.append(str2);
        sb.append(", routeType=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zzc;
    }

    public final Integer zzc() {
        return this.zzd;
    }

    public final zzvw zzd() {
        zzvv builder = zzvw.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        String value = this.zzb;
        if (value != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zza(value);
        }
        String value2 = this.zzc;
        if (value2 != null) {
            Intrinsics.checkNotNullParameter(value2, "value");
            builder.zzb(value2);
        }
        Integer num = this.zzd;
        if (num != null) {
            builder.zzc(num.intValue());
        }
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzvw) zzjjoVarZzR;
    }
}
