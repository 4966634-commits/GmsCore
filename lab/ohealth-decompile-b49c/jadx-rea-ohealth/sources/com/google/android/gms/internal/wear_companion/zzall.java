package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzall extends zzjjo implements zzjlh {
    private static final zzall zzb;
    private static volatile zzjlo zze;

    static {
        zzall zzallVar = new zzall();
        zzb = zzallVar;
        zzjjo.zzaw(zzall.class, zzallVar);
    }

    private zzall() {
    }

    public static zzall zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzalj.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzall();
            case 2:
                return new zzalk(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0000\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzall.class) {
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
