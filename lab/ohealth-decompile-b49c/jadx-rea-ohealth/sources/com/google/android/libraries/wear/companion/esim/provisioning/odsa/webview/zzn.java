package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzn extends zzv {
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(String message) {
        super(null);
        Intrinsics.checkNotNullParameter(message, "message");
        this.zza = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzn) && Intrinsics.areEqual(this.zza, ((zzn) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 15);
        sb.append("Error(message=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public zzn() {
        this("");
    }
}
