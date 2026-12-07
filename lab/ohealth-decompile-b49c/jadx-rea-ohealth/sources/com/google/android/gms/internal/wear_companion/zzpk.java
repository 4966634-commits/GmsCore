package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzpk extends zzjjo implements zzjlh {
    private static final zzpk zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze = 1;
    private int zzf;

    static {
        zzpk zzpkVar = new zzpk();
        zzg = zzpkVar;
        zzjjo.zzaw(zzpk.class, zzpkVar);
    }

    private zzpk() {
    }

    public static zzpk zzc(byte[] bArr) throws zzjkj {
        return (zzpk) zzjjo.zzaI(zzg, bArr);
    }

    public final zzpe zza() {
        zzpe zzpeVarZzb = zzpe.zzb(this.zze);
        return zzpeVarZzb == null ? zzpe.OK : zzpeVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzpi.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzpk();
            case 2:
                return new zzpj(bArr);
            case 3:
                zzpe zzpeVar = zzpe.OK;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzb", "zze", zzpd.zza, "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzpk.class) {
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

    public final int zzb() {
        return this.zzf;
    }
}
