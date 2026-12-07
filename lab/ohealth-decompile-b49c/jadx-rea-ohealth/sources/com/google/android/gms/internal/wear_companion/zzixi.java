package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzixi extends zzjjo implements zzjlh {
    private static final zzixi zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private boolean zzf;

    static {
        zzixi zzixiVar = new zzixi();
        zzg = zzixiVar;
        zzjjo.zzaw(zzixi.class, zzixiVar);
    }

    private zzixi() {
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
                return new zzixi();
            case 2:
                return new zzixh(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzixi.class) {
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
