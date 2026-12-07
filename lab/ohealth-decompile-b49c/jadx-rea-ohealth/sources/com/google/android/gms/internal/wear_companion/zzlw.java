package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzlw extends zzjjo implements zzjlh {
    private static final zzlw zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private long zze;
    private int zzf;

    static {
        zzlw zzlwVar = new zzlw();
        zzg = zzlwVar;
        zzjjo.zzaw(zzlw.class, zzlwVar);
    }

    private zzlw() {
    }

    public static zzlw zzc(byte[] bArr) throws zzjkj {
        return (zzlw) zzjjo.zzaI(zzg, bArr);
    }

    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzlu.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzlw();
            case 2:
                return new zzlv(bArr);
            case 3:
                zzlt zzltVar = zzlt.STATUS_NOT_EXIST;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", "zzf", zzls.zza});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzlw.class) {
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

    public final zzlt zzb() {
        zzlt zzltVarZzb = zzlt.zzb(this.zzf);
        return zzltVarZzb == null ? zzlt.STATUS_NOT_EXIST : zzltVarZzb;
    }
}
