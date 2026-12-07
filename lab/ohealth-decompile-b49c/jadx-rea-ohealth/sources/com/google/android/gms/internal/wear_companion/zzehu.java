package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzehu implements zzejp {
    public static final zzeht zza = new zzeht(null);
    private static final zzehu zzj = new zzehu(null, null, null, null, null, null, null, null);
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final zzjiq zzf;
    private final String zzg;
    private final zzedv zzh;
    private final zztn zzi;

    public zzehu(String str, String str2, String str3, String str4, zzjiq zzjiqVar, String str5, zzedv zzedvVar, zztn zztnVar) {
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = zzjiqVar;
        this.zzg = str5;
        this.zzh = zzedvVar;
        this.zzi = zztnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzehu)) {
            return false;
        }
        zzehu zzehuVar = (zzehu) obj;
        return Intrinsics.areEqual(this.zzb, zzehuVar.zzb) && Intrinsics.areEqual(this.zzc, zzehuVar.zzc) && Intrinsics.areEqual(this.zzd, zzehuVar.zzd) && Intrinsics.areEqual(this.zze, zzehuVar.zze) && Intrinsics.areEqual(this.zzf, zzehuVar.zzf) && Intrinsics.areEqual(this.zzg, zzehuVar.zzg) && Intrinsics.areEqual(this.zzh, zzehuVar.zzh) && Intrinsics.areEqual(this.zzi, zzehuVar.zzi);
    }

    public final int hashCode() {
        String str = this.zzb;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzc;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode * 31;
        String str3 = this.zzd;
        int iHashCode3 = (((i + iHashCode2) * 31) + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zze;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zzjiq zzjiqVar = this.zzf;
        int iHashCode5 = (iHashCode4 + (zzjiqVar == null ? 0 : zzjiqVar.hashCode())) * 31;
        String str5 = this.zzg;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        zzedv zzedvVar = this.zzh;
        int iHashCode7 = (iHashCode6 + (zzedvVar == null ? 0 : zzedvVar.hashCode())) * 31;
        zztn zztnVar = this.zzi;
        return iHashCode7 + (zztnVar != null ? zztnVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zzc;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzd;
        int length3 = String.valueOf(str3).length();
        String str4 = this.zze;
        int length4 = String.valueOf(str4).length();
        zzjiq zzjiqVar = this.zzf;
        int length5 = String.valueOf(zzjiqVar).length();
        String str5 = this.zzg;
        int length6 = String.valueOf(str5).length();
        zzedv zzedvVar = this.zzh;
        int length7 = String.valueOf(zzedvVar).length();
        zztn zztnVar = this.zzi;
        StringBuilder sb = new StringBuilder(length + 42 + length2 + 14 + length3 + 9 + length4 + 11 + length5 + 11 + length6 + 10 + length7 + 14 + String.valueOf(zztnVar).length() + 1);
        sb.append("MediaMetadataStateHolder(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", artist=");
        sb.append(str4);
        sb.append(", duration=");
        sb.append(zzjiqVar);
        sb.append(", mediaUri=");
        sb.append(str5);
        sb.append(", artwork=");
        sb.append(zzedvVar);
        sb.append(", colorScheme=");
        sb.append(zztnVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final zzjiq zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final Object zzg(Continuation continuation) {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final Object zzh(Continuation continuation) {
        return this.zzi;
    }

    public final zzedv zzi() {
        return this.zzh;
    }

    public final zzsl zzj() {
        zzsk builder = zzsl.zza();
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
        String value3 = this.zzd;
        if (value3 != null) {
            Intrinsics.checkNotNullParameter(value3, "value");
            builder.zzc(value3);
        }
        String value4 = this.zze;
        if (value4 != null) {
            Intrinsics.checkNotNullParameter(value4, "value");
            builder.zzd(value4);
        }
        zzjiq value5 = this.zzf;
        if (value5 != null) {
            Intrinsics.checkNotNullParameter(value5, "value");
            builder.zze(value5);
        }
        String value6 = this.zzg;
        if (value6 != null) {
            Intrinsics.checkNotNullParameter(value6, "value");
            builder.zzh(value6);
        }
        zzedv zzedvVar = this.zzh;
        if (zzedvVar != null) {
            String value7 = zzedvVar.zza();
            Intrinsics.checkNotNullParameter(value7, "value");
            builder.zzf(value7);
        }
        zztn value8 = this.zzi;
        if (value8 != null) {
            Intrinsics.checkNotNullParameter(value8, "value");
            builder.zzg(value8);
        }
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzsl) zzjjoVarZzR;
    }
}
