package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzean implements zzeas {
    private final zzduf zza;

    public zzean(zzduf controllerInfo) {
        Intrinsics.checkNotNullParameter(controllerInfo, "controllerInfo");
        this.zza = controllerInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzean) && Intrinsics.areEqual(this.zza, ((zzean) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return zzdud.zzb(this.zza, "MetadataEvent(controllerInfo=", (byte) 30);
    }

    public final zzduf zza() {
        return this.zza;
    }
}
