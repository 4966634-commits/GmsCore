package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzxs extends zzjjo implements zzjlh {
    private static final zzxs zzb;
    private static volatile zzjlo zze;

    static {
        zzxs zzxsVar = new zzxs();
        zzb = zzxsVar;
        zzjjo.zzaw(zzxs.class, zzxsVar);
    }

    private zzxs() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzxq.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzxs();
            case 2:
                return new zzxr(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0001\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzxs.class) {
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
