package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzijl extends zzijm {
    private final zzaux zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzijl(zzaux response) {
        super(null);
        Intrinsics.checkNotNullParameter(response, "response");
        this.zza = response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzijl) && Intrinsics.areEqual(this.zza, ((zzijl) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzaux zzauxVar = this.zza;
        StringBuilder sb = new StringBuilder(zzauxVar.toString().length() + 28);
        sb.append("ResponseRetrieved(response=");
        sb.append(zzauxVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzaux zza() {
        return this.zza;
    }
}
