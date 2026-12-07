package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdiy extends zzdjc {
    private final zzdiv zza;

    /* JADX WARN: Multi-variable type inference failed */
    public zzdiy() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdiy) && Intrinsics.areEqual(this.zza, ((zzdiy) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzdiv zzdivVar = this.zza;
        StringBuilder sb = new StringBuilder(zzdivVar.toString().length() + 31);
        sb.append("DefaultSmdpSmds(downloadState=");
        sb.append(zzdivVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjc
    public final zzdiv zza() {
        return this.zza;
    }

    public /* synthetic */ zzdiy(zzdiv zzdivVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        zzdiv downloadState = new zzdiv(null, false, null, 7, null);
        Intrinsics.checkNotNullParameter(downloadState, "downloadState");
        super(null);
        this.zza = downloadState;
    }
}
