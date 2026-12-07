package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import com.google.common.collect.ImmutableSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzg extends zzh {
    private final ImmutableSet zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzg(ImmutableSet urlAllowlist) {
        super(null);
        Intrinsics.checkNotNullParameter(urlAllowlist, "urlAllowlist");
        this.zza = urlAllowlist;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzg) && Intrinsics.areEqual(this.zza, ((zzg) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        ImmutableSet immutableSet = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(immutableSet).length() + 27);
        sb.append("Provisioning(urlAllowlist=");
        sb.append(immutableSet);
        sb.append(")");
        return sb.toString();
    }

    public final ImmutableSet zza() {
        return this.zza;
    }
}
