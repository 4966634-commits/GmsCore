package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzero implements zzern {
    private final Set zza;

    public zzero(Set exceptionTags) {
        Intrinsics.checkNotNullParameter(exceptionTags, "exceptionTags");
        this.zza = exceptionTags;
    }

    public final String toString() {
        Set set = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(set).length() + 26);
        sb.append("NoBridging(exceptionTags=");
        sb.append(set);
        sb.append(")");
        return sb.toString();
    }

    public final Set zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzern
    public final boolean zzb(String str) {
        return str != null && this.zza.contains(str);
    }
}
