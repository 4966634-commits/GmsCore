package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzehq implements zzejo {
    public static final zzehp zza = new zzehp(null);
    private static final zzehq zzf = new zzehq(null, null, null, null);
    private final Boolean zzb;
    private final String zzc;
    private final String zzd;
    private final zzedv zze;

    public zzehq(Boolean bool, String str, String str2, zzedv zzedvVar) {
        this.zzb = bool;
        this.zzc = str;
        this.zzd = str2;
        this.zze = zzedvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzehq)) {
            return false;
        }
        zzehq zzehqVar = (zzehq) obj;
        return Intrinsics.areEqual(this.zzb, zzehqVar.zzb) && Intrinsics.areEqual(this.zzc, zzehqVar.zzc) && Intrinsics.areEqual(this.zzd, zzehqVar.zzd) && Intrinsics.areEqual(this.zze, zzehqVar.zze);
    }

    public final int hashCode() {
        Boolean bool = this.zzb;
        int iHashCode = bool == null ? 0 : bool.hashCode();
        String str = this.zzc;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i = iHashCode * 31;
        String str2 = this.zzd;
        int iHashCode3 = (((i + iHashCode2) * 31) + (str2 == null ? 0 : str2.hashCode())) * 31;
        zzedv zzedvVar = this.zze;
        return iHashCode3 + (zzedvVar != null ? zzedvVar.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.zzb;
        int length = String.valueOf(bool).length();
        String str = this.zzc;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzd;
        int length3 = String.valueOf(str2).length();
        zzedv zzedvVar = this.zze;
        StringBuilder sb = new StringBuilder(length + 41 + length2 + 9 + length3 + 14 + String.valueOf(zzedvVar).length() + 1);
        sb.append("CustomActionStateHolder(isEnabled=");
        sb.append(bool);
        sb.append(", name=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", displayIcon=");
        sb.append(zzedvVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejo
    public final Boolean zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejo
    public final String zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejo
    public final String zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejo
    public final Object zzd(Continuation continuation) {
        return this.zze;
    }

    public final zzedv zze() {
        return this.zze;
    }

    public final zzse zzf() {
        zzsd builder = zzse.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        Boolean bool = this.zzb;
        if (bool != null) {
            builder.zza(bool.booleanValue());
        }
        String value = this.zzc;
        if (value != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zzb(value);
        }
        String value2 = this.zzd;
        if (value2 != null) {
            Intrinsics.checkNotNullParameter(value2, "value");
            builder.zzc(value2);
        }
        zzedv zzedvVar = this.zze;
        if (zzedvVar != null) {
            String value3 = zzedvVar.zza();
            Intrinsics.checkNotNullParameter(value3, "value");
            builder.zzd(value3);
        }
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzse) zzjjoVarZzR;
    }
}
