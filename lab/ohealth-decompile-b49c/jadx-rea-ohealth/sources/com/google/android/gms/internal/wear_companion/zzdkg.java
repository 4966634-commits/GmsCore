package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdkg extends zzdkr {
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdkg(String iccid) {
        super(null);
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        this.zza = iccid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdkg) && Intrinsics.areEqual(this.zza, ((zzdkg) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25);
        sb.append("DownloadedProfile(iccid=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
