package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zza extends zzd {
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zza(String smdpAddress) {
        super(null);
        Intrinsics.checkNotNullParameter(smdpAddress, "smdpAddress");
        this.zza = smdpAddress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zza) && Intrinsics.areEqual(this.zza, ((zza) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 29);
        sb.append("DownloadProfile(smdpAddress=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
