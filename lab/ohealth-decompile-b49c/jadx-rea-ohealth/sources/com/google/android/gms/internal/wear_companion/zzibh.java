package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzibh extends zzibj {
    private final zzibg zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzibh(zzibg error) {
        super(null);
        Intrinsics.checkNotNullParameter(error, "error");
        this.zza = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzibh) && this.zza == ((zzibh) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzibg zzibgVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzibgVar).length() + 15);
        sb.append("Failure(error=");
        sb.append(zzibgVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzibg zza() {
        return this.zza;
    }
}
