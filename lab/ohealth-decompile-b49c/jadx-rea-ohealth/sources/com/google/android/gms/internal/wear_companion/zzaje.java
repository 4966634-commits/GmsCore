package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaje extends zzjjo implements zzjlh {
    private static final zzaje zzb;
    private static volatile zzjlo zze;

    static {
        zzaje zzajeVar = new zzaje();
        zzb = zzajeVar;
        zzjjo.zzaw(zzaje.class, zzajeVar);
    }

    private zzaje() {
    }

    public static zzaje zza(byte[] bArr) throws zzjkj {
        return (zzaje) zzjjo.zzaI(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzajc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaje();
            case 2:
                return new zzajd(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0001\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaje.class) {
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
