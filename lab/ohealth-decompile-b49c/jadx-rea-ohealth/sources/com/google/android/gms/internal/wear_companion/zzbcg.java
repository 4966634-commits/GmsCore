package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;

/* loaded from: classes3.dex */
final class zzbcg extends zzbco {
    private final String zza;
    private final boolean zzb;
    private final ImmutableList zzc;
    private final ImmutableList zzd;
    private final ImmutableList zze;

    public /* synthetic */ zzbcg(String str, boolean z, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, byte[] bArr) {
        this.zza = str;
        this.zzb = z;
        this.zzc = immutableList;
        this.zzd = immutableList2;
        this.zze = immutableList3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbco) {
            zzbco zzbcoVar = (zzbco) obj;
            if (this.zza.equals(zzbcoVar.zza()) && this.zzb == zzbcoVar.zzb() && this.zzc.equals(zzbcoVar.zzc()) && this.zzd.equals(zzbcoVar.zzd()) && this.zze.equals(zzbcoVar.zze())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zze.hashCode() ^ ((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : zzfjm.zzp)) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003);
    }

    public final String toString() {
        ImmutableList immutableList = this.zze;
        ImmutableList immutableList2 = this.zzd;
        String string = this.zzc.toString();
        String string2 = immutableList2.toString();
        String string3 = immutableList.toString();
        boolean z = this.zzb;
        int length = String.valueOf(z).length();
        int length2 = string.length();
        int length3 = string2.length();
        int length4 = string3.length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 40 + length + 14 + length2 + 15 + length3 + 21 + length4 + 1);
        sb.append("FeatureSpec{featureName=");
        sb.append(str);
        sb.append(", isLeSupported=");
        sb.append(z);
        sb.append(", allRpcSpecs=");
        sb.append(string);
        sb.append(", allDataSpecs=");
        sb.append(string2);
        sb.append(", allCapabilitySpecs=");
        sb.append(string3);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbco
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbco
    public final boolean zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbco
    public final ImmutableList zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbco
    public final ImmutableList zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbco
    public final ImmutableList zze() {
        return this.zze;
    }
}
