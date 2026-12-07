package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziuk extends zzjjo implements zzjlh {
    private static final zziuk zzl;
    private static volatile zzjlo zzm;
    private int zzb;
    private long zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zziuj zzj;
    private zzity zzk;

    static {
        zziuk zziukVar = new zziuk();
        zzl = zziukVar;
        zzjjo.zzaw(zziuk.class, zziukVar);
    }

    private zziuk() {
    }

    public static zzitw zza() {
        return (zzitw) zzl.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zziuk();
            case 2:
                return new zzitw(bArr);
            case 3:
                zzjka zzjkaVarZzb = zzjom.zzb();
                zzjka zzjkaVarZzb2 = zzjoj.zzb();
                zzjka zzjkaVarZzb3 = zzjop.zzb();
                int i2 = zziyv.zza;
                return zzjjo.zzax(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzb", "zze", "zzf", zzjkaVarZzb, "zzg", zzjkaVarZzb2, "zzh", zzjkaVarZzb3, "zzi", zziyu.zza, "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                zzjlo zzjloVar = zzm;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziuk.class) {
                    try {
                        zzjjjVar = zzm;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzl);
                            zzm = zzjjjVar;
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

    public final /* synthetic */ void zzb(long j) {
        this.zzb |= 1;
        this.zze = j;
    }

    public final /* synthetic */ void zzc(zzjom zzjomVar) {
        this.zzf = zzjomVar.zza();
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzd(zzjoj zzjojVar) {
        this.zzg = zzjojVar.zza();
        this.zzb |= 4;
    }

    public final /* synthetic */ void zze(zzjop zzjopVar) {
        this.zzh = zzjopVar.zza();
        this.zzb |= 8;
    }
}
