package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzld extends zzjjo implements zzjlh {
    private static final zzld zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private zzjod zzf;
    private zzjnx zzg;

    static {
        zzld zzldVar = new zzld();
        zzh = zzldVar;
        zzjjo.zzaw(zzld.class, zzldVar);
    }

    private zzld() {
    }

    public static zzld zze(byte[] bArr) throws zzjkj {
        return (zzld) zzjjo.zzaI(zzh, bArr);
    }

    public final boolean zza() {
        return (this.zzb & 2) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzlb.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzld();
            case 2:
                return new zzlc(bArr);
            case 3:
                int i2 = zzlg.zza;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", zzlf.zza, "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzld.class) {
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

    public final zzjod zzb() {
        zzjod zzjodVar = this.zzf;
        return zzjodVar == null ? zzjod.zzc() : zzjodVar;
    }

    public final boolean zzc() {
        return (this.zzb & 4) != 0;
    }

    public final zzjnx zzd() {
        zzjnx zzjnxVar = this.zzg;
        return zzjnxVar == null ? zzjnx.zzc() : zzjnxVar;
    }

    public final int zzh() {
        int iZza = zzlg.zza(this.zze);
        return iZza == 0 ? zzlg.zza : iZza;
    }
}
