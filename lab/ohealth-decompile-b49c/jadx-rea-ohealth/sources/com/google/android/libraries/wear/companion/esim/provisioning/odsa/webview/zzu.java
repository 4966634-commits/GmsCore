package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzu extends zzv {
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(String url) {
        super(null);
        Intrinsics.checkNotNullParameter(url, "url");
        this.zza = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzu) && Intrinsics.areEqual(this.zza, ((zzu) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 19);
        sb.append("UrlOverridden(url=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
