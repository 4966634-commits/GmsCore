package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzamr extends zzjjo implements zzjlh {
    private static final zzamr zzb;
    private static volatile zzjlo zze;

    static {
        zzamr zzamrVar = new zzamr();
        zzb = zzamrVar;
        zzjjo.zzaw(zzamr.class, zzamrVar);
    }

    private zzamr() {
    }

    public static zzamr zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzamp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzamr();
            case 2:
                return new zzamq(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0000\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzamr.class) {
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
