package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzus extends zzjjo implements zzjlh {
    private static final zzus zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjmq zze;
    private zzjmq zzf;
    private zzjmq zzg;

    static {
        zzus zzusVar = new zzus();
        zzh = zzusVar;
        zzjjo.zzaw(zzus.class, zzusVar);
    }

    private zzus() {
    }

    public static zzur zza() {
        return (zzur) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzuq.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzus();
            case 2:
                return new zzur(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzus.class) {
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

    public final /* synthetic */ void zzb(zzjmq zzjmqVar) {
        this.zze = zzjmqVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(zzjmq zzjmqVar) {
        this.zzf = zzjmqVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzd(zzjmq zzjmqVar) {
        this.zzg = zzjmqVar;
        this.zzb |= 4;
    }
}
