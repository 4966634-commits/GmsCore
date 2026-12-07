package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzibl extends zzibn {
    private final zzibk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzibl(zzibk error) {
        super(null);
        Intrinsics.checkNotNullParameter(error, "error");
        this.zza = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzibl) && this.zza == ((zzibl) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzibk zzibkVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzibkVar).length() + 15);
        sb.append("Failure(error=");
        sb.append(zzibkVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzibk zza() {
        return this.zza;
    }
}
