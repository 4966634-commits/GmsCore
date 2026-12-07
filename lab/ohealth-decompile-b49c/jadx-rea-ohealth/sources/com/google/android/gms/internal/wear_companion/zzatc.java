package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzatc extends zzjjo implements zzjlh {
    private static final zzatc zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjml zze;
    private int zzf;
    private zzaub zzg;

    static {
        zzatc zzatcVar = new zzatc();
        zzh = zzatcVar;
        zzjjo.zzaw(zzatc.class, zzatcVar);
    }

    private zzatc() {
    }

    public static zzatc zzd() {
        return zzh;
    }

    public final zzjml zza() {
        zzjml zzjmlVar = this.zze;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzata.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzatc();
            case 2:
                return new zzatb(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzatc.class) {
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

    public final zzard zzb() {
        int i = this.zzf;
        zzard zzardVar = zzard.START_TRANSFERRED_SESSION_UNSPECIFIED_STATUS;
        zzard zzardVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : zzard.START_TRANSFERRED_SESSION_FAILED_HEADLESS_WATCH_FACE_NOT_AVAILABLE : zzard.START_TRANSFERRED_SESSION_FAILED_COULD_NOT_BIND_TO_WATCH_FACE : zzard.START_TRANSFERRED_SESSION_FAILED_INVALID_ARGUMENTS_PASSED : zzard.START_TRANSFERRED_SESSION_FAILED_UNKNOWN_REASON : zzard.START_TRANSFERRED_SESSION_SUCCESS : zzard.START_TRANSFERRED_SESSION_UNSPECIFIED_STATUS;
        return zzardVar2 == null ? zzard.UNRECOGNIZED : zzardVar2;
    }

    public final zzaub zzc() {
        zzaub zzaubVar = this.zzg;
        return zzaubVar == null ? zzaub.zzc() : zzaubVar;
    }
}
