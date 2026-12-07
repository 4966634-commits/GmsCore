package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzim extends zzjjo implements zzjlh {
    private static final zzim zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private int zzh;

    static {
        zzim zzimVar = new zzim();
        zzi = zzimVar;
        zzjjo.zzaw(zzim.class, zzimVar);
    }

    private zzim() {
    }

    public static zzil zza() {
        return (zzil) zzi.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzik.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzim();
            case 2:
                return new zzil(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဂ\u0002\u0004င\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzim.class) {
                    try {
                        zzjjjVar = zzj;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzi);
                            zzj = zzjjjVar;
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

    public final /* synthetic */ void zzb(int i) {
        this.zzb |= 1;
        this.zze = i;
    }

    public final /* synthetic */ void zzc(int i) {
        this.zzb |= 2;
        this.zzf = i;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zzb |= 8;
        this.zzh = i;
    }
}
