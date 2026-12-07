package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.StepType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgje implements zzgjc {
    private final StepType zza;

    public zzgje(StepType stepType) {
        Intrinsics.checkNotNullParameter(stepType, "stepType");
        this.zza = stepType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzgje) && this.zza == ((zzgje) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        StepType stepType = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(stepType).length() + 25);
        sb.append("CustomStepType(stepType=");
        sb.append(stepType);
        sb.append(")");
        return sb.toString();
    }

    public final StepType zza() {
        return this.zza;
    }
}
