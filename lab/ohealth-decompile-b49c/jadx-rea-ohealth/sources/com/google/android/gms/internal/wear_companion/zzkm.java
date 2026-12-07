package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzkm extends zzjjo implements zzjlh {
    private static final zzkm zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzkm zzkmVar = new zzkm();
        zzg = zzkmVar;
        zzjjo.zzaw(zzkm.class, zzkmVar);
    }

    private zzkm() {
    }

    public static zzkl zzc() {
        return (zzkl) zzg.zzar();
    }

    public static zzkm zzd() {
        return zzg;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzkk.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzkm();
            case 2:
                return new zzkl(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzkm.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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

    public final int zzb() {
        return this.zzf;
    }

    public final /* synthetic */ void zze(int i) {
        this.zzb |= 1;
        this.zze = i;
    }

    public final /* synthetic */ void zzg(int i) {
        this.zzb |= 2;
        this.zzf = i;
    }
}
