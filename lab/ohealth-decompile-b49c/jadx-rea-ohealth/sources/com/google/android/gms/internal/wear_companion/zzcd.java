package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcd extends zzjjo implements zzjlh {
    private static final zzcd zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;
    private int zzi;

    static {
        zzcd zzcdVar = new zzcd();
        zzj = zzcdVar;
        zzjjo.zzaw(zzcd.class, zzcdVar);
    }

    private zzcd() {
    }

    public static zzcd zzg(byte[] bArr) throws zzjkj {
        return (zzcd) zzjjo.zzaI(zzj, bArr);
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzby.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzcd();
            case 2:
                return new zzbz(bArr);
            case 3:
                zzcc zzccVar = zzcc.UNKNOWN;
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005᠌\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", zzcb.zza});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzcd.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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

    public final String zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzg;
    }

    public final boolean zzd() {
        return this.zzh;
    }

    public final zzcc zze() {
        zzcc zzccVarZzb = zzcc.zzb(this.zzi);
        return zzccVarZzb == null ? zzcc.UNKNOWN : zzccVarZzb;
    }
}
