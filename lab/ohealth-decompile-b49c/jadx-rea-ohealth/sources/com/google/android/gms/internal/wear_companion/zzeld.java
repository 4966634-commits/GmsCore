package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeld {
    public static final zzelc zza = new zzelc(null);
    private final String zzb;

    public /* synthetic */ zzeld(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzeld) && Intrinsics.areEqual(this.zzb, ((zzeld) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 24);
        sb.append("SessionTokenHash(value=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zzb;
    }
}
