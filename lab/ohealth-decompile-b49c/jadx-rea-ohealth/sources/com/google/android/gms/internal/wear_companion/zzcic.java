package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcic extends zzjjo implements zzjlh {
    private static final zzcic zzf;
    private static volatile zzjlo zzg;
    private boolean zzb;
    private boolean zze;

    static {
        zzcic zzcicVar = new zzcic();
        zzf = zzcicVar;
        zzjjo.zzaw(zzcic.class, zzcicVar);
    }

    private zzcic() {
    }

    public static zzcib zzc() {
        return (zzcib) zzf.zzar();
    }

    public static zzcic zzd() {
        return zzf;
    }

    public final boolean zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzcia.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzcic();
            case 2:
                return new zzcib(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0007", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzcic.class) {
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

    public final boolean zzb() {
        return this.zze;
    }

    public final /* synthetic */ void zze(boolean z) {
        this.zzb = z;
    }

    public final /* synthetic */ void zzg(boolean z) {
        this.zze = z;
    }
}
