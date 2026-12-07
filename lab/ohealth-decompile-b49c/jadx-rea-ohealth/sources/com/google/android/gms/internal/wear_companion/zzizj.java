package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzizj extends zzjjo implements zzjlh {
    private static final zzizj zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzizj zzizjVar = new zzizj();
        zzg = zzizjVar;
        zzjjo.zzaw(zzizj.class, zzizjVar);
    }

    private zzizj() {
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
                return new zzizj();
            case 2:
                return new zzizi(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzizj.class) {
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
