package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeam implements zzeas {
    private final zzduf zza;

    public zzeam(zzduf controllerInfo) {
        Intrinsics.checkNotNullParameter(controllerInfo, "controllerInfo");
        this.zza = controllerInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzeam) && Intrinsics.areEqual(this.zza, ((zzeam) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return zzdud.zzb(this.zza, "ExtrasEvent(controllerInfo=", (byte) 28);
    }

    public final zzduf zza() {
        return this.zza;
    }
}
