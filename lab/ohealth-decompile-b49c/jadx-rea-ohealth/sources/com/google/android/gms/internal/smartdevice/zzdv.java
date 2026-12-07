package com.google.android.gms.internal.smartdevice;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzdv implements zzec {
    private final zzdr zza;
    private final zzeo zzb;
    private final zzcd zzc;

    private zzdv(zzeo zzeoVar, zzcd zzcdVar, zzdr zzdrVar) {
        this.zzb = zzeoVar;
        this.zzc = zzcdVar;
        this.zza = zzdrVar;
    }

    public static zzdv zzb(zzeo zzeoVar, zzcd zzcdVar, zzdr zzdrVar) {
        return new zzdv(zzeoVar, zzcdVar, zzdrVar);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final int zza(Object obj) {
        return ((zzcp) obj).zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final Object zzd() {
        zzdr zzdrVar = this.zza;
        if (zzdrVar instanceof zzcp) {
            return ((zzcp) zzdrVar).zzk();
        }
        return ((zzck) ((zzcp) zzdrVar).dynamicMethod(zzco.NEW_BUILDER, null, null)).zze();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final void zze(Object obj) {
        this.zzb.zzi(obj);
        ((zzcm) obj).zzb.zzc();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final void zzf(Object obj, Object obj2) {
        zzee.zzd(this.zzb, obj, obj2);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final void zzg(Object obj, zzeb zzebVar, zzcc zzccVar) throws IOException {
        this.zzb.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzbk zzbkVar) throws IOException {
        zzcp zzcpVar = (zzcp) obj;
        if (zzcpVar.zzc == zzep.zza()) {
            zzcpVar.zzc = zzep.zzd();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final boolean zzi(Object obj, Object obj2) {
        return ((zzcp) obj).zzc.equals(((zzcp) obj2).zzc);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final boolean zzj(Object obj) {
        return ((zzcm) obj).zzb.zze();
    }
}
