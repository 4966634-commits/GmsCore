package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzf extends zzh {
    private final boolean zza;
    private final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(boolean z, String entitlementServerUrl) {
        super(null);
        Intrinsics.checkNotNullParameter(entitlementServerUrl, "entitlementServerUrl");
        this.zza = z;
        this.zzb = entitlementServerUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return this.zza == zzfVar.zza && Intrinsics.areEqual(this.zzb, zzfVar.zzb);
    }

    public final int hashCode() {
        return (Boolean.hashCode(this.zza) * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        boolean z = this.zza;
        int length = String.valueOf(z).length();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(length + 56 + str.length() + 1);
        sb.append("Authentication(shouldKeepCookies=");
        sb.append(z);
        sb.append(", entitlementServerUrl=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final boolean zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
