package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzerm implements zzern {
    private final Set zza;

    public zzerm(Set exceptionTags) {
        Intrinsics.checkNotNullParameter(exceptionTags, "exceptionTags");
        this.zza = exceptionTags;
    }

    public final String toString() {
        Set set = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(set).length() + 24);
        sb.append("Bridging(exceptionTags=");
        sb.append(set);
        sb.append(")");
        return sb.toString();
    }

    public final Set zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzern
    public final boolean zzb(String str) {
        return !CollectionsKt.contains(this.zza, str);
    }
}
