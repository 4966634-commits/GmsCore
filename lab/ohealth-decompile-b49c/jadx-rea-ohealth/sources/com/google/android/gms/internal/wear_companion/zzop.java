package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzop extends zzjjo implements zzjlh {
    private static final zzop zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zzf;
    private zzni zzi;
    private int zze = 1;
    private String zzg = "";
    private String zzh = "";

    static {
        zzop zzopVar = new zzop();
        zzj = zzopVar;
        zzjjo.zzaw(zzop.class, zzopVar);
    }

    private zzop() {
    }

    public static zzop zze(byte[] bArr) throws zzjkj {
        return (zzop) zzjjo.zzaI(zzj, bArr);
    }

    public final zzpe zza() {
        zzpe zzpeVarZzb = zzpe.zzb(this.zze);
        return zzpeVarZzb == null ? zzpe.OK : zzpeVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzon.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzop();
            case 2:
                return new zzoo(bArr);
            case 3:
                zzpe zzpeVar = zzpe.OK;
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဉ\u0004", new Object[]{"zzb", "zze", zzpd.zza, "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzop.class) {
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

    public final int zzb() {
        return this.zzf;
    }

    @Deprecated
    public final String zzc() {
        return this.zzh;
    }

    public final zzni zzd() {
        zzni zzniVar = this.zzi;
        return zzniVar == null ? zzni.zzg() : zzniVar;
    }
}
