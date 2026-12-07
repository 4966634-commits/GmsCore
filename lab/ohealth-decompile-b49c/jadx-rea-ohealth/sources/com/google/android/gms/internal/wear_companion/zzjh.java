package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjh extends zzjjo implements zzjlh {
    private static final zzjh zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zze;
    private long zzf;
    private zzim zzg;
    private int zzh;
    private int zzi;

    static {
        zzjh zzjhVar = new zzjh();
        zzj = zzjhVar;
        zzjjo.zzaw(zzjh.class, zzjhVar);
    }

    private zzjh() {
    }

    public static zzja zza() {
        return (zzja) zzj.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zziz.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjh();
            case 2:
                return new zzja(bArr);
            case 3:
                int i2 = zzjg.zza;
                zzjka zzjkaVar = zzjf.zza;
                zzjka zzjkaVarZzb = zzjop.zzb();
                int i3 = zzjd.zza;
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0004᠌\u0003\u0005᠌\u0004", new Object[]{"zzb", "zze", zzjkaVar, "zzf", "zzg", "zzh", zzjkaVarZzb, "zzi", zzjc.zza});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjh.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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
        this.zzb |= 2;
        this.zzf = j;
    }

    public final /* synthetic */ void zzc(zzim zzimVar) {
        zzimVar.getClass();
        this.zzg = zzimVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzd(zzjop zzjopVar) {
        this.zzh = zzjopVar.zza();
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzg(int i) {
        this.zze = zzjg.zza(i);
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzh(int i) {
        this.zzi = zzjd.zza(i);
        this.zzb |= 16;
    }
}
