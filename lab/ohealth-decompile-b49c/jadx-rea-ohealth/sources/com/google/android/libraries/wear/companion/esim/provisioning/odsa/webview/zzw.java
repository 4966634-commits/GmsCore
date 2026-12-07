package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import com.google.android.gms.internal.wear_companion.zzfew;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzw {
    private final zzh zza;
    private final zzfew zzb;
    private final zzk zzc;

    public zzw(zzh webFlow, zzfew request, zzk callbackProvider) {
        Intrinsics.checkNotNullParameter(webFlow, "webFlow");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callbackProvider, "callbackProvider");
        this.zza = webFlow;
        this.zzb = request;
        this.zzc = callbackProvider;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzw)) {
            return false;
        }
        zzw zzwVar = (zzw) obj;
        return Intrinsics.areEqual(this.zza, zzwVar.zza) && Intrinsics.areEqual(this.zzb, zzwVar.zzb) && Intrinsics.areEqual(this.zzc, zzwVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        zzh zzhVar = this.zza;
        int length = zzhVar.toString().length();
        zzfew zzfewVar = this.zzb;
        int length2 = zzfewVar.toString().length();
        zzk zzkVar = this.zzc;
        StringBuilder sb = new StringBuilder(length + 30 + length2 + 19 + zzkVar.toString().length() + 1);
        sb.append("WebViewInfo(webFlow=");
        sb.append(zzhVar);
        sb.append(", request=");
        sb.append(zzfewVar);
        sb.append(", callbackProvider=");
        sb.append(zzkVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzh zza() {
        return this.zza;
    }

    public final zzfew zzb() {
        return this.zzb;
    }

    public final zzk zzc() {
        return this.zzc;
    }
}
