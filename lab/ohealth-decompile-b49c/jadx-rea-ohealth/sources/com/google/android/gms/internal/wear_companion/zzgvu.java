package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgvu extends zzgvv {
    private final List zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgvu(List discoveredDevices) {
        super(null);
        Intrinsics.checkNotNullParameter(discoveredDevices, "discoveredDevices");
        this.zza = discoveredDevices;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzgvu) && Intrinsics.areEqual(this.zza, ((zzgvu) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        StringBuilder sb = new StringBuilder(list.toString().length() + 27);
        sb.append("Success(discoveredDevices=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }
}
