package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzajk extends zzjjo implements zzjlh {
    private static final zzajk zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzajk zzajkVar = new zzajk();
        zzg = zzajkVar;
        zzjjo.zzaw(zzajk.class, zzajkVar);
    }

    private zzajk() {
    }

    public static zzajg zza() {
        return (zzajg) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzajf.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzajk();
            case 2:
                return new zzajg(bArr);
            case 3:
                zzajj zzajjVar = zzajj.SIDE_UNKNOWN;
                zzjka zzjkaVar = zzaji.zza;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", zzjkaVar, "zzf", zzjkaVar});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzajk.class) {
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

    public final /* synthetic */ void zzb(zzajj zzajjVar) {
        this.zze = zzajjVar.zza();
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(zzajj zzajjVar) {
        this.zzf = zzajjVar.zza();
        this.zzb |= 2;
    }
}
