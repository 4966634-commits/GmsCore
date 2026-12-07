package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzfl extends zzjjo implements zzjlh {
    private static final zzfl zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private int zzf;

    static {
        zzfl zzflVar = new zzfl();
        zzg = zzflVar;
        zzjjo.zzaw(zzfl.class, zzflVar);
    }

    private zzfl() {
    }

    public static zzfl zzc(byte[] bArr) throws zzjkj {
        return (zzfl) zzjjo.zzaI(zzg, bArr);
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzfj.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzfl();
            case 2:
                return new zzfk(bArr);
            case 3:
                zzfi zzfiVar = zzfi.ACTION_UNKNOWN;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", "zzf", zzfh.zza});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzfl.class) {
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

    public final zzfi zzb() {
        zzfi zzfiVarZzb = zzfi.zzb(this.zzf);
        return zzfiVarZzb == null ? zzfi.ACTION_UNKNOWN : zzfiVarZzb;
    }
}
