package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzali extends zzjjo implements zzjlh {
    private static final zzali zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private boolean zzf;

    static {
        zzali zzaliVar = new zzali();
        zzg = zzaliVar;
        zzjjo.zzaw(zzali.class, zzaliVar);
    }

    private zzali() {
    }

    public static zzali zzb(byte[] bArr) throws zzjkj {
        return (zzali) zzjjo.zzaI(zzg, bArr);
    }

    public final zzalh zza() {
        int i = this.zze;
        zzalh zzalhVar = zzalh.UNKNOWN;
        zzalh zzalhVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : zzalh.NOT_STARTED : zzalh.FINISHED_FAILURE : zzalh.FINISHED_SUCCESS : zzalh.STARTED_NON_BLOCKING : zzalh.STARTED : zzalh.UNKNOWN;
        return zzalhVar2 == null ? zzalh.UNRECOGNIZED : zzalhVar2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzale.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzali();
            case 2:
                return new zzalf(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzali.class) {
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
