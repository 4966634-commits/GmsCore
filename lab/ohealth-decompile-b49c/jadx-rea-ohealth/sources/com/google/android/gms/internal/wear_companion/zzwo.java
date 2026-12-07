package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzwo extends zzjjo implements zzjlh {
    private static final zzwo zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjiq zze;
    private zzjmq zzf;

    static {
        zzwo zzwoVar = new zzwo();
        zzg = zzwoVar;
        zzjjo.zzaw(zzwo.class, zzwoVar);
    }

    private zzwo() {
    }

    public static zzwn zzc() {
        return (zzwn) zzg.zzar();
    }

    public final zzjiq zza() {
        zzjiq zzjiqVar = this.zze;
        return zzjiqVar == null ? zzjiq.zzg() : zzjiqVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzwm.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzwo();
            case 2:
                return new zzwn(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzwo.class) {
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

    public final zzjmq zzb() {
        zzjmq zzjmqVar = this.zzf;
        return zzjmqVar == null ? zzjmq.zzg() : zzjmqVar;
    }

    public final /* synthetic */ void zzd(zzjiq zzjiqVar) {
        zzjiqVar.getClass();
        this.zze = zzjiqVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zze(zzjmq zzjmqVar) {
        zzjmqVar.getClass();
        this.zzf = zzjmqVar;
        this.zzb |= 2;
    }
}
