package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzajw extends zzjjo implements zzjlh {
    private static final zzajw zzm;
    private static volatile zzjlo zzn;
    private int zzb;
    private int zze;
    private zzagq zzf;
    private zzahq zzg;
    private zzake zzh;
    private zzaky zzi;
    private zzagt zzj;
    private zzagw zzk;
    private zzahk zzl;

    static {
        zzajw zzajwVar = new zzajw();
        zzm = zzajwVar;
        zzjjo.zzaw(zzajw.class, zzajwVar);
    }

    private zzajw() {
    }

    public static zzajw zzg(byte[] bArr) throws zzjkj {
        return (zzajw) zzjjo.zzaI(zzm, bArr);
    }

    public static zzajs zzh() {
        return (zzajs) zzm.zzar();
    }

    public final zzajv zza() {
        zzajv zzajvVarZzb = zzajv.zzb(this.zze);
        return zzajvVarZzb == null ? zzajv.TYPE_UNKNOWN : zzajvVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzajr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzajw();
            case 2:
                return new zzajs(bArr);
            case 3:
                zzajv zzajvVar = zzajv.TYPE_UNKNOWN;
                return zzjjo.zzax(zzm, "\u0001\b\u0000\u0001\u0001\t\b\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\bဉ\u0006\tဉ\u0007", new Object[]{"zzb", "zze", zzaju.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzm;
            case 5:
                zzjlo zzjloVar = zzn;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzajw.class) {
                    try {
                        zzjjjVar = zzn;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzm);
                            zzn = zzjjjVar;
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

    public final zzagq zzb() {
        zzagq zzagqVar = this.zzf;
        return zzagqVar == null ? zzagq.zzd() : zzagqVar;
    }

    public final zzahq zzc() {
        zzahq zzahqVar = this.zzg;
        return zzahqVar == null ? zzahq.zzd() : zzahqVar;
    }

    public final zzake zzd() {
        zzake zzakeVar = this.zzh;
        return zzakeVar == null ? zzake.zzc() : zzakeVar;
    }

    public final zzaky zze() {
        zzaky zzakyVar = this.zzi;
        return zzakyVar == null ? zzaky.zzb() : zzakyVar;
    }

    public final /* synthetic */ void zzi(zzajv zzajvVar) {
        this.zze = zzajvVar.zza();
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzj(zzagq zzagqVar) {
        zzagqVar.getClass();
        this.zzf = zzagqVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzk(zzahq zzahqVar) {
        zzahqVar.getClass();
        this.zzg = zzahqVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzl(zzake zzakeVar) {
        zzakeVar.getClass();
        this.zzh = zzakeVar;
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzm(zzagt zzagtVar) {
        zzagtVar.getClass();
        this.zzj = zzagtVar;
        this.zzb |= 32;
    }

    public final /* synthetic */ void zzn(zzagw zzagwVar) {
        this.zzk = zzagwVar;
        this.zzb |= 64;
    }

    public final /* synthetic */ void zzo(zzahk zzahkVar) {
        zzahkVar.getClass();
        this.zzl = zzahkVar;
        this.zzb |= 128;
    }
}
