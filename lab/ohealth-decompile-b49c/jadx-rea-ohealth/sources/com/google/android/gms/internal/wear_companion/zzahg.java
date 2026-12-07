package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzahg extends zzjjo implements zzjlh {
    private static final zzahg zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzahg zzahgVar = new zzahg();
        zzf = zzahgVar;
        zzjjo.zzaw(zzahg.class, zzahgVar);
    }

    private zzahg() {
    }

    public static zzahg zzb(byte[] bArr) throws zzjkj {
        return (zzahg) zzjjo.zzaI(zzf, bArr);
    }

    public final zzahf zza() {
        zzahf zzahfVar;
        int i = this.zze;
        zzahf zzahfVar2 = zzahf.UNKNOWN;
        switch (i) {
            case 0:
                zzahfVar = zzahf.UNKNOWN;
                break;
            case 1:
                zzahfVar = zzahf.COMPLETE;
                break;
            case 2:
                zzahfVar = zzahf.LOW_BATTERY;
                break;
            case 3:
                zzahfVar = zzahf.USER_DECLINED;
                break;
            case 4:
                zzahfVar = zzahf.PENDING;
                break;
            case 5:
                zzahfVar = zzahf.WATCH_LOCKED;
                break;
            case 6:
                zzahfVar = zzahf.WATCH_FRP_LOCKED;
                break;
            default:
                zzahfVar = null;
                break;
        }
        return zzahfVar == null ? zzahf.UNRECOGNIZED : zzahfVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzahc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzahg();
            case 2:
                return new zzahd(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzahg.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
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
