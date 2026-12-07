package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgnv {
    private final SetupStep zza;
    private final boolean zzb;

    public zzgnv(SetupStep setupStep, boolean z) {
        Intrinsics.checkNotNullParameter(setupStep, "setupStep");
        this.zza = setupStep;
        this.zzb = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgnv)) {
            return false;
        }
        zzgnv zzgnvVar = (zzgnv) obj;
        return Intrinsics.areEqual(this.zza, zzgnvVar.zza) && this.zzb == zzgnvVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb);
    }

    public final String toString() {
        SetupStep setupStep = this.zza;
        int length = String.valueOf(setupStep).length();
        boolean z = this.zzb;
        StringBuilder sb = new StringBuilder(length + 45 + String.valueOf(z).length() + 1);
        sb.append("SetupStepModel(setupStep=");
        sb.append(setupStep);
        sb.append(", isPointOfNoReturn=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final SetupStep zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }
}
