package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzrj extends zzjjo implements zzjlh {
    private static final zzrj zzb;
    private static volatile zzjlo zze;

    static {
        zzrj zzrjVar = new zzrj();
        zzb = zzrjVar;
        zzjjo.zzaw(zzrj.class, zzrjVar);
    }

    private zzrj() {
    }

    public static zzrj zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzrc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzrj();
            case 2:
                return new zzri(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0000\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzrj.class) {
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
