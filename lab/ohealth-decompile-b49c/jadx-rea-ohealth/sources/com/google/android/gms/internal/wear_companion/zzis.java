package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzis extends zzjjo implements zzjlh {
    private static final zzis zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private long zzf;

    static {
        zzis zzisVar = new zzis();
        zzg = zzisVar;
        zzjjo.zzaw(zzis.class, zzisVar);
    }

    private zzis() {
    }

    public static zzis zzc(byte[] bArr) throws zzjkj {
        return (zzis) zzjjo.zzaI(zzg, bArr);
    }

    public final zzir zza() {
        zzir zzirVarZzb = zzir.zzb(this.zze);
        return zzirVarZzb == null ? zzir.UNKNOWN : zzirVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzin.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzis();
            case 2:
                return new zzio(bArr);
            case 3:
                zzir zzirVar = zzir.UNKNOWN;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", zziq.zza, "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzis.class) {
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

    public final long zzb() {
        return this.zzf;
    }
}
