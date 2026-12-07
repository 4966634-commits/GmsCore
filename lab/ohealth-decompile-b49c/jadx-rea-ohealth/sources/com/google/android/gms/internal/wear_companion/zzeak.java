package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeak implements zzeas {
    private final zzduf zza;

    public zzeak(zzduf controllerInfo) {
        Intrinsics.checkNotNullParameter(controllerInfo, "controllerInfo");
        this.zza = controllerInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzeak) && Intrinsics.areEqual(this.zza, ((zzeak) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return zzdud.zzb(this.zza, "ControllerEvent(controllerInfo=", (byte) 32);
    }

    public final zzduf zza() {
        return this.zza;
    }
}
