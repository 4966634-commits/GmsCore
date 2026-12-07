package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzibq extends zzibr {
    private final List zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzibq(List missingIds) {
        super(null);
        Intrinsics.checkNotNullParameter(missingIds, "missingIds");
        this.zza = missingIds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzibq) && Intrinsics.areEqual(this.zza, ((zzibq) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(list).length() + 20);
        sb.append("Success(missingIds=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }
}
