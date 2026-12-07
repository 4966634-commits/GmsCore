package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdg extends zzjjo implements zzjlh {
    private static final zzdg zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzdg zzdgVar = new zzdg();
        zzg = zzdgVar;
        zzjjo.zzaw(zzdg.class, zzdgVar);
    }

    private zzdg() {
    }

    public static zzcz zza() {
        return (zzcz) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzcy.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzdg();
            case 2:
                return new zzcz(bArr);
            case 3:
                zzdf zzdfVar = zzdf.DEVICE_UNSPECIFIED;
                zzjka zzjkaVar = zzde.zza;
                zzdc zzdcVar = zzdc.CONTEXT_UNSPECIFIED;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", zzjkaVar, "zzf", zzdb.zza});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzdg.class) {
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

    public final /* synthetic */ void zzb(zzdf zzdfVar) {
        this.zze = zzdfVar.zza();
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(zzdc zzdcVar) {
        this.zzf = zzdcVar.zza();
        this.zzb |= 2;
    }
}
