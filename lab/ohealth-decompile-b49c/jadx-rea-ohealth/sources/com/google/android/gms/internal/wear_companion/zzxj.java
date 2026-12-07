package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzxj extends zzjjo implements zzjlh {
    private static final zzxj zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private zzjiq zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzxj zzxjVar = new zzxj();
        zzi = zzxjVar;
        zzjjo.zzaw(zzxj.class, zzxjVar);
    }

    private zzxj() {
    }

    public static zzxj zzg() {
        return zzi;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzxh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzxj();
            case 2:
                return new zzxi(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzxj.class) {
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

    public final zzjiq zzb() {
        zzjiq zzjiqVar = this.zze;
        return zzjiqVar == null ? zzjiq.zzg() : zzjiqVar;
    }

    public final int zzc() {
        return this.zzf;
    }

    public final int zzd() {
        return this.zzg;
    }

    public final int zze() {
        return this.zzh;
    }
}
