package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdja extends zzdjc {
    private com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzd zza;
    private String zzb;
    private com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzc;
    private boolean zzd;
    private CompletionStatus zze;
    private final zzdiv zzf;

    public zzdja() {
        this(null, null, null, false, null, null, 63, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdja)) {
            return false;
        }
        zzdja zzdjaVar = (zzdja) obj;
        return Intrinsics.areEqual(this.zza, zzdjaVar.zza) && Intrinsics.areEqual(this.zzb, zzdjaVar.zzb) && Intrinsics.areEqual(this.zzc, zzdjaVar.zzc) && this.zzd == zzdjaVar.zzd && Intrinsics.areEqual(this.zze, zzdjaVar.zze) && Intrinsics.areEqual(this.zzf, zzdjaVar.zzf);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        String str = this.zzb;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVar = this.zzc;
        return ((((((iHashCode2 + (zzwVar != null ? zzwVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.zzd)) * 31) + this.zze.hashCode()) * 31) + this.zzf.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzd zzdVar = this.zza;
        String str = this.zzb;
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVar = this.zzc;
        boolean z = this.zzd;
        CompletionStatus completionStatus = this.zze;
        int length = String.valueOf(zzdVar).length();
        int length2 = String.valueOf(str).length();
        int length3 = String.valueOf(zzwVar).length();
        int length4 = String.valueOf(z).length();
        int length5 = String.valueOf(completionStatus).length();
        zzdiv zzdivVar = this.zzf;
        StringBuilder sb = new StringBuilder(length + 27 + length2 + 14 + length3 + 19 + length4 + 13 + length5 + 16 + zzdivVar.toString().length() + 1);
        sb.append("Odsa(operation=");
        sb.append(zzdVar);
        sb.append(", openIdUrl=");
        sb.append(str);
        sb.append(", webViewInfo=");
        sb.append(zzwVar);
        sb.append(", carrierAppNeeded=");
        sb.append(z);
        sb.append(", completion=");
        sb.append(completionStatus);
        sb.append(", downloadState=");
        sb.append(zzdivVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjc
    public final zzdiv zza() {
        return this.zzf;
    }

    public final com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzd zzb() {
        return this.zza;
    }

    public final void zzc(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzd zzdVar) {
        Intrinsics.checkNotNullParameter(zzdVar, "<set-?>");
        this.zza = zzdVar;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final void zze(String str) {
        this.zzb = str;
    }

    public final com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzf() {
        return this.zzc;
    }

    public final void zzg(com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVar) {
        this.zzc = zzwVar;
    }

    public final boolean zzh() {
        return this.zzd;
    }

    public final void zzi(boolean z) {
        this.zzd = true;
    }

    public final CompletionStatus zzj() {
        return this.zze;
    }

    public final void zzk(CompletionStatus completionStatus) {
        Intrinsics.checkNotNullParameter(completionStatus, "<set-?>");
        this.zze = completionStatus;
    }

    public /* synthetic */ zzdja(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzd operation, String str, com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVar, boolean z, CompletionStatus completionStatus, zzdiv zzdivVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        operation = (i & 1) != 0 ? com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzc.zza : operation;
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh completion = com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh.zza;
        zzdiv downloadState = new zzdiv(null, false, null, 7, null);
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(completion, "completion");
        Intrinsics.checkNotNullParameter(downloadState, "downloadState");
        super(null);
        this.zza = operation;
        this.zzb = null;
        this.zzc = null;
        this.zzd = false;
        this.zze = completion;
        this.zzf = downloadState;
    }
}
