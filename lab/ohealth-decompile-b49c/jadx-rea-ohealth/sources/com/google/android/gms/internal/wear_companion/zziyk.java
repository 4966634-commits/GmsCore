package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziyk extends zzjjo implements zzjlh {
    private static final zziyk zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private String zze = "";
    private boolean zzf;
    private boolean zzg;

    static {
        zziyk zziykVar = new zziyk();
        zzh = zziykVar;
        zzjjo.zzaw(zziyk.class, zziykVar);
    }

    private zziyk() {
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
                return new zziyk();
            case 2:
                return new zziyj(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziyk.class) {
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
