package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzw extends zzx {
    private final zzt zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzw(zzt method) {
        super(null);
        Intrinsics.checkNotNullParameter(method, "method");
        this.zza = method;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzw) && Intrinsics.areEqual(this.zza, ((zzw) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzt zztVar = this.zza;
        StringBuilder sb = new StringBuilder(zztVar.toString().length() + 16);
        sb.append("Restart(method=");
        sb.append(zztVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzt zza() {
        return this.zza;
    }
}
