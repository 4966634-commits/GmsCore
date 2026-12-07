package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzahu extends zzjjo implements zzjlh {
    private static final zzahu zzb;
    private static volatile zzjlo zze;

    static {
        zzahu zzahuVar = new zzahu();
        zzb = zzahuVar;
        zzjjo.zzaw(zzahu.class, zzahuVar);
    }

    private zzahu() {
    }

    public static zzaht zza() {
        return (zzaht) zzb.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzahs.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzahu();
            case 2:
                return new zzaht(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0001\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzahu.class) {
                    try {
                        zzjjjVar = zze;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzb);
                            zze = zzjjjVar;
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
