package com.google.android.gms.internal.wearable_oem;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaa extends zzcr implements zzdy {
    private static final zzaa zzs;
    private int zzb;
    private double zzf;
    private float zzg;
    private long zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;
    private long zzq;
    private byte zzr = 2;
    private zzbu zzd = zzbu.zzb;
    private String zze = "";
    private zzda zzl = zzcr.zzaa();
    private zzda zzm = zzcr.zzaa();
    private zzda zzn = zzcr.zzaa();
    private zzcz zzo = zzcr.zzY();
    private zzcx zzp = zzcr.zzZ();

    static {
        zzaa zzaaVar = new zzaa();
        zzs = zzaaVar;
        zzcr.zzV(zzaa.class, zzaaVar);
    }

    private zzaa() {
    }

    public static zzz zzp() {
        return (zzz) zzs.zzQ();
    }

    public static zzaa zzq() {
        return zzs;
    }

    public final /* synthetic */ void zzA(zzab zzabVar) {
        zzabVar.getClass();
        zzda zzdaVar = this.zzm;
        if (!zzdaVar.zza()) {
            this.zzm = zzcr.zzab(zzdaVar);
        }
        this.zzm.add(zzabVar);
    }

    public final /* synthetic */ void zzB(Iterable iterable) {
        zzda zzdaVar = this.zzn;
        if (!zzdaVar.zza()) {
            this.zzn = zzcr.zzab(zzdaVar);
        }
        zzbh.zzK(iterable, this.zzn);
    }

    public final /* synthetic */ void zzC(Iterable iterable) {
        zzcz zzczVar = this.zzo;
        if (!zzczVar.zza()) {
            int size = zzczVar.size();
            this.zzo = zzczVar.zzg(size + size);
        }
        zzbh.zzK(iterable, this.zzo);
    }

    public final /* synthetic */ void zzD(Iterable iterable) {
        zzcx zzcxVar = this.zzp;
        if (!zzcxVar.zza()) {
            int size = zzcxVar.size();
            this.zzp = zzcxVar.zzg(size + size);
        }
        zzbh.zzK(iterable, this.zzp);
    }

    public final /* synthetic */ void zzE(long j) {
        this.zzb |= 256;
        this.zzq = j;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzcr
    public final Object zzG(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzr);
        }
        if (i2 == 2) {
            return zzcr.zzW(zzs, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0005\u0002\u0001ည\u0000\u0002ဈ\u0001\u0003က\u0002\u0004ခ\u0003\u0005ဂ\u0004\u0006င\u0005\u0007ဏ\u0006\bဇ\u0007\tЛ\nЛ\u000b\u001a\f\u0014\rဂ\b\u000e\u0013", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zzac.class, "zzm", zzab.class, "zzn", "zzo", "zzq", "zzp"});
        }
        if (i2 == 3) {
            return new zzaa();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzz(bArr);
        }
        if (i2 == 5) {
            return zzs;
        }
        this.zzr = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final zzbu zza() {
        return this.zzd;
    }

    public final String zzb() {
        return this.zze;
    }

    public final double zzc() {
        return this.zzf;
    }

    public final float zzd() {
        return this.zzg;
    }

    public final long zze() {
        return this.zzh;
    }

    public final int zzf() {
        return this.zzi;
    }

    public final int zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final List zzi() {
        return this.zzl;
    }

    public final List zzj() {
        return this.zzm;
    }

    public final int zzk() {
        return this.zzm.size();
    }

    public final List zzl() {
        return this.zzn;
    }

    public final List zzm() {
        return this.zzo;
    }

    public final List zzn() {
        return this.zzp;
    }

    public final long zzo() {
        return this.zzq;
    }

    public final /* synthetic */ void zzr(zzbu zzbuVar) {
        this.zzb |= 1;
        this.zzd = zzbuVar;
    }

    public final /* synthetic */ void zzs(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void zzt(double d) {
        this.zzb |= 4;
        this.zzf = d;
    }

    public final /* synthetic */ void zzu(float f) {
        this.zzb |= 8;
        this.zzg = f;
    }

    public final /* synthetic */ void zzv(long j) {
        this.zzb |= 16;
        this.zzh = j;
    }

    public final /* synthetic */ void zzw(int i) {
        this.zzb |= 32;
        this.zzi = i;
    }

    public final /* synthetic */ void zzx(int i) {
        this.zzb |= 64;
        this.zzj = i;
    }

    public final /* synthetic */ void zzy(boolean z) {
        this.zzb |= 128;
        this.zzk = z;
    }

    public final /* synthetic */ void zzz(Iterable iterable) {
        zzda zzdaVar = this.zzl;
        if (!zzdaVar.zza()) {
            this.zzl = zzcr.zzab(zzdaVar);
        }
        zzbh.zzK(iterable, this.zzl);
    }
}
