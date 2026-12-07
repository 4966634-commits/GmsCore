package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjn extends zzjjo implements zzjlh {
    private static final zzjn zzw;
    private static volatile zzjlo zzx;
    private int zzb;
    private int zze;
    private long zzf;
    private long zzg;
    private zzjw zzh;
    private zzkj zzi;
    private zzjq zzj;
    private zzjz zzk;
    private zzkm zzl;
    private zzij zzm;
    private boolean zzn;
    private boolean zzo;
    private zzkp zzp;
    private zzkf zzq;
    private zzjt zzr;
    private zzkc zzs;
    private zzks zzt;
    private zzkz zzu;
    private zzkv zzv;

    static {
        zzjn zzjnVar = new zzjn();
        zzw = zzjnVar;
        zzjjo.zzaw(zzjn.class, zzjnVar);
    }

    private zzjn() {
    }

    public static zzjj zzt() {
        return (zzjj) zzw.zzar();
    }

    public final /* synthetic */ void zzA(zzjq zzjqVar) {
        zzjqVar.getClass();
        this.zzj = zzjqVar;
        this.zzb |= 32;
    }

    public final /* synthetic */ void zzB(zzjz zzjzVar) {
        zzjzVar.getClass();
        this.zzk = zzjzVar;
        this.zzb |= 64;
    }

    public final /* synthetic */ void zzC(zzkm zzkmVar) {
        zzkmVar.getClass();
        this.zzl = zzkmVar;
        this.zzb |= 128;
    }

    public final /* synthetic */ void zzD(zzij zzijVar) {
        zzijVar.getClass();
        this.zzm = zzijVar;
        this.zzb |= 256;
    }

    public final /* synthetic */ void zzE(boolean z) {
        this.zzb |= 512;
        this.zzn = z;
    }

    public final /* synthetic */ void zzF(boolean z) {
        this.zzb |= 1024;
        this.zzo = z;
    }

    public final /* synthetic */ void zzG(zzkp zzkpVar) {
        zzkpVar.getClass();
        this.zzp = zzkpVar;
        this.zzb |= 2048;
    }

    public final /* synthetic */ void zzH(zzkf zzkfVar) {
        zzkfVar.getClass();
        this.zzq = zzkfVar;
        this.zzb |= 4096;
    }

    public final /* synthetic */ void zzI(zzjt zzjtVar) {
        zzjtVar.getClass();
        this.zzr = zzjtVar;
        this.zzb |= 8192;
    }

    public final /* synthetic */ void zzJ(zzkc zzkcVar) {
        zzkcVar.getClass();
        this.zzs = zzkcVar;
        this.zzb |= 16384;
    }

    public final /* synthetic */ void zzK(zzks zzksVar) {
        zzksVar.getClass();
        this.zzt = zzksVar;
        this.zzb |= 32768;
    }

    public final /* synthetic */ void zzL(zzkz zzkzVar) {
        zzkzVar.getClass();
        this.zzu = zzkzVar;
        this.zzb |= 65536;
    }

    public final /* synthetic */ void zzM(zzkv zzkvVar) {
        zzkvVar.getClass();
        this.zzv = zzkvVar;
        this.zzb |= 131072;
    }

    public final zzjm zza() {
        zzjm zzjmVarZzb = zzjm.zzb(this.zze);
        return zzjmVarZzb == null ? zzjm.UNKNOWN : zzjmVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzji.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjn();
            case 2:
                return new zzjj(bArr);
            case 3:
                zzjm zzjmVar = zzjm.UNKNOWN;
                return zzjjo.zzax(zzw, "\u0001\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဇ\t\u000bဇ\n\fဉ\u000b\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011ဉ\u0010\u0012ဉ\u0011", new Object[]{"zzb", "zze", zzjl.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
            case 4:
                return zzw;
            case 5:
                zzjlo zzjloVar = zzx;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjn.class) {
                    try {
                        zzjjjVar = zzx;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzw);
                            zzx = zzjjjVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return zzjjjVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final long zzb() {
        return this.zzf;
    }

    public final long zzc() {
        return this.zzg;
    }

    public final zzjw zzd() {
        zzjw zzjwVar = this.zzh;
        return zzjwVar == null ? zzjw.zzu() : zzjwVar;
    }

    public final zzkj zze() {
        zzkj zzkjVar = this.zzi;
        return zzkjVar == null ? zzkj.zzj() : zzkjVar;
    }

    public final zzjq zzg() {
        zzjq zzjqVar = this.zzj;
        return zzjqVar == null ? zzjq.zzh() : zzjqVar;
    }

    public final zzjz zzh() {
        zzjz zzjzVar = this.zzk;
        return zzjzVar == null ? zzjz.zzd() : zzjzVar;
    }

    public final zzkm zzi() {
        zzkm zzkmVar = this.zzl;
        return zzkmVar == null ? zzkm.zzd() : zzkmVar;
    }

    public final zzij zzj() {
        zzij zzijVar = this.zzm;
        return zzijVar == null ? zzij.zzo() : zzijVar;
    }

    public final boolean zzk() {
        return this.zzn;
    }

    public final boolean zzl() {
        return this.zzo;
    }

    public final zzkp zzm() {
        zzkp zzkpVar = this.zzp;
        return zzkpVar == null ? zzkp.zzv() : zzkpVar;
    }

    public final zzkf zzn() {
        zzkf zzkfVar = this.zzq;
        return zzkfVar == null ? zzkf.zzn() : zzkfVar;
    }

    public final zzjt zzo() {
        zzjt zzjtVar = this.zzr;
        return zzjtVar == null ? zzjt.zzh() : zzjtVar;
    }

    public final zzkc zzp() {
        zzkc zzkcVar = this.zzs;
        return zzkcVar == null ? zzkc.zzd() : zzkcVar;
    }

    public final zzks zzq() {
        zzks zzksVar = this.zzt;
        return zzksVar == null ? zzks.zzh() : zzksVar;
    }

    public final zzkz zzr() {
        zzkz zzkzVar = this.zzu;
        return zzkzVar == null ? zzkz.zzh() : zzkzVar;
    }

    public final zzkv zzs() {
        zzkv zzkvVar = this.zzv;
        return zzkvVar == null ? zzkv.zzh() : zzkvVar;
    }

    public final /* synthetic */ void zzu(zzjm zzjmVar) {
        this.zze = zzjmVar.zza();
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzv(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }

    public final /* synthetic */ void zzw(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void zzx() {
        this.zzb &= -5;
        this.zzg = 0L;
    }

    public final /* synthetic */ void zzy(zzjw zzjwVar) {
        zzjwVar.getClass();
        this.zzh = zzjwVar;
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzz(zzkj zzkjVar) {
        zzkjVar.getClass();
        this.zzi = zzkjVar;
        this.zzb |= 16;
    }
}
