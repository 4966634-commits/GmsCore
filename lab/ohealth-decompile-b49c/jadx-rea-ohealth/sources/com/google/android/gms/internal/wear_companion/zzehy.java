package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzehy {
    public static final zzehx zza = new zzehx(null);
    private static final zzehy zzl = new zzehy(null, null, null, null, null, null, null, null, null, null);
    private final Boolean zzb;
    private final Boolean zzc;
    private final Boolean zzd;
    private final Boolean zze;
    private final Boolean zzf;
    private final Boolean zzg;
    private final Boolean zzh;
    private final Boolean zzi;
    private final Boolean zzj;
    private final Boolean zzk;

    public zzehy(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10) {
        this.zzb = bool;
        this.zzc = bool2;
        this.zzd = bool3;
        this.zze = bool4;
        this.zzf = bool5;
        this.zzg = bool6;
        this.zzh = bool7;
        this.zzi = bool8;
        this.zzj = bool9;
        this.zzk = bool10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzehy)) {
            return false;
        }
        zzehy zzehyVar = (zzehy) obj;
        return Intrinsics.areEqual(this.zzb, zzehyVar.zzb) && Intrinsics.areEqual(this.zzc, zzehyVar.zzc) && Intrinsics.areEqual(this.zzd, zzehyVar.zzd) && Intrinsics.areEqual(this.zze, zzehyVar.zze) && Intrinsics.areEqual(this.zzf, zzehyVar.zzf) && Intrinsics.areEqual(this.zzg, zzehyVar.zzg) && Intrinsics.areEqual(this.zzh, zzehyVar.zzh) && Intrinsics.areEqual(this.zzi, zzehyVar.zzi) && Intrinsics.areEqual(this.zzj, zzehyVar.zzj) && Intrinsics.areEqual(this.zzk, zzehyVar.zzk);
    }

    public final int hashCode() {
        Boolean bool = this.zzb;
        int iHashCode = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.zzc;
        int iHashCode2 = bool2 == null ? 0 : bool2.hashCode();
        int i = iHashCode * 31;
        Boolean bool3 = this.zzd;
        int iHashCode3 = (((i + iHashCode2) * 31) + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.zze;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.zzf;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.zzg;
        int iHashCode6 = (iHashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.zzh;
        int iHashCode7 = (iHashCode6 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.zzi;
        int iHashCode8 = (iHashCode7 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.zzj;
        int iHashCode9 = (iHashCode8 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.zzk;
        return iHashCode9 + (bool10 != null ? bool10.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.zzb;
        int length = String.valueOf(bool).length();
        Boolean bool2 = this.zzc;
        int length2 = String.valueOf(bool2).length();
        Boolean bool3 = this.zzd;
        int length3 = String.valueOf(bool3).length();
        Boolean bool4 = this.zze;
        int length4 = String.valueOf(bool4).length();
        Boolean bool5 = this.zzf;
        int length5 = String.valueOf(bool5).length();
        Boolean bool6 = this.zzg;
        int length6 = String.valueOf(bool6).length();
        Boolean bool7 = this.zzh;
        int length7 = String.valueOf(bool7).length();
        Boolean bool8 = this.zzi;
        int length8 = String.valueOf(bool8).length();
        Boolean bool9 = this.zzj;
        int length9 = String.valueOf(bool9).length();
        Boolean bool10 = this.zzk;
        StringBuilder sb = new StringBuilder(length + 77 + length2 + 34 + length3 + 25 + length4 + 30 + length5 + 21 + length6 + 19 + length7 + 22 + length8 + 26 + length9 + 29 + String.valueOf(bool10).length() + 1);
        sb.append("PlayerCommandsStateHolder(supportsPlayPause=");
        sb.append(bool);
        sb.append(", supportsSeekInCurrentMediaItem=");
        sb.append(bool2);
        sb.append(", supportsSeekToPreviousMediaItem=");
        sb.append(bool3);
        sb.append(", supportsSeekToPrevious=");
        sb.append(bool4);
        sb.append(", supportsSeekToNextMediaItem=");
        sb.append(bool5);
        sb.append(", supportsSeekToNext=");
        sb.append(bool6);
        sb.append(", supportsSeekBack=");
        sb.append(bool7);
        sb.append(", supportsSeekForward=");
        sb.append(bool8);
        sb.append(", supportsSetDeviceVolume=");
        sb.append(bool9);
        sb.append(", supportsAdjustDeviceVolume=");
        sb.append(bool10);
        sb.append(")");
        return sb.toString();
    }

    public final Boolean zza() {
        return this.zzb;
    }

    public final Boolean zzb() {
        return this.zzc;
    }

    public final Boolean zzc() {
        return this.zzd;
    }

    public final Boolean zzd() {
        return this.zze;
    }

    public final Boolean zze() {
        return this.zzf;
    }

    public final Boolean zzf() {
        return this.zzg;
    }

    public final Boolean zzg() {
        return this.zzh;
    }

    public final Boolean zzh() {
        return this.zzi;
    }

    public final Boolean zzi() {
        return this.zzj;
    }

    public final Boolean zzj() {
        return this.zzk;
    }

    public final zzso zzk() {
        zzsn builder = zzso.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        Boolean bool = this.zzb;
        if (bool != null) {
            builder.zza(bool.booleanValue());
        }
        Boolean bool2 = this.zzc;
        if (bool2 != null) {
            builder.zzb(bool2.booleanValue());
        }
        Boolean bool3 = this.zzd;
        if (bool3 != null) {
            builder.zzc(bool3.booleanValue());
        }
        Boolean bool4 = this.zze;
        if (bool4 != null) {
            builder.zzd(bool4.booleanValue());
        }
        Boolean bool5 = this.zzf;
        if (bool5 != null) {
            builder.zze(bool5.booleanValue());
        }
        Boolean bool6 = this.zzg;
        if (bool6 != null) {
            builder.zzf(bool6.booleanValue());
        }
        Boolean bool7 = this.zzh;
        if (bool7 != null) {
            builder.zzg(bool7.booleanValue());
        }
        Boolean bool8 = this.zzi;
        if (bool8 != null) {
            builder.zzh(bool8.booleanValue());
        }
        Boolean bool9 = this.zzj;
        if (bool9 != null) {
            builder.zzi(bool9.booleanValue());
        }
        Boolean bool10 = this.zzk;
        if (bool10 != null) {
            builder.zzj(bool10.booleanValue());
        }
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzso) zzjjoVarZzR;
    }
}
