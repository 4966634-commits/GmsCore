package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaij extends zzjjo implements zzjlh {
    private static final zzaij zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzaij zzaijVar = new zzaij();
        zzf = zzaijVar;
        zzjjo.zzaw(zzaij.class, zzaijVar);
    }

    private zzaij() {
    }

    public static zzaij zzb(byte[] bArr) throws zzjkj {
        return (zzaij) zzjjo.zzaI(zzf, bArr);
    }

    public final zzaii zza() {
        zzaii zzaiiVarZzb = zzaii.zzb(this.zze);
        return zzaiiVarZzb == null ? zzaii.UNKNOWN : zzaiiVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaie.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaij();
            case 2:
                return new zzaif(bArr);
            case 3:
                zzaii zzaiiVar = zzaii.UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzaih.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaij.class) {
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
