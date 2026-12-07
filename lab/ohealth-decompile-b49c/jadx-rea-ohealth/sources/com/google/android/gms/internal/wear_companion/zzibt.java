package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzibt implements zziby {
    private final String zza;
    private final String zzb;

    public zzibt(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.zza = token;
        StringBuilder sb = new StringBuilder(String.valueOf(token).length() + 9);
        sb.append("Started(");
        sb.append(token);
        sb.append(")");
        this.zzb = sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzibt) && Intrinsics.areEqual(this.zza, ((zzibt) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zzb;
    }

    public final String zza() {
        return this.zza;
    }
}
