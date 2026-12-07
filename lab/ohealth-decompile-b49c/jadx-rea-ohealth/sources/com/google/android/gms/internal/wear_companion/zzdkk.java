package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdkk extends zzdkr {
    private final com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zza;

    public zzdkk() {
        super(null);
        this.zza = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdkk) && Intrinsics.areEqual(this.zza, ((zzdkk) obj).zza);
    }

    public final int hashCode() {
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVar = this.zza;
        if (zzwVar == null) {
            return 0;
        }
        return zzwVar.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzwVar).length() + 25);
        sb.append("NotEligible(webViewInfo=");
        sb.append(zzwVar);
        sb.append(")");
        return sb.toString();
    }

    public final com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zza() {
        return this.zza;
    }

    public zzdkk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVar) {
        super(null);
        this.zza = zzwVar;
    }
}
