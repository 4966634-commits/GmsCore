package com.google.android.gms.internal.smartdevice;

/* loaded from: classes3.dex */
final class zzeq extends zzeo {
    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzcp zzcpVar = (zzcp) obj;
        zzep zzepVar = zzcpVar.zzc;
        if (zzepVar != zzep.zza()) {
            return zzepVar;
        }
        zzep zzepVarZzd = zzep.zzd();
        zzcpVar.zzc = zzepVarZzd;
        return zzepVarZzd;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* synthetic */ Object zzb() {
        return zzep.zzd();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* synthetic */ Object zzc(Object obj) {
        zzep zzepVar = (zzep) obj;
        zzepVar.zzf();
        return zzepVar;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* bridge */ /* synthetic */ void zzd(Object obj, int i, int i2) {
        ((zzep) obj).zzh((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* bridge */ /* synthetic */ void zze(Object obj, int i, long j) {
        ((zzep) obj).zzh((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* bridge */ /* synthetic */ void zzf(Object obj, int i, Object obj2) {
        ((zzep) obj).zzh((i << 3) | 3, (zzep) obj2);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* bridge */ /* synthetic */ void zzg(Object obj, int i, zzbu zzbuVar) {
        ((zzep) obj).zzh((i << 3) | 2, zzbuVar);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i, long j) {
        ((zzep) obj).zzh(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final void zzi(Object obj) {
        ((zzcp) obj).zzc.zzf();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeo
    public final /* synthetic */ void zzj(Object obj, Object obj2) {
        ((zzcp) obj).zzc = (zzep) obj2;
    }
}
