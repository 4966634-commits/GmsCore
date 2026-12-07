package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzov extends zzjjo implements zzjlh {
    private static final zzov zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zzf;
    private int zze = 1;
    private String zzg = "";

    static {
        zzov zzovVar = new zzov();
        zzh = zzovVar;
        zzjjo.zzaw(zzov.class, zzovVar);
    }

    private zzov() {
    }

    public static zzov zzd(byte[] bArr) throws zzjkj {
        return (zzov) zzjjo.zzaI(zzh, bArr);
    }

    public final zzpe zza() {
        zzpe zzpeVarZzb = zzpe.zzb(this.zze);
        return zzpeVarZzb == null ? zzpe.OK : zzpeVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzot.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzov();
            case 2:
                return new zzou(bArr);
            case 3:
                zzpe zzpeVar = zzpe.OK;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", zzpd.zza, "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzov.class) {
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

    public final int zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzg;
    }
}
