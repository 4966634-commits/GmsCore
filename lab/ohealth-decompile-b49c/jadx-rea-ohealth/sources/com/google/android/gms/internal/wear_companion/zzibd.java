package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzibd extends zzibf {
    private final zzibc zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzibd(zzibc status) {
        super(null);
        Intrinsics.checkNotNullParameter(status, "status");
        this.zza = status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzibd) && this.zza == ((zzibd) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzibc zzibcVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzibcVar).length() + 21);
        sb.append("SessionEnded(status=");
        sb.append(zzibcVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzibc zza() {
        return this.zza;
    }
}
