package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbac extends zzjjo implements zzjlh {
    private static final zzbac zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private zzjjg zze;
    private zzjjg zzf;
    private zzjjg zzg;
    private zzjjg zzh;

    static {
        zzbac zzbacVar = new zzbac();
        zzi = zzbacVar;
        zzjjo.zzaw(zzbac.class, zzbacVar);
    }

    private zzbac() {
    }

    public static zzbac zza() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbaa.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbac();
            case 2:
                return new zzbab(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbac.class) {
                    try {
                        zzjjjVar = zzj;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzi);
                            zzj = zzjjjVar;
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
