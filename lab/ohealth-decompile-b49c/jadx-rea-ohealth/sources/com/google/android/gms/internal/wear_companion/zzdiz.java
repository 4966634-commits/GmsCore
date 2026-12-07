package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdiz extends zzdjc {
    private String zza;
    private final zzdiv zzb;

    /* JADX WARN: Multi-variable type inference failed */
    public zzdiz() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdiz)) {
            return false;
        }
        zzdiz zzdizVar = (zzdiz) obj;
        return Intrinsics.areEqual(this.zza, zzdizVar.zza) && Intrinsics.areEqual(this.zzb, zzdizVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        zzdiv zzdivVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 34 + zzdivVar.toString().length() + 1);
        sb.append("Fi(activationCode=");
        sb.append(str);
        sb.append(", downloadState=");
        sb.append(zzdivVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjc
    public final zzdiv zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zza;
    }

    public final void zzc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zza = str;
    }

    public /* synthetic */ zzdiz(String str, zzdiv zzdivVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        zzdiv downloadState = new zzdiv(null, false, null, 7, null);
        Intrinsics.checkNotNullParameter("", "activationCode");
        Intrinsics.checkNotNullParameter(downloadState, "downloadState");
        super(null);
        this.zza = "";
        this.zzb = downloadState;
    }
}
