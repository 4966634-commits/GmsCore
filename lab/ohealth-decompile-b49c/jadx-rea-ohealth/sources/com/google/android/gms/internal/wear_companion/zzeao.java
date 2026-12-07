package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeao implements zzeas {
    private final zzduf zza;
    private final zzekh zzb;

    public zzeao(zzduf controllerInfo, zzekh notificationSet) {
        Intrinsics.checkNotNullParameter(controllerInfo, "controllerInfo");
        Intrinsics.checkNotNullParameter(notificationSet, "notificationSet");
        this.zza = controllerInfo;
        this.zzb = notificationSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeao)) {
            return false;
        }
        zzeao zzeaoVar = (zzeao) obj;
        return Intrinsics.areEqual(this.zza, zzeaoVar.zza) && Intrinsics.areEqual(this.zzb, zzeaoVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzduf zzdufVar = this.zza;
        int length = zzdufVar.toString().length();
        zzekh zzekhVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 51 + String.valueOf(zzekhVar).length() + 1);
        sb.append("NotificationEvent(controllerInfo=");
        sb.append(zzdufVar);
        sb.append(", notificationSet=");
        sb.append(zzekhVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzduf zza() {
        return this.zza;
    }

    public final zzekh zzb() {
        return this.zzb;
    }
}
