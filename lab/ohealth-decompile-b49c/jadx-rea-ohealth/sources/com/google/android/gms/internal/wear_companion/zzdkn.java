package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdkn extends zzdkr {
    private final com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdkn(com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw webViewInfo) {
        super(null);
        Intrinsics.checkNotNullParameter(webViewInfo, "webViewInfo");
        this.zza = webViewInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdkn) && Intrinsics.areEqual(this.zza, ((zzdkn) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVar = this.zza;
        StringBuilder sb = new StringBuilder(zzwVar.toString().length() + 33);
        sb.append("SubscriptionWebView(webViewInfo=");
        sb.append(zzwVar);
        sb.append(")");
        return sb.toString();
    }

    public final com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zza() {
        return this.zza;
    }
}
