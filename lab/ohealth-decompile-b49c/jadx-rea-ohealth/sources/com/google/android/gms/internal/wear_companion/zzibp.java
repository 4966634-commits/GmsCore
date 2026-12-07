package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzibp extends zzibr {
    private final zzibo zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzibp(zzibo error) {
        super(null);
        Intrinsics.checkNotNullParameter(error, "error");
        this.zza = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzibp) && this.zza == ((zzibp) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzibo zziboVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zziboVar).length() + 15);
        sb.append("Failure(error=");
        sb.append(zziboVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzibo zza() {
        return this.zza;
    }
}
