package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbyb {
    public static final zzbya zza = new zzbya(null);
    private static final boolean zzc = Intrinsics.areEqual(Build.TYPE, "user");
    private final String zzb;

    public /* synthetic */ zzbyb(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzbyb) && Intrinsics.areEqual(this.zzb, ((zzbyb) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        boolean z = zzc;
        String str = this.zzb;
        if (z) {
            String strSubstring = str.substring(12);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return "XX:XX:XX:XX:".concat(String.valueOf(strSubstring));
        }
        String strSubstring2 = str.substring(9);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return "XX:XX:XX:".concat(String.valueOf(strSubstring2));
    }

    public final String zza() {
        return this.zzb;
    }
}
