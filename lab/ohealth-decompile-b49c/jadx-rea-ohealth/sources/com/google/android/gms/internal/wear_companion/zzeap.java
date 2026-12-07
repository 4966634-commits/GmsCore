package com.google.android.gms.internal.wear_companion;

import com.heytap.accessory.constant.FastPairConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeap implements zzeas {
    private final zzduf zza;

    public zzeap(zzduf controllerInfo) {
        Intrinsics.checkNotNullParameter(controllerInfo, "controllerInfo");
        this.zza = controllerInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzeap) && Intrinsics.areEqual(this.zza, ((zzeap) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return zzdud.zzb(this.zza, "PlaybackStateEvent(controllerInfo=", FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_SEEKER);
    }

    public final zzduf zza() {
        return this.zza;
    }
}
