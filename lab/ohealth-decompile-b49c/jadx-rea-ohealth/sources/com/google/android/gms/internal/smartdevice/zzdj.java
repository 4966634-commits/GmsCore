package com.google.android.gms.internal.smartdevice;

/* loaded from: classes3.dex */
final class zzdj implements zzed {
    private static final zzdp zza = new zzdh();
    private final zzdp zzb;

    public zzdj() {
        zzcj zzcjVarZza = zzcj.zza();
        int i = zzdz.zza;
        zzdi zzdiVar = new zzdi(zzcjVarZza, zza);
        byte[] bArr = zzcv.zzb;
        this.zzb = zzdiVar;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzed
    public final zzec zza(Class cls) {
        int i = zzee.zza;
        if (!zzcp.class.isAssignableFrom(cls)) {
            int i2 = zzdz.zza;
        }
        zzdo zzdoVarZzb = this.zzb.zzb(cls);
        if (zzdoVarZzb.zzb()) {
            int i3 = zzdz.zza;
            return zzdv.zzb(zzee.zza(), zzcf.zza(), zzdoVarZzb.zza());
        }
        int i4 = zzdz.zza;
        return zzdu.zzk(cls, zzdoVarZzb, zzdx.zza(), zzdf.zza(), zzee.zza(), zzdoVarZzb.zzc() + (-1) != 1 ? zzcf.zza() : null, zzdn.zza());
    }
}
