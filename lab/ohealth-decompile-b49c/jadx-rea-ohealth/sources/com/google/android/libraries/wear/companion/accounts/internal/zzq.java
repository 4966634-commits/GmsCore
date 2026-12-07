package com.google.android.libraries.wear.companion.accounts.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzq extends zzs {
    private final zzl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzq(zzl error) {
        super(null);
        Intrinsics.checkNotNullParameter(error, "error");
        this.zza = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzq) && this.zza == ((zzq) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzl zzlVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzlVar).length() + 15);
        sb.append("Failure(error=");
        sb.append(zzlVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzl zza() {
        return this.zza;
    }
}
