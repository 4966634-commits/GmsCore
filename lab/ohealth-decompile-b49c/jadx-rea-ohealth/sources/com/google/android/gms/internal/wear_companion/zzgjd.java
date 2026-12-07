package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgjd implements zzgjc {
    private final zzgnv zza;

    public zzgjd(zzgnv setupStepModel) {
        Intrinsics.checkNotNullParameter(setupStepModel, "setupStepModel");
        this.zza = setupStepModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzgjd) && Intrinsics.areEqual(this.zza, ((zzgjd) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzgnv zzgnvVar = this.zza;
        StringBuilder sb = new StringBuilder(zzgnvVar.toString().length() + 32);
        sb.append("CustomStepModel(setupStepModel=");
        sb.append(zzgnvVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzgnv zza() {
        return this.zza;
    }
}
