package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziwc extends zzjjo implements zzjlh {
    private static final zziwc zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zziwc zziwcVar = new zziwc();
        zzf = zziwcVar;
        zzjjo.zzaw(zziwc.class, zziwcVar);
    }

    private zziwc() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zziwc();
            case 2:
                return new zzivy(bArr);
            case 3:
                int i2 = zziwb.zza;
                return zzjjo.zzax(zzf, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zziwa.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziwc.class) {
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
