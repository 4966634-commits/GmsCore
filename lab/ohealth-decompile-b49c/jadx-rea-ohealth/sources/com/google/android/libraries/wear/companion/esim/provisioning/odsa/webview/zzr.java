package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzr extends zzv {
    private final String zza;
    private final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(String smdpAddress, String iccid) {
        super(null);
        Intrinsics.checkNotNullParameter(smdpAddress, "smdpAddress");
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        this.zza = smdpAddress;
        this.zzb = iccid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzr)) {
            return false;
        }
        zzr zzrVar = (zzr) obj;
        return Intrinsics.areEqual(this.zza, zzrVar.zza) && Intrinsics.areEqual(this.zzb, zzrVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 41 + str2.length() + 1);
        sb.append("ProfileReadyWithSmdp(smdpAddress=");
        sb.append(str);
        sb.append(", iccid=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
