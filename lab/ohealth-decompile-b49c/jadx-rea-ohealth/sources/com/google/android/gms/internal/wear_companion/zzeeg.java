package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeeg extends zzeeh {
    private final zzedv zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeeg(zzedv asset) {
        super(null);
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.zza = asset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzeeg) && Intrinsics.areEqual(this.zza, ((zzeeg) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzedv zzedvVar = this.zza;
        StringBuilder sb = new StringBuilder(zzedvVar.toString().length() + 17);
        sb.append("Succeeded(asset=");
        sb.append(zzedvVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzedv zza() {
        return this.zza;
    }
}
