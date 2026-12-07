package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzizd extends zzjjo implements zzjlh {
    private static final zzizd zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze = 0;
    private Object zzf;
    private zzizc zzg;

    static {
        zzizd zzizdVar = new zzizd();
        zzh = zzizdVar;
        zzjjo.zzaw(zzizd.class, zzizdVar);
    }

    private zzizd() {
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
                return new zzizd();
            case 2:
                return new zziyw(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004ဉ\u0000", new Object[]{"zzf", "zze", "zzb", zziyy.class, zziyy.class, zziza.class, "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzizd.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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
