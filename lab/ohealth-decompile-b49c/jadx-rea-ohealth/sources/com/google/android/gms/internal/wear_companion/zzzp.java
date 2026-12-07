package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzzp extends zzjjo implements zzjlh {
    private static final zzzp zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzxj zze;
    private int zzf;
    private zzjiq zzg;

    static {
        zzzp zzzpVar = new zzzp();
        zzh = zzzpVar;
        zzjjo.zzaw(zzzp.class, zzzpVar);
    }

    private zzzp() {
    }

    public static zzzp zzg() {
        return zzh;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzzn.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzzp();
            case 2:
                return new zzzo(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzzp.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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

    public final zzxj zzb() {
        zzxj zzxjVar = this.zze;
        return zzxjVar == null ? zzxj.zzg() : zzxjVar;
    }

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final int zzd() {
        return this.zzf;
    }

    public final zzjiq zze() {
        zzjiq zzjiqVar = this.zzg;
        return zzjiqVar == null ? zzjiq.zzg() : zzjiqVar;
    }
}
