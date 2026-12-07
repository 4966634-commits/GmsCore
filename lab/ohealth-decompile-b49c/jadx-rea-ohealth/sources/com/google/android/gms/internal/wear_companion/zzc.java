package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzc extends zzjjo implements zzjlh {
    private static final zzc zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzc zzcVar = new zzc();
        zzh = zzcVar;
        zzjjo.zzaw(zzc.class, zzcVar);
    }

    private zzc() {
    }

    public static zzb zza() {
        return (zzb) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zza.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzc();
            case 2:
                return new zzb(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0002\u0003င\u0001", new Object[]{"zzb", "zze", "zzg", "zzf"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzc.class) {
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

    public final /* synthetic */ void zzb(int i) {
        this.zzb |= 1;
        this.zze = i;
    }

    public final /* synthetic */ void zzc(int i) {
        this.zzb |= 2;
        this.zzf = i;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zzb |= 4;
        this.zzg = 99999;
    }
}
