package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdjb extends zzdjc {
    private String zza;
    private boolean zzb;
    private final zzdiv zzc;

    public zzdjb() {
        this(null, false, null, 7, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdjb)) {
            return false;
        }
        zzdjb zzdjbVar = (zzdjb) obj;
        return Intrinsics.areEqual(this.zza, zzdjbVar.zza) && this.zzb == zzdjbVar.zzb && Intrinsics.areEqual(this.zzc, zzdjbVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb)) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        boolean z = this.zzb;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(z).length();
        zzdiv zzdivVar = this.zzc;
        StringBuilder sb = new StringBuilder(length + 42 + length2 + 16 + zzdivVar.toString().length() + 1);
        sb.append("QrCode(activationCode=");
        sb.append(str);
        sb.append(", isCameraAvailable=");
        sb.append(z);
        sb.append(", downloadState=");
        sb.append(zzdivVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjc
    public final zzdiv zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zza;
    }

    public final void zzc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zza = str;
    }

    public final boolean zzd() {
        return this.zzb;
    }

    public final void zze(boolean z) {
        this.zzb = false;
    }

    public /* synthetic */ zzdjb(String str, boolean z, zzdiv zzdivVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        zzdiv downloadState = new zzdiv(null, false, null, 7, null);
        Intrinsics.checkNotNullParameter("", "activationCode");
        Intrinsics.checkNotNullParameter(downloadState, "downloadState");
        super(null);
        this.zza = "";
        this.zzb = true;
        this.zzc = downloadState;
    }
}
