package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzezm {
    private final zzezn zza;
    private final zzezn zzb;
    private final zzezn zzc;
    private final zzezn zzd;

    public zzezm(zzezn intervalData1min, zzezn intervalData5min, zzezn intervalData15min, zzezn intervalData60min) {
        Intrinsics.checkNotNullParameter(intervalData1min, "intervalData1min");
        Intrinsics.checkNotNullParameter(intervalData5min, "intervalData5min");
        Intrinsics.checkNotNullParameter(intervalData15min, "intervalData15min");
        Intrinsics.checkNotNullParameter(intervalData60min, "intervalData60min");
        this.zza = intervalData1min;
        this.zzb = intervalData5min;
        this.zzc = intervalData15min;
        this.zzd = intervalData60min;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzezm)) {
            return false;
        }
        zzezm zzezmVar = (zzezm) obj;
        return Intrinsics.areEqual(this.zza, zzezmVar.zza) && Intrinsics.areEqual(this.zzb, zzezmVar.zzb) && Intrinsics.areEqual(this.zzc, zzezmVar.zzc) && Intrinsics.areEqual(this.zzd, zzezmVar.zzd);
    }

    public final int hashCode() {
        return (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        zzezn zzeznVar = this.zza;
        int length = zzeznVar.toString().length();
        zzezn zzeznVar2 = this.zzb;
        int length2 = zzeznVar2.toString().length();
        zzezn zzeznVar3 = this.zzc;
        int length3 = zzeznVar3.toString().length();
        zzezn zzeznVar4 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 20 + length3 + 20 + zzeznVar4.toString().length() + 1);
        sb.append("FrequencyData(intervalData1min=");
        sb.append(zzeznVar);
        sb.append(", intervalData5min=");
        sb.append(zzeznVar2);
        sb.append(", intervalData15min=");
        sb.append(zzeznVar3);
        sb.append(", intervalData60min=");
        sb.append(zzeznVar4);
        sb.append(")");
        return sb.toString();
    }

    public final zzezn zza() {
        return this.zza;
    }

    public final zzezn zzb() {
        return this.zzb;
    }

    public final zzezn zzc() {
        return this.zzc;
    }

    public final zzezn zzd() {
        return this.zzd;
    }
}
