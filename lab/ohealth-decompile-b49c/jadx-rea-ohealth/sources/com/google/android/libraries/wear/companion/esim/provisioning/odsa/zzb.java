package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzb extends zzd {
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzb(String iccid) {
        super(null);
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        this.zza = iccid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzb) && Intrinsics.areEqual(this.zza, ((zzb) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26);
        sb.append("ManageSubscription(iccid=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
