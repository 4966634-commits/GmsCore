package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdet extends zzdex {
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdet(String carrierName) {
        super(null);
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        this.zza = carrierName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdet) && Intrinsics.areEqual(this.zza, ((zzdet) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29);
        sb.append("ProfileMetadata(carrierName=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
