package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzqi extends zzjjo implements zzjlh {
    private static final zzqi zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzql zze;
    private String zzf = "";

    static {
        zzqi zzqiVar = new zzqi();
        zzg = zzqiVar;
        zzjjo.zzaw(zzqi.class, zzqiVar);
    }

    private zzqi() {
    }

    public static zzqi zzb(byte[] bArr) throws zzjkj {
        return (zzqi) zzjjo.zzaI(zzg, bArr);
    }

    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzqg.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzqi();
            case 2:
                return new zzqh(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ለ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzqi.class) {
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
}
