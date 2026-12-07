package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzzz extends zzjjo implements zzjlh {
    private static final zzzz zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjmq zze;
    private zzjmq zzf;
    private zzjiq zzg;

    static {
        zzzz zzzzVar = new zzzz();
        zzh = zzzzVar;
        zzjjo.zzaw(zzzz.class, zzzzVar);
    }

    private zzzz() {
    }

    public static zzzz zzh() {
        return zzh;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzzx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzzz();
            case 2:
                return new zzzy(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzzz.class) {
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

    public final zzjmq zzb() {
        zzjmq zzjmqVar = this.zze;
        return zzjmqVar == null ? zzjmq.zzg() : zzjmqVar;
    }

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final zzjmq zzd() {
        zzjmq zzjmqVar = this.zzf;
        return zzjmqVar == null ? zzjmq.zzg() : zzjmqVar;
    }

    public final boolean zze() {
        return (this.zzb & 4) != 0;
    }

    public final zzjiq zzg() {
        zzjiq zzjiqVar = this.zzg;
        return zzjiqVar == null ? zzjiq.zzg() : zzjiqVar;
    }
}
