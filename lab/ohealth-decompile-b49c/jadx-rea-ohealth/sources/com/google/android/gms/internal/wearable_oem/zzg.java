package com.google.android.gms.internal.wearable_oem;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
final class zzg extends zzl {
    private final String zzb;
    private final int zzc;
    private final int zzd;

    public /* synthetic */ zzg(String str, boolean z, int i, zzd zzdVar, zze zzeVar, int i2, byte[] bArr) {
        this.zzb = str;
        this.zzc = i;
        this.zzd = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzl) {
            zzl zzlVar = (zzl) obj;
            if (this.zzb.equals(zzlVar.zza())) {
                zzlVar.zzb();
                int i = this.zzc;
                int iZze = zzlVar.zze();
                if (i == 0) {
                    throw null;
                }
                if (i == iZze) {
                    zzlVar.zzc();
                    zzlVar.zzd();
                    int i2 = this.zzd;
                    int iZzf = zzlVar.zzf();
                    if (i2 == 0) {
                        throw null;
                    }
                    if (iZzf == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() ^ 1000003;
        int i = this.zzc;
        if (i == 0) {
            throw null;
        }
        int i2 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i;
        if (this.zzd != 0) {
            return (i2 * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        int i = this.zzc;
        String str = AbstractJsonLexerKt.NULL;
        String str2 = i != 1 ? i != 2 ? i != 3 ? i != 4 ? AbstractJsonLexerKt.NULL : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        if (this.zzd == 1) {
            str = "READ_AND_WRITE";
        }
        String str3 = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 73 + str2.length() + 91 + str.length() + 1);
        sb.append("FileComplianceOptions{fileOwner=");
        sb.append(str3);
        sb.append(", hasDifferentDmaOwner=false, fileChecks=");
        sb.append(str2);
        sb.append(", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzl
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzl
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzl
    public final zzd zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzl
    public final zze zzd() {
        return null;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzl
    public final int zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzl
    public final int zzf() {
        return this.zzd;
    }
}
