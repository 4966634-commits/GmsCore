package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzedv {
    private final String zza;
    private final zzjhx zzb;
    private final String zzc;

    public zzedv(String identifier, zzjhx payload, String nameForLogging) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(nameForLogging, "nameForLogging");
        this.zza = identifier;
        this.zzb = payload;
        this.zzc = nameForLogging;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzedv)) {
            return false;
        }
        zzedv zzedvVar = (zzedv) obj;
        return Intrinsics.areEqual(this.zza, zzedvVar.zza) && Intrinsics.areEqual(this.zzb, zzedvVar.zzb) && Intrinsics.areEqual(this.zzc, zzedvVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        zzjhx zzjhxVar = this.zzb;
        int length2 = length + 35 + String.valueOf(zzjhxVar).length();
        String str2 = this.zzc;
        StringBuilder sb = new StringBuilder(length2 + 17 + str2.length() + 1);
        sb.append("AdaptiveAsset(identifier=");
        sb.append(str);
        sb.append(", payload=");
        sb.append(zzjhxVar);
        sb.append(", nameForLogging=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final zzjhx zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }
}
