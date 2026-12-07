package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzazj extends zzjjo implements zzjlh {
    private static final zzazj zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzaxc zze;
    private zzjju zzf;

    static {
        zzazj zzazjVar = new zzazj();
        zzg = zzazjVar;
        zzjjo.zzaw(zzazj.class, zzazjVar);
    }

    private zzazj() {
    }

    public final zzjju zza() {
        zzjju zzjjuVar = this.zzf;
        return zzjjuVar == null ? zzjju.zzd() : zzjjuVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzazh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzazj();
            case 2:
                return new zzazi(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzazj.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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
