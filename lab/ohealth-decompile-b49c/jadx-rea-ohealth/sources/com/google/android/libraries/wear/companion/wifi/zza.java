package com.google.android.libraries.wear.companion.wifi;

import com.google.android.gms.internal.wear_companion.zzbax;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zza {
    private final String zza;
    private final zzbax zzb;

    public zza(String label, zzbax securityType) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(securityType, "securityType");
        this.zza = label;
        this.zzb = securityType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zza)) {
            return false;
        }
        zza zzaVar = (zza) obj;
        return Intrinsics.areEqual(this.zza, zzaVar.zza) && this.zzb == zzaVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        zzbax zzbaxVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 38 + String.valueOf(zzbaxVar).length() + 1);
        sb.append("SecurityTypeItem(label=");
        sb.append(str);
        sb.append(", securityType=");
        sb.append(zzbaxVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final zzbax zzb() {
        return this.zzb;
    }
}
