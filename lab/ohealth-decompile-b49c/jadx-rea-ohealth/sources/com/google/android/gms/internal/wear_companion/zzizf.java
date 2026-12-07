package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzizf extends zzjjo implements zzjlh {
    private static final zzizf zze;
    private static volatile zzjlo zzf;
    private zzjkg zzb = zzjjo.zzaF();

    static {
        zzizf zzizfVar = new zzizf();
        zze = zzizfVar;
        zzjjo.zzaw(zzizf.class, zzizfVar);
    }

    private zzizf() {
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
                return new zzizf();
            case 2:
                return new zzize(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzizd.class});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzizf.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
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
