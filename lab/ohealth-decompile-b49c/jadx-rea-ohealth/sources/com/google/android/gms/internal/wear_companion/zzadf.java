package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzadf extends zzjjo implements zzjlh {
    private static final zzadf zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzadf zzadfVar = new zzadf();
        zzf = zzadfVar;
        zzjjo.zzaw(zzadf.class, zzadfVar);
    }

    private zzadf() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzada.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzadf();
            case 2:
                return new zzadb(bArr);
            case 3:
                int i2 = zzade.zza;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzadd.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzadf.class) {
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
