package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeif implements zzejr {
    public static final zzeie zza = new zzeie(null);
    private static final zzeif zze = new zzeif(null, null, null);
    private final Boolean zzb;
    private final Boolean zzc;
    private final zzehu zzd;

    public zzeif(Boolean bool, Boolean bool2, zzehu zzehuVar) {
        this.zzb = bool;
        this.zzc = bool2;
        this.zzd = zzehuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeif)) {
            return false;
        }
        zzeif zzeifVar = (zzeif) obj;
        return Intrinsics.areEqual(this.zzb, zzeifVar.zzb) && Intrinsics.areEqual(this.zzc, zzeifVar.zzc) && Intrinsics.areEqual(this.zzd, zzeifVar.zzd);
    }

    public final int hashCode() {
        Boolean bool = this.zzb;
        int iHashCode = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.zzc;
        int iHashCode2 = bool2 == null ? 0 : bool2.hashCode();
        int i = iHashCode * 31;
        zzehu zzehuVar = this.zzd;
        return ((i + iHashCode2) * 31) + (zzehuVar != null ? zzehuVar.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.zzb;
        int length = String.valueOf(bool).length();
        Boolean bool2 = this.zzc;
        int length2 = String.valueOf(bool2).length();
        zzehu zzehuVar = this.zzd;
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 16 + String.valueOf(zzehuVar).length() + 1);
        sb.append("QueueItemStateHolder(isSeekable=");
        sb.append(bool);
        sb.append(", isPlaceholder=");
        sb.append(bool2);
        sb.append(", mediaMetadata=");
        sb.append(zzehuVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejr
    public final Boolean zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejr
    public final Boolean zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejr
    public final /* synthetic */ zzejp zzc() {
        return this.zzd;
    }

    public final zzehu zzd() {
        return this.zzd;
    }

    public final zzsu zze() {
        zzst builder = zzsu.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        Boolean bool = this.zzb;
        if (bool != null) {
            builder.zza(bool.booleanValue());
        }
        Boolean bool2 = this.zzc;
        if (bool2 != null) {
            builder.zzb(bool2.booleanValue());
        }
        zzehu zzehuVar = this.zzd;
        if (zzehuVar != null) {
            zzsl value = zzehuVar.zzj();
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zzc(value);
        }
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzsu) zzjjoVarZzR;
    }
}
