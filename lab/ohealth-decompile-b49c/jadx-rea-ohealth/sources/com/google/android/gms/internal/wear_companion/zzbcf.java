package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;

/* loaded from: classes3.dex */
final class zzbcf extends zzbcn {
    private String zza;
    private boolean zzb;
    private ImmutableList zzc;
    private ImmutableList zzd;
    private ImmutableList zze;
    private byte zzf;

    @Override // com.google.android.gms.internal.wear_companion.zzbcn
    public final zzbcn zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcn
    public final zzbcn zzb(boolean z) {
        this.zzb = z;
        this.zzf = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcn
    public final zzbcn zzc(zzbcr... zzbcrVarArr) {
        this.zzc = ImmutableList.copyOf(zzbcrVarArr);
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcn
    public final zzbcn zzd(zzbcm... zzbcmVarArr) {
        this.zzd = ImmutableList.copyOf(zzbcmVarArr);
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcn
    public final zzbcn zze(zzbcj... zzbcjVarArr) {
        this.zze = ImmutableList.copyOf(zzbcjVarArr);
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcn
    public final zzbco zzf() {
        String str;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        ImmutableList immutableList3;
        if (this.zzf == 1 && (str = this.zza) != null && (immutableList = this.zzc) != null && (immutableList2 = this.zzd) != null && (immutableList3 = this.zze) != null) {
            return new zzbcg(str, this.zzb, immutableList, immutableList2, immutableList3, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" featureName");
        }
        if (this.zzf == 0) {
            sb.append(" isLeSupported");
        }
        if (this.zzc == null) {
            sb.append(" allRpcSpecs");
        }
        if (this.zzd == null) {
            sb.append(" allDataSpecs");
        }
        if (this.zze == null) {
            sb.append(" allCapabilitySpecs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
