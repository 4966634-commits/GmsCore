package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdeo extends zzdex {
    private final Set zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdeo(Set carrierNames) {
        super(null);
        Intrinsics.checkNotNullParameter(carrierNames, "carrierNames");
        this.zza = carrierNames;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdeo) && Intrinsics.areEqual(this.zza, ((zzdeo) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        Set set = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(set).length() + 30);
        sb.append("DefaultProfiles(carrierNames=");
        sb.append(set);
        sb.append(")");
        return sb.toString();
    }

    public final Set zza() {
        return this.zza;
    }
}
