package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.consent.ConsentInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcvd implements ConsentInfo {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;
    private final boolean zzd;

    public zzcvd(String str, boolean z, boolean z2, boolean z3) {
        this.zza = str;
        this.zzb = z;
        this.zzc = z2;
        this.zzd = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcvd)) {
            return false;
        }
        zzcvd zzcvdVar = (zzcvd) obj;
        return Intrinsics.areEqual(this.zza, zzcvdVar.zza) && this.zzb == zzcvdVar.zzb && this.zzc == zzcvdVar.zzc && this.zzd == zzcvdVar.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.consent.ConsentInfo
    public final boolean getCloudSyncAccepted() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.consent.ConsentInfo
    public final boolean getLocationAccepted() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.consent.ConsentInfo
    public final boolean getLoggingAccepted() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.consent.ConsentInfo
    public final String getPeerId() {
        return this.zza;
    }

    public final int hashCode() {
        String str = this.zza;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.zzb)) * 31) + Boolean.hashCode(this.zzc)) * 31) + Boolean.hashCode(this.zzd);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        boolean z = this.zzb;
        int length2 = String.valueOf(z).length();
        boolean z2 = this.zzc;
        int length3 = String.valueOf(z2).length();
        boolean z3 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 15 + length2 + 11 + length3 + 12 + String.valueOf(z3).length());
        sb.append("peer=");
        sb.append(str);
        sb.append(", logging=");
        sb.append(z);
        sb.append(", location=");
        sb.append(z2);
        sb.append(", cloudSync=");
        sb.append(z3);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 13);
        sb2.append("ConsentInfo(");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}
