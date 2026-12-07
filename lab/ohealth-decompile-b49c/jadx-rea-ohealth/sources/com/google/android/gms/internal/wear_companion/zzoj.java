package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzoj extends zzjjo implements zzjlh {
    private static final zzoj zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze = 1;

    static {
        zzoj zzojVar = new zzoj();
        zzf = zzojVar;
        zzjjo.zzaw(zzoj.class, zzojVar);
    }

    private zzoj() {
    }

    public static zzoj zzb(byte[] bArr) throws zzjkj {
        return (zzoj) zzjjo.zzaI(zzf, bArr);
    }

    public final zzpe zza() {
        zzpe zzpeVarZzb = zzpe.zzb(this.zze);
        return zzpeVarZzb == null ? zzpe.OK : zzpeVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzoh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzoj();
            case 2:
                return new zzoi(bArr);
            case 3:
                zzpe zzpeVar = zzpe.OK;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzpd.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzoj.class) {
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
}
