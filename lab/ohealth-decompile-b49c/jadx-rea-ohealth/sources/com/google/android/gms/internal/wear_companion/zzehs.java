package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzehs {
    public static final zzehr zza = new zzehr(null);
    private static final zzehs zze = new zzehs(null, null, null);
    private final zzjmq zzb;
    private final zzjmq zzc;
    private final zzjmq zzd;

    public zzehs(zzjmq zzjmqVar, zzjmq zzjmqVar2, zzjmq zzjmqVar3) {
        this.zzb = zzjmqVar;
        this.zzc = zzjmqVar2;
        this.zzd = zzjmqVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzehs)) {
            return false;
        }
        zzehs zzehsVar = (zzehs) obj;
        return Intrinsics.areEqual(this.zzb, zzehsVar.zzb) && Intrinsics.areEqual(this.zzc, zzehsVar.zzc) && Intrinsics.areEqual(this.zzd, zzehsVar.zzd);
    }

    public final int hashCode() {
        zzjmq zzjmqVar = this.zzb;
        int iHashCode = zzjmqVar == null ? 0 : zzjmqVar.hashCode();
        zzjmq zzjmqVar2 = this.zzc;
        int iHashCode2 = zzjmqVar2 == null ? 0 : zzjmqVar2.hashCode();
        int i = iHashCode * 31;
        zzjmq zzjmqVar3 = this.zzd;
        return ((i + iHashCode2) * 31) + (zzjmqVar3 != null ? zzjmqVar3.hashCode() : 0);
    }

    public final String toString() {
        zzjmq zzjmqVar = this.zzb;
        int length = String.valueOf(zzjmqVar).length();
        zzjmq zzjmqVar2 = this.zzc;
        int length2 = String.valueOf(zzjmqVar2).length();
        zzjmq zzjmqVar3 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 91 + length2 + 31 + String.valueOf(zzjmqVar3).length() + 1);
        sb.append("LatestEventTimestampsStateHolder(playWhenReadyChangedTimestamp=");
        sb.append(zzjmqVar);
        sb.append(", isPlayingChangedTimestamp=");
        sb.append(zzjmqVar2);
        sb.append(", controllerConnectedTimestamp=");
        sb.append(zzjmqVar3);
        sb.append(")");
        return sb.toString();
    }

    public final zzjmq zza() {
        return this.zzb;
    }

    public final zzjmq zzb() {
        return this.zzc;
    }

    public final zzjmq zzc() {
        return this.zzd;
    }

    public final zzus zzd() {
        zzur builder = zzus.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        zzjmq value = this.zzb;
        if (value != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zza(value);
        }
        zzjmq value2 = this.zzc;
        if (value2 != null) {
            Intrinsics.checkNotNullParameter(value2, "value");
            builder.zzb(value2);
        }
        zzjmq value3 = this.zzd;
        if (value3 != null) {
            Intrinsics.checkNotNullParameter(value3, "value");
            builder.zzc(value3);
        }
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzus) zzjjoVarZzR;
    }
}
