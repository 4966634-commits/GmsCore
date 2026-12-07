package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzebz {
    private final int zza;
    private final zzzs zzb;
    private final List zzc;
    private final zzebw zzd;

    public zzebz(int i, zzzs subscriptionRequest, List controllers, zzebw commandExecutionState) {
        Intrinsics.checkNotNullParameter(subscriptionRequest, "subscriptionRequest");
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        Intrinsics.checkNotNullParameter(commandExecutionState, "commandExecutionState");
        this.zza = i;
        this.zzb = subscriptionRequest;
        this.zzc = controllers;
        this.zzd = commandExecutionState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzebz)) {
            return false;
        }
        zzebz zzebzVar = (zzebz) obj;
        return this.zza == zzebzVar.zza && Intrinsics.areEqual(this.zzb, zzebzVar.zzb) && Intrinsics.areEqual(this.zzc, zzebzVar.zzc) && Intrinsics.areEqual(this.zzd, zzebzVar.zzd);
    }

    public final int hashCode() {
        return (((((Integer.hashCode(this.zza) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        zzzs zzzsVar = this.zzb;
        int length2 = String.valueOf(zzzsVar).length();
        List list = this.zzc;
        int length3 = String.valueOf(list).length();
        zzebw zzebwVar = this.zzd;
        StringBuilder sb = new StringBuilder(length + 56 + length2 + 14 + length3 + 24 + String.valueOf(zzebwVar).length() + 1);
        sb.append("MediaUpdateData(subscriptionIndex=");
        sb.append(i);
        sb.append(", subscriptionRequest=");
        sb.append(zzzsVar);
        sb.append(", controllers=");
        sb.append(list);
        sb.append(", commandExecutionState=");
        sb.append(zzebwVar);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final zzzs zzb() {
        return this.zzb;
    }

    public final List zzc() {
        return this.zzc;
    }

    public final zzebw zzd() {
        return this.zzd;
    }
}
