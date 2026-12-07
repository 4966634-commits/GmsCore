package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbbm extends zzjjo implements zzjlh {
    private static final zzbbm zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private boolean zze;

    static {
        zzbbm zzbbmVar = new zzbbm();
        zzf = zzbbmVar;
        zzjjo.zzaw(zzbbm.class, zzbbmVar);
    }

    private zzbbm() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbbk.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbbm();
            case 2:
                return new zzbbl(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbbm.class) {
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
