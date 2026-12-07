package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjmq extends zzjjo implements zzjlh {
    private static final zzjmq zzf;
    private static volatile zzjlo zzg;
    private long zzb;
    private int zze;

    static {
        zzjmq zzjmqVar = new zzjmq();
        zzf = zzjmqVar;
        zzjjo.zzaw(zzjmq.class, zzjmqVar);
    }

    private zzjmq() {
    }

    public static zzjmp zze() {
        return (zzjmp) zzf.zzar();
    }

    public static zzjmq zzg() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzjmo.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjmq();
            case 2:
                return new zzjmp(bArr);
            case 3:
                return new zzjlt(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjmq.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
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

    public final long zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zze;
    }

    public final /* synthetic */ void zzh(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void zzi(int i) {
        this.zze = i;
    }
}
