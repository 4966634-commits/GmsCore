package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzivm extends zzjjo implements zzjlh {
    private static final zzivm zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private long zze;
    private int zzf;

    static {
        zzivm zzivmVar = new zzivm();
        zzg = zzivmVar;
        zzjjo.zzaw(zzivm.class, zzivmVar);
    }

    private zzivm() {
    }

    public static zzivi zza() {
        return (zzivi) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzivm();
            case 2:
                return new zzivi(bArr);
            case 3:
                zzivl zzivlVar = zzivl.UNKNOWN;
                return zzjjo.zzax(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", "zzf", zzivk.zza});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzivm.class) {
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

    public final /* synthetic */ void zzb(long j) {
        this.zzb |= 1;
        this.zze = j;
    }

    public final /* synthetic */ void zzc(zzivl zzivlVar) {
        this.zzf = zzivlVar.zza();
        this.zzb |= 2;
    }
}
